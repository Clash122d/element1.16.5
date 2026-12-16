// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.time;

import java.util.Map;
import java.util.Objects;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.OffsetDateTime;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Calendar;

public class CalendarUtils
{
    public static final CalendarUtils INSTANCE;
    private final Calendar calendar;
    private final Locale locale;
    
    public static CalendarUtils getInstance() {
        return new CalendarUtils(Calendar.getInstance());
    }
    
    static CalendarUtils getInstance(final Locale locale) {
        return new CalendarUtils(Calendar.getInstance(locale), locale);
    }
    
    public static LocalDateTime toLocalDateTime(final Calendar calendar) {
        return LocalDateTime.ofInstant(calendar.toInstant(), toZoneId(calendar));
    }
    
    public static OffsetDateTime toOffsetDateTime(final Calendar calendar) {
        return OffsetDateTime.ofInstant(calendar.toInstant(), toZoneId(calendar));
    }
    
    public static ZonedDateTime toZonedDateTime(final Calendar calendar) {
        return ZonedDateTime.ofInstant(calendar.toInstant(), toZoneId(calendar));
    }
    
    private static ZoneId toZoneId(final Calendar calendar) {
        return calendar.getTimeZone().toZoneId();
    }
    
    public CalendarUtils(final Calendar calendar) {
        this(calendar, Locale.getDefault());
    }
    
    CalendarUtils(final Calendar calendar, final Locale locale) {
        this.calendar = Objects.requireNonNull(calendar, "calendar");
        this.locale = Objects.requireNonNull(locale, "locale");
    }
    
    public int getDayOfMonth() {
        return this.calendar.get(5);
    }
    
    public int getDayOfYear() {
        return this.calendar.get(6);
    }
    
    public int getMonth() {
        return this.calendar.get(2);
    }
    
    String[] getMonthDisplayNames(final int style) {
        final Map<String, Integer> displayNames = this.calendar.getDisplayNames(2, style, this.locale);
        if (displayNames == null) {
            return null;
        }
        final String[] monthNames = new String[displayNames.size()];
        displayNames.forEach((k, v) -> monthNames[v] = k);
        return monthNames;
    }
    
    String[] getStandaloneLongMonthNames() {
        return this.getMonthDisplayNames(32770);
    }
    
    String[] getStandaloneShortMonthNames() {
        return this.getMonthDisplayNames(32769);
    }
    
    public int getYear() {
        return this.calendar.get(1);
    }
    
    public LocalDateTime toLocalDateTime() {
        return toLocalDateTime(this.calendar);
    }
    
    public OffsetDateTime toOffsetDateTime() {
        return toOffsetDateTime(this.calendar);
    }
    
    public ZonedDateTime toZonedDateTime() {
        return toZonedDateTime(this.calendar);
    }
    
    static {
        INSTANCE = getInstance();
    }
}
