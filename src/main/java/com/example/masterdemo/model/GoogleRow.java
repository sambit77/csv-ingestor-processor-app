package com.example.masterdemo.model;

//email,name,status,is_admin,last_login,aliases

import com.opencsv.bean.CsvBindByName;

public class GoogleRow {
    @CsvBindByName(column = "email") public String email;
    @CsvBindByName(column = "name") public String name;
    @CsvBindByName(column = "status") public String status;
    @CsvBindByName(column = "is_admin") public String isAdmin;
    @CsvBindByName(column = "last_login") public String lastLogin;
    @CsvBindByName(column = "aliases") public String aliases;
}
