package com.example.masterdemo.model;

import com.opencsv.bean.CsvBindByName;

//employee_id,full_name,email,status,termination_date

public class HrRow {
    @CsvBindByName(column = "employee_id") public String employeeId;
    @CsvBindByName(column = "full_name") public String fullName;
    @CsvBindByName(column = "email") public String email;
    @CsvBindByName(column = "status") public String status;
}
