package com.example.masterdemo.service;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.opencsv.bean.StatefulBeanToCsv;
import com.opencsv.bean.StatefulBeanToCsvBuilder;
import com.opencsv.exceptions.CsvDataTypeMismatchException;
import com.opencsv.exceptions.CsvRequiredFieldEmptyException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Service
public class CSVReadWriteServiceImpl implements CSVReadWriteService {

    @Override
    public <T> List<T> readCSV(String fileName, Class<T> type) {
        try (Reader reader = Files.newBufferedReader(Path.of(fileName), StandardCharsets.UTF_8)) {
            CsvToBean<T> csvToBean = new CsvToBeanBuilder<T>(reader)
                    .withType(type)
                    .withIgnoreLeadingWhiteSpace(true)
                    .withThrowExceptions(false)          // keep good rows, collect bad ones
                    .build();

            List<T> rows = csvToBean.parse();
            csvToBean.getCapturedExceptions().forEach(e ->
                    System.err.println(fileName + " line " + e.getLineNumber() + ": " + e.getMessage()));
            return rows;
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + fileName, e);
        }
    }

    @Override
    public <T> void writeCSV(String fileName, List<T> rows) {
        Path path = Path.of(fileName).toAbsolutePath();
        try {
            Files.createDirectories(path.getParent());   // no error if it already exists
            try (Writer writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
                new StatefulBeanToCsvBuilder<T>(writer).build().write(rows);
            }
        } catch (IOException | CsvDataTypeMismatchException | CsvRequiredFieldEmptyException e) {
            throw new IllegalStateException("Could not write " + fileName, e);
        }
    }
}
