package com.example.masterdemo.model;

import com.opencsv.bean.CsvBindByName;

//login,name,email,role,two_factor,last_active

public class GithubRow {
    @CsvBindByName(column = "login") public String login;
    @CsvBindByName(column = "name") public String name;
    @CsvBindByName(column = "email") public String email;
    @CsvBindByName(column = "role") public String role;
    @CsvBindByName(column = "two_factor") public String twoFactor;
    @CsvBindByName(column = "last_active") public String lastActive;
}
