package com.example.masterdemo.model;


public class Match {
    public Match(AccountRecord person, String method) {
        this.person = person;
        this.method = method;
    }

    AccountRecord person;
    String method;

    public AccountRecord getPerson() {
        return person;
    }

    public void setPerson(AccountRecord person) {
        this.person = person;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }
}
