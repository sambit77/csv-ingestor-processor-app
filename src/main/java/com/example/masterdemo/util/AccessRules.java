package com.example.masterdemo.util;

import com.example.masterdemo.enums.Status;
import com.example.masterdemo.model.AccountRecord;
import com.example.masterdemo.model.Finding;
import com.example.masterdemo.model.Match;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class AccessRules {
    public interface Rule { Optional<Finding> check(AccountRecord a, Match m); }

    private static Optional<Finding> when(boolean hit, String severity,String rule,AccountRecord a,Match m,String detail)
    {
        if(!hit) return Optional.empty();
        String employee = m.getPerson() == null ? "" : m.getPerson().getSourceId();
        return Optional.of(new Finding(severity,rule,a.getName(),a.getSourceId(),employee,detail));
    }

    public static List<Rule> all(LocalDate asOf)
    {
        return List.of((a,m)-> when(m.getMethod().equals("EMAIL") && m.getPerson().getStatus()
        == Status.DISABLED,"HIGH","TERMINATED_WITH_ACCESS",a,m,"HR Said terminated"),
                (a,m)-> when(a.isAdmin() && Boolean.FALSE.equals(a.getTwoFactor()),
                        "HIGH","ADMIN_WITHOUT_2FA",a,m,""));
    }
}
