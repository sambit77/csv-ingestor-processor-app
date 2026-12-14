package com.example.masterdemo.util;

import com.example.masterdemo.enums.Status;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class Normalizer {
    public static String formatText(String input) {
        return input == null ? "" : input.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
    }

    public static String formatEmail(String raw) {
        String email = formatText(raw);
        int at = email.indexOf('@');
        if (at <= 0 || at != email.lastIndexOf('@') || at == email.length() - 1) return "";
        String local = email.substring(0, at);
        int plus = email.indexOf('+');
        if (plus > 0)
            local = email.substring(0, plus);
        return local + email.substring(at);

    }

    public static Status formatStatus(String raw) {
        return switch (formatText(raw)) {
            case "active" -> Status.ACTIVE;
            case "inactive", "terminated", "disabled" -> Status.DISABLED;
            default -> Status.UNKNOWN;
        };
    }

    public static Boolean formatBool(String bool) {
        return switch (formatText(bool)) {
            case "1", "true", "yes" -> true;
            case "0", "false", "no" -> false;
            default -> null;
        };
    }

    public static String formatName(String name) {
        String[] parts = name.toLowerCase().split("[^\\p{L}\\p{N}]+");
        Arrays.sort(parts);
        return String.join(" ", parts).trim();

    }

    public static LocalDate formatDate(String rawDate)
    {
        for(String p : List.of("uuuu-mm-dd","dd/MM/uuuu"))
            try {
                return LocalDate.parse(formatText(rawDate),DateTimeFormatter.ofPattern(p));
            } catch (Exception e) {
                System.out.println("Parsing error");
                continue;
            }
        return null;
    }

}
