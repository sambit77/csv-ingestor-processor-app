package com.example.masterdemo.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CSVReadWriteService {

    <T> List<T> readCSV(String fileName, Class<T> type);
    <T> void writeCSV(String fileName, List<T> rows);

}

