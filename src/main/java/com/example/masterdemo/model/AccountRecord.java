package com.example.masterdemo.model;

import com.example.masterdemo.enums.Source;
import com.example.masterdemo.enums.Status;

import java.time.LocalDate;
import java.util.Set;

/** One row from any system, already clean. */
public class AccountRecord {
    @Override
    public String toString() {
        return "AccountRecord{" +
                "source=" + source +
                ", sourceId='" + sourceId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", aliases=" + aliases +
                ", status=" + status +
                ", admin=" + admin +
                ", twoFactor=" + twoFactor +
                ", lastSeen=" + lastSeen +
                ", bot=" + bot +
                ", issues=" + issues +
                '}';
    }

    private Source source;
    private String sourceId;
    private String name;
    private String email;
    private Set<String> aliases;
    private Status status;
    private Boolean admin;
    private Boolean twoFactor;
    private LocalDate lastSeen;
    private Boolean bot;
    private Set<String> issues;

    public AccountRecord(
            Source source,
            String sourceId,
            String name,
            String email,
            Set<String> aliases,
            Status status,
            Boolean admin,
            Boolean twoFactor,
            LocalDate lastSeen,
            Boolean bot,
            Set<String> issues) {

        this.source = source;
        this.sourceId = sourceId;
        this.name = name;
        this.email = email;
        this.aliases = aliases;
        this.status = status;
        this.admin = admin;
        this.twoFactor = twoFactor;
        this.lastSeen = lastSeen;
        this.bot = bot;
        this.issues = issues;
    }

    public Source getSource() {
        return source;
    }

    public String getSourceId() {
        return sourceId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Set<String> getAliases() {
        return aliases;
    }

    public Status getStatus() {
        return status;
    }

    public boolean isAdmin() {
        return admin;
    }

    public Boolean getTwoFactor() {
        return twoFactor;
    }

    public LocalDate getLastSeen() {
        return lastSeen;
    }

    public boolean isBot() {
        return bot;
    }

    public Set<String> getIssues() {
        return issues;
    }

    public void setSource(Source source) {
        this.source = source;
    }

    public void setSourceId(String sourceId) {
        this.sourceId = sourceId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAliases(Set<String> aliases) {
        this.aliases = aliases;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    public void setTwoFactor(Boolean twoFactor) {
        this.twoFactor = twoFactor;
    }

    public void setLastSeen(LocalDate lastSeen) {
        this.lastSeen = lastSeen;
    }

    public void setBot(boolean bot) {
        this.bot = bot;
    }

    public void setIssues(Set<String> issues) {
        this.issues = issues;
    }
}