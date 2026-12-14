package com.example.masterdemo.model;

import com.opencsv.bean.CsvBindByName;

public class UserOutput {
    @CsvBindByName(column = "email")
    private String email;
    @CsvBindByName(column = "name")
    private String name;

    public UserOutput() {}

    public UserOutput(String email, String name) {
        this.email = email;
        this.name = name;
    }

    public String getEmail() { return email; }
    public String getName() { return name; }
}
