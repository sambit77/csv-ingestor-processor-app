package com.example.masterdemo.service;

import com.example.masterdemo.enums.Source;
import com.example.masterdemo.enums.Status;
import com.example.masterdemo.model.AccountRecord;
import com.example.masterdemo.model.Finding;
import com.example.masterdemo.model.Match;
import com.example.masterdemo.util.AccessRules;
import com.example.masterdemo.util.IdentityMatcher;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class ReviewService {

    public List<Finding> review(List<AccountRecord> accountRecords, LocalDate asOf)
    {
        IdentityMatcher identityMatcher = new IdentityMatcher(accountRecords);
        List<AccessRules.Rule> rules = AccessRules.all(asOf);
        List<Finding> findings = new ArrayList<>();

        for(AccountRecord record : accountRecords)
        {
            if(record.getSource() == Source.HR || record.getStatus() == Status.DISABLED)
                continue;
            Match m = identityMatcher.match(record);
            rules.forEach(r -> r.check(record,m).ifPresent(findings::add));
        }
        findings.sort(Comparator.comparing(Finding::getSource).thenComparing(Finding::getAccount).thenComparing(Finding::getRule));
        return findings;
    }
}
