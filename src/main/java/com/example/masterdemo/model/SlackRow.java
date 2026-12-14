package com.example.masterdemo.model;

import com.opencsv.bean.CsvBindByName;

//id,real_name,email,is_bot,deleted
public class SlackRow {
    @CsvBindByName(column = "id") public String id;
    @CsvBindByName(column = "real_name") public String realName;
    @CsvBindByName(column = "email") public String email;
    @CsvBindByName(column = "is_bot") public String isBot;
    @CsvBindByName(column = "deleted") public String deleted;
}
