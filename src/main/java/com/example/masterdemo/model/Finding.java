package com.example.masterdemo.model;

public class Finding {

    private String severity;
    private String rule;
    private String source;
    private String account;
    private String employeeId;
    private String detail;

    public Finding() {
    }

    public Finding(String severity, String rule, String source,
                   String account, String employeeId, String detail) {
        this.severity = severity;
        this.rule = rule;
        this.source = source;
        this.account = account;
        this.employeeId = employeeId;
        this.detail = detail;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getRule() {
        return rule;
    }

    public void setRule(String rule) {
        this.rule = rule;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    @Override
    public String toString() {
        return "Finding{" +
                "severity='" + severity + '\'' +
                ", rule='" + rule + '\'' +
                ", source='" + source + '\'' +
                ", account='" + account + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", detail='" + detail + '\'' +
                '}';
    }
}