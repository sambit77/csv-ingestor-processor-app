package com.example.masterdemo.model;

import com.opencsv.bean.CsvBindByName;

public class User {
    @CsvBindByName(column = "full_name")
    private String fullName;
    @CsvBindByName(column = "email")
    private String email;

    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
}
