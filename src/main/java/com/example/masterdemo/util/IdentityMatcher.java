package com.example.masterdemo.util;

import com.example.masterdemo.enums.Source;
import com.example.masterdemo.model.AccountRecord;
import com.example.masterdemo.model.Match;

import java.util.*;

import static com.example.masterdemo.util.Normalizer.formatName;

public class IdentityMatcher {
    private final Map<String, Set<AccountRecord>> byEmail = new HashMap<>();
    private final Map<String,Set<AccountRecord>> byName = new HashMap<>();

    public IdentityMatcher(List<AccountRecord> accountRecords) {
        for (AccountRecord p : accountRecords) {
            if (p.getSource() != Source.HR)
                continue;

            add(byEmail, p.getEmail(), p);
            add(byName, formatName(p.getName()), p);
        }

        for (AccountRecord g : accountRecords) {
            if (g.getSource() != Source.GOOGLE) {
                continue;
            }
            Set<AccountRecord> owners = byEmail.getOrDefault(g.getEmail(), Set.of());
            if (owners.size() == 1) {
                AccountRecord owner = owners.iterator().next();
                g.getAliases().forEach(a -> add(byEmail, a, owner));
            }
        }
    }
        private static void add(Map<String,Set<AccountRecord>> index, String key,AccountRecord p)
        {
            if (key == null || key.isEmpty()) {
                return;
            }

            if(!index.containsKey(key))
                index.put(key,new LinkedHashSet<>());
            Set<AccountRecord> s = index.get(key);
            s.add(p);
        }

    public Match match(AccountRecord a) {
        Set<AccountRecord> hits = byEmail.getOrDefault(a.getEmail(), Set.of());
        if (hits.size() == 1) return new Match(hits.iterator().next(), "EMAIL");
        if (hits.size() > 1) return new Match(null, "AMBIGUOUS");
        Set<AccountRecord> named = byName.getOrDefault(formatName(a.getName()), Set.of());
        if (named.size() == 1) return new Match(named.iterator().next(), "NAME_ONLY");
        return new Match(null, named.isEmpty() ? "NONE" : "AMBIGUOUS");
    }

}
