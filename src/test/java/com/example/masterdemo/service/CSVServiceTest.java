package com.example.masterdemo.service;

import com.example.masterdemo.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CSVServiceTest {

    @Autowired
    private final CSVReadWriteService csvReadWriteService;

    public CSVServiceTest() {
        this.csvReadWriteService = new CSVReadWriteServiceImpl();
    }

    @Test
    public void testReadCSV() {
        var rows = csvReadWriteService.readCSV("data/hr.csv", User.class);
        assertEquals("Mehta, Rohan", rows.get(1).getFullName());
    }

    @Test
    public void testWriteCSV() {
        // Implement your test for writeCSV method here
    }
}
