// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.lang;

import java.util.TimeZone;
import java.util.Date;

public final class DateUtil
{
    public static final long SECOND = 1000L;
    public static final long MINUTE = 60000L;
    public static final long HOUR = 3600000L;
    public static final long DAY = 86400000L;
    public static final long CALENDAR_YEAR = 31556952000L;
    
    private DateUtil() {
    }
    
    public static long delta(final long n) {
        return System.currentTimeMillis() - n;
    }
    
    public static long delta(final Date date) {
        return System.currentTimeMillis() - date.getTime();
    }
    
    public static long currentTimeSecond() {
        return roundToSecond(System.currentTimeMillis());
    }
    
    public static long currentTimeMinute() {
        return roundToMinute(System.currentTimeMillis());
    }
    
    public static long currentTimeHour() {
        return roundToHour(System.currentTimeMillis());
    }
    
    public static long currentTimeDay() {
        return roundToDay(System.currentTimeMillis());
    }
    
    public static long roundToSecond(final long n) {
        return n / 1000L * 1000L;
    }
    
    public static long roundToMinute(final long n) {
        return n / 60000L * 60000L;
    }
    
    public static long roundToHour(final long n) {
        return roundToHour(n, TimeZone.getDefault());
    }
    
    public static long roundToHour(final long date, final TimeZone timeZone) {
        return date / 3600000L * 3600000L - timeZone.getOffset(date);
    }
    
    public static long roundToDay(final long n) {
        return roundToDay(n, TimeZone.getDefault());
    }
    
    public static long roundToDay(final long date, final TimeZone timeZone) {
        final int offset = timeZone.getOffset(date);
        return (date + offset) / 86400000L * 86400000L - offset;
    }
}
