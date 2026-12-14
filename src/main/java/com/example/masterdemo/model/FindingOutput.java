package com.example.masterdemo.model;


import com.opencsv.bean.CsvBindByName;

public class FindingOutput {
    @CsvBindByName public String severity, rule, source, account, employeeId, detail;

    public FindingOutput() {}

    public FindingOutput(Finding f) {
        severity = f.getSeverity(); rule = f.getRule(); source = f.getSource();
        account = f.getAccount(); employeeId = f.getEmployeeId(); detail = f.getDetail();
    }
}
