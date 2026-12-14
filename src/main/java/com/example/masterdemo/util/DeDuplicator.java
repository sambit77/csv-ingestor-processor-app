package com.example.masterdemo.util;

import com.example.masterdemo.model.AccountRecord;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DeDuplicator {
    public List<AccountRecord> merge(List<AccountRecord> rawList)
    {
        Map<String,List<AccountRecord>> map = new TreeMap<>();

        for(AccountRecord record : rawList)
        {
            String key = record.getSource() + "|" + record.getSourceId();
            if(!map.containsKey(key))
            {
                map.put(key,new ArrayList<>());
            }
            map.get(key).add(record);
        }

        List<AccountRecord> result = new ArrayList<>();

        for(List<AccountRecord> recordEntries : map.values())
        {
            result.add(mergeAllDuplicates(recordEntries));
        }
        return result;
    }

    public AccountRecord mergeAllDuplicates(List<AccountRecord> duplicates)
    {
        AccountRecord any = duplicates.get(0);
        if(duplicates.size() == 1)
        {
            return any;
        }


        //Merge n records logic
        Set<String> aliases = new TreeSet<>();
        Set<String> issues = new TreeSet<>();
        boolean conflictingEmail =true;

        for(AccountRecord record : duplicates)
        {
            aliases.addAll(record.getAliases());
            issues.addAll(record.getIssues());

            // Check email conflicts
            if (!Objects.equals(record.getEmail(), any.getEmail())) {
                conflictingEmail = true;
            }

        }

        issues.add("DUPLICATE_ENTRY");
        if(conflictingEmail)
        {
            issues.add("CONFLICTING_EMAIL");
        }

        return new AccountRecord(
            any.getSource(),
            any.getSourceId(),
            any.getName(),
            any.getEmail(),
            aliases,
            any.getStatus(),
            any.isAdmin(),
            any.getTwoFactor(),
            any.getLastSeen(),
            any.isBot(),
            issues
    );
    }
}
