// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.datetime;

import java.util.TimeZone;
import org.jetbrains.annotations.NotNull;
import java.time.Duration;
import java.util.Date;
import java.text.SimpleDateFormat;

public class TimeFormatter
{
    public static final SimpleDateFormat MM_SS_TIME_FORMAT;
    public static final SimpleDateFormat HH_MM_SS_TIME_FORMAT;
    public static final SimpleDateFormat MM_SS_TIME_FORMAT_UTC;
    public static final SimpleDateFormat HH_MM_SS_TIME_FORMAT_UTC;
    public static final SimpleDateFormat FULL_DATE_FORMAT;
    private static final String formatted_time_days = " \u0434";
    private static final String formatted_time_hours = " \u0447";
    private static final String formatted_time_minutes = " \u043c\u0438\u043d";
    private static final String formatted_time_seconds = " \u0441\u0435\u043a";
    
    public static String formatFull(final long millis) {
        return format(millis, TimeFormatter.FULL_DATE_FORMAT);
    }
    
    public static String formatHours(final long millis) {
        return format(millis, TimeFormatter.HH_MM_SS_TIME_FORMAT);
    }
    
    public static String format(final long millis, final SimpleDateFormat format) {
        return format.format(millis);
    }
    
    public static String formatHoursUTC(final long millis) {
        return format(millis, TimeFormatter.HH_MM_SS_TIME_FORMAT_UTC);
    }
    
    public static String formatNowFull() {
        return format(System.currentTimeMillis(), TimeFormatter.FULL_DATE_FORMAT);
    }
    
    public static String formatNowHours() {
        return format(System.currentTimeMillis(), TimeFormatter.HH_MM_SS_TIME_FORMAT);
    }
    
    public static String formatNow(final String format) {
        return format(System.currentTimeMillis(), format);
    }
    
    public static String format(final long millis, final String format) {
        final SimpleDateFormat dateFormat = new SimpleDateFormat(format);
        return dateFormat.format(new Date(millis));
    }
    
    public static String formatNow() {
        return format(System.currentTimeMillis());
    }
    
    public static String format(final long millis) {
        return format(millis, TimeFormatter.MM_SS_TIME_FORMAT);
    }
    
    public static String formatUTC(final long millis) {
        return format(millis, TimeFormatter.MM_SS_TIME_FORMAT_UTC);
    }
    
    public static String getFormattedTime(@NotNull final Duration duration, final int timeParamsCount, final String formatted_time_days, final String formatted_time_hours, final String formatted_time_minutes, final String formatted_time_seconds) {
        final StringBuilder formattedTime = new StringBuilder();
        final long days = Math.abs(duration.toDaysPart());
        final long hours = Math.abs(duration.toHoursPart());
        final long minutes = Math.abs(duration.toMinutesPart());
        final long seconds = Math.abs(duration.toSecondsPart());
        int timeParamsLeft = timeParamsCount;
        if (days > 0L) {
            formattedTime.append(days).append(formatted_time_days);
            --timeParamsLeft;
        }
        if (hours > 0L && timeParamsLeft > 0) {
            if (formattedTime.length() > 0) {
                formattedTime.append(" ");
            }
            formattedTime.append(hours).append(formatted_time_hours);
            --timeParamsLeft;
        }
        if (minutes > 0L && timeParamsLeft > 0) {
            if (formattedTime.length() > 0) {
                formattedTime.append(" ");
            }
            formattedTime.append(minutes).append(formatted_time_minutes);
            --timeParamsLeft;
        }
        if ((seconds > 0L || timeParamsLeft == timeParamsCount) && timeParamsLeft > 0) {
            if (formattedTime.length() > 0) {
                formattedTime.append(" ");
            }
            formattedTime.append(seconds).append(formatted_time_seconds);
        }
        return formattedTime.toString();
    }
    
    public static String getFormattedTime(@NotNull final Duration duration, final int timeParamsCount) {
        return getFormattedTime(duration, timeParamsCount, " \u0434", " \u0447", " \u043c\u0438\u043d", " \u0441\u0435\u043a");
    }
    
    public static String getFormattedTime(@NotNull final Duration duration) {
        return getFormattedTime(duration, 2);
    }
    
    static {
        MM_SS_TIME_FORMAT = new SimpleDateFormat("mm:ss");
        HH_MM_SS_TIME_FORMAT = new SimpleDateFormat("HH:mm:ss");
        MM_SS_TIME_FORMAT_UTC = new SimpleDateFormat("mm:ss");
        HH_MM_SS_TIME_FORMAT_UTC = new SimpleDateFormat("HH:mm:ss");
        FULL_DATE_FORMAT = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss");
        TimeFormatter.MM_SS_TIME_FORMAT_UTC.setTimeZone(TimeZone.getTimeZone("UTC"));
        TimeFormatter.HH_MM_SS_TIME_FORMAT_UTC.setTimeZone(TimeZone.getTimeZone("UTC"));
    }
}
