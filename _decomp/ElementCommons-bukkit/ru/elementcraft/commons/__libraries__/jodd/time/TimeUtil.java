// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.time;

import java.util.Locale;
import java.text.ParseException;
import java.time.Instant;
import java.util.TimeZone;
import java.time.LocalTime;
import java.util.GregorianCalendar;
import java.time.ZonedDateTime;
import java.util.Calendar;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.time.LocalDate;
import java.text.SimpleDateFormat;

public class TimeUtil
{
    public static final int SECONDS_IN_DAY = 86400;
    public static final long MILLIS_IN_DAY = 86400000L;
    public static final SimpleDateFormat HTTP_DATE_FORMAT;
    
    public static Date toDate(final LocalDate localDate) {
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
    
    public static Date toDate(final LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }
    
    public static Calendar toCalendar(final LocalDateTime localDateTime) {
        return GregorianCalendar.from(ZonedDateTime.of(localDateTime, ZoneId.systemDefault()));
    }
    
    public static Calendar toCalendar(final LocalDate localDate) {
        return GregorianCalendar.from(ZonedDateTime.of(localDate, LocalTime.MIDNIGHT, ZoneId.systemDefault()));
    }
    
    public static long toMilliseconds(final LocalDateTime localDateTime) {
        return localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }
    
    public static long toMilliseconds(final LocalDateTime localDateTime, final ZoneId zoneId) {
        return localDateTime.atZone(zoneId).toInstant().toEpochMilli();
    }
    
    public static long toMilliseconds(final LocalDate localDate) {
        return toMilliseconds(localDate.atStartOfDay());
    }
    
    public static LocalDateTime fromCalendar(final Calendar calendar) {
        final TimeZone tz = calendar.getTimeZone();
        final ZoneId zid = (tz == null) ? ZoneId.systemDefault() : tz.toZoneId();
        return LocalDateTime.ofInstant(calendar.toInstant(), zid);
    }
    
    public static LocalDateTime fromDate(final Date date) {
        return LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
    }
    
    public static LocalDateTime fromMilliseconds(final long milliseconds) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(milliseconds), ZoneId.systemDefault());
    }
    
    public static LocalDateTime fromMilliseconds(final long milliseconds, final ZoneId timeZone) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(milliseconds), timeZone);
    }
    
    public static String formatHttpDate(final long millis) {
        final Date date = new Date(millis);
        return TimeUtil.HTTP_DATE_FORMAT.format(date);
    }
    
    public static long parseHttpTime(final String time) {
        if (time == null) {
            return -1L;
        }
        try {
            return TimeUtil.HTTP_DATE_FORMAT.parse(time).getTime();
        }
        catch (final ParseException e) {
            return -1L;
        }
    }
    
    static {
        HTTP_DATE_FORMAT = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
    }
}
