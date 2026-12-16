// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.datetime;

import java.time.temporal.ChronoUnit;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import java.util.Map;
import java.time.Duration;
import java.time.temporal.TemporalUnit;
import java.util.HashMap;

public class StringToDuration
{
    private static final HashMap<Character, TemporalUnit> units;
    private static final String unitsString = "%sy %sM %sw %sd %sh %sm %ss ";
    
    public static boolean isValid(final String st) {
        try {
            for (final char c : st.toCharArray()) {
                if (c != ' ' && (c < '0' || c > '9') && !hasUnit(c) && c != 't') {
                    return false;
                }
            }
            parse(st);
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public static Duration parse(final String line) {
        final HashMap<Character, String> parts = splitParts(line);
        Duration duration = Duration.ofSeconds(0L);
        for (final Map.Entry<Character, String> part : parts.entrySet()) {
            if (hasUnit(part.getKey())) {
                duration = duration.plus(Duration.of(Long.parseLong(part.getValue()), StringToDuration.units.get(part.getKey())));
            }
            else {
                if (part.getKey() != 't') {
                    continue;
                }
                duration = duration.plus(Duration.ofMillis(Long.parseLong(part.getValue()) * 50L));
            }
        }
        return duration;
    }
    
    public static String fromDuration(final Duration duration) {
        long seconds = duration.getSeconds();
        final long years = seconds / 31536000L;
        seconds %= 31536000L;
        final long months = seconds / 2419200L;
        seconds %= 2419200L;
        final long weeks = seconds / 604800L;
        seconds %= 604800L;
        final long days = seconds / 86400L;
        seconds %= 86400L;
        final long hours = seconds / 3600L;
        seconds %= 3600L;
        final long minutes = seconds / 60L;
        seconds %= 60L;
        return String.format("%sy %sM %sw %sd %sh %sm %ss ", years, months, weeks, days, hours, minutes, seconds).replaceFirst("0y ", "").replaceFirst("0M ", "").replaceFirst("0w ", "").replaceFirst("0d ", "").replaceFirst("0h ", "").replaceFirst("0m ", "").replaceFirst("0s ", "").stripTrailing();
    }
    
    @NotNull
    private static HashMap<Character, String> splitParts(final String line) {
        final StringBuilder currentPart = new StringBuilder();
        final HashMap<Character, String> parts = new HashMap<Character, String>();
        if (line.isEmpty()) {
            return parts;
        }
        for (final char c : line.toCharArray()) {
            if (c != ' ') {
                if (c >= '0' && c <= '9') {
                    currentPart.append(c);
                }
                else if (hasUnit(c) || c == 't') {
                    if (currentPart.length() > 0) {
                        parts.put(c, currentPart.toString());
                    }
                    currentPart.setLength();
                }
            }
        }
        return parts;
    }
    
    private static boolean hasUnit(final char c) {
        return StringToDuration.units.containsKey(c);
    }
    
    static {
        (units = new HashMap<Character, TemporalUnit>()).put('y', ChronoUnit.YEARS);
        StringToDuration.units.put('M', ChronoUnit.MONTHS);
        StringToDuration.units.put('w', ChronoUnit.WEEKS);
        StringToDuration.units.put('d', ChronoUnit.DAYS);
        StringToDuration.units.put('h', ChronoUnit.HOURS);
        StringToDuration.units.put('m', ChronoUnit.MINUTES);
        StringToDuration.units.put('s', ChronoUnit.SECONDS);
    }
}
