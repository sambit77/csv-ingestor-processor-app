package com.example.masterdemo.mapper;

import com.example.masterdemo.enums.Source;
import com.example.masterdemo.enums.Status;
import com.example.masterdemo.model.*;

import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

import static com.example.masterdemo.util.Normalizer.*;

public class AccountRecordMapper {

    public static AccountRecord fromHr(HrRow r) {
        return build(Source.HR, formatText(r.employeeId).toUpperCase(Locale.ROOT), r.fullName, r.email, "",
                formatStatus(r.status), false, null, "", false);
    }

    public static AccountRecord fromGoogle(GoogleRow r) {
        return build(Source.GOOGLE, formatEmail(r.email), r.name, r.email, r.aliases,
                formatStatus(r.status), Boolean.TRUE.equals(formatBool(r.isAdmin)), null, r.lastLogin, false);
    }

    public static AccountRecord fromGithub(GithubRow r) {
        return build(Source.GITHUB, formatText(r.login), r.name, r.email, "",
                Status.ACTIVE, formatText(r.role).equals("admin"), formatBool(r.twoFactor), r.lastActive,
                formatText(r.login).endsWith("-bot"));
    }

    public static AccountRecord fromSlack(SlackRow r) {
        Boolean deleted = formatBool(r.deleted);
        Status status = deleted == null ? Status.UNKNOWN : deleted ? Status.DISABLED : Status.ACTIVE;
        return build(Source.SLACK, formatText(r.id), r.realName, r.email, "",
                status, false, null, "", Boolean.TRUE.equals(formatBool(r.isBot)));
    }


    private static AccountRecord build(Source source, String id, String name, String rawEmail, String rawAliases,
                                       Status status, Boolean admin, Boolean twoFactor, String rawDate, Boolean bot)
    {
        Set<String> issues = new TreeSet<>();

        String email = formatEmail(rawEmail);

        if(rawEmail.isEmpty())
        {
            issues.add("MISSING_EMAIL");
        }
        else if(email.isEmpty())
        {
            issues.add("INVALID_EMAIL");
        }
        if (formatText(rawDate).equals("never")) issues.add("NEVER_USED");
        else if (!formatText(rawDate).isEmpty() && formatName(rawDate) == null) issues.add("BAD_DATE");

        if (status == Status.UNKNOWN) issues.add("UNKNOWN_STATUS");

        if (id.isEmpty()) {                                    // keep the row, but say so
            issues.add("MISSING_ID");
            id = "missing:" + email + "|" + formatName(name);
        }

        Set<String> aliases = new TreeSet<>();
        for (String a : formatText(rawAliases).split(";"))
            if (!formatEmail(a).isEmpty()) aliases.add(formatEmail(a));

        return new AccountRecord(source, id, formatText(name), email, aliases, status, admin, twoFactor,
                formatDate(rawDate), bot, issues);
    }
}
