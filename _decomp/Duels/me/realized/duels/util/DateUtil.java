// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util;

import java.util.Date;
import java.text.SimpleDateFormat;

public final class DateUtil
{
    private static final SimpleDateFormat DATE_FORMAT;
    private static final SimpleDateFormat TIMESTAMP_FORMAT;
    
    private DateUtil() {
    }
    
    public static String formatDate(final Date date) {
        return DateUtil.DATE_FORMAT.format(date);
    }
    
    public static String formatDatetime(final long millis) {
        return DateUtil.TIMESTAMP_FORMAT.format(millis);
    }
    
    public static String format(long seconds) {
        if (seconds <= 0L) {
            return "\u043e\u0431\u043d\u043e\u0432\u043b\u044f\u0435\u043c...";
        }
        final long years = seconds / 31556952L;
        seconds -= years * 31556952L;
        final long months = seconds / 2592000L;
        seconds -= months * 2592000L;
        final long weeks = seconds / 604800L;
        seconds -= weeks * 604800L;
        final long days = seconds / 86400L;
        seconds -= days * 86400L;
        final long hours = seconds / 3600L;
        seconds -= hours * 3600L;
        final long minutes = seconds / 60L;
        seconds -= minutes * 60L;
        final StringBuilder sb = new StringBuilder();
        if (years > 0L) {
            sb.append(years).append("\u0433");
        }
        if (months > 0L) {
            sb.append(months).append("\u043c\u0435\u0441.");
        }
        if (weeks > 0L) {
            sb.append(weeks).append("\u043d");
        }
        if (days > 0L) {
            sb.append(days).append("\u0434");
        }
        if (hours > 0L) {
            sb.append(hours).append("\u0447");
        }
        if (minutes > 0L) {
            sb.append(minutes).append("\u043c");
        }
        if (seconds > 0L) {
            sb.append(seconds).append("\u0441");
        }
        return sb.toString();
    }
    
    public static String formatMilliseconds(final long ms) {
        if (ms < 1000L) {
            return "0 \u0441\u0435\u043a\u0443\u043d\u0434";
        }
        long seconds = ms / 1000L + ((ms % 1000L > 0L) ? 1 : 0);
        final long years = seconds / 31556952L;
        seconds -= years * 31556952L;
        final long months = seconds / 2592000L;
        seconds -= months * 2592000L;
        final long weeks = seconds / 604800L;
        seconds -= weeks * 604800L;
        final long days = seconds / 86400L;
        seconds -= days * 86400L;
        final long hours = seconds / 3600L;
        seconds -= hours * 3600L;
        final long minutes = seconds / 60L;
        seconds -= minutes * 60L;
        final StringBuilder builder = new StringBuilder();
        if (years > 0L) {
            builder.append(years).append((years > 1L) ? " \u043b\u0435\u0442" : " \u0433\u043e\u0434");
        }
        if (months > 0L) {
            if (years > 0L) {
                builder.append(" ");
            }
            builder.append(months).append((months > 1L) ? " \u043c\u0435\u0441\u044f\u0446\u0430" : " \u043c\u0435\u0441\u044f\u0446\u044b");
        }
        if (weeks > 0L) {
            if (years + months > 0L) {
                builder.append(" ");
            }
            builder.append(weeks).append((weeks > 1L) ? " \u043d\u0435\u0434\u0435\u043b\u0438" : " \u043d\u0435\u0434\u0435\u043b\u044f");
        }
        if (days > 0L) {
            if (years + months + weeks > 0L) {
                builder.append(" ");
            }
            builder.append(days).append((days > 1L) ? " \u0434\u043d\u0435\u0439" : " \u0434\u0435\u043d\u044c");
        }
        if (hours > 0L) {
            if (years + months + weeks + days > 0L) {
                builder.append(" ");
            }
            builder.append(hours).append((hours > 1L) ? " \u0447\u0430\u0441\u043e\u0432" : " \u0447\u0430\u0441");
        }
        if (minutes > 0L) {
            if (years + months + weeks + days + hours > 0L) {
                builder.append(" ");
            }
            builder.append(minutes).append((minutes > 1L) ? " \u043c\u0438\u043d\u0443\u0442\u044b" : " \u043c\u0438\u043d\u0443\u0442");
        }
        if (seconds > 0L) {
            if (years + months + weeks + days + hours + minutes > 0L) {
                builder.append(" ");
            }
            builder.append(seconds).append((seconds > 1L) ? " \u0441\u0435\u043a\u0443\u043d\u0434\u044b" : " \u0441\u0435\u043a\u0443\u043d\u0434");
        }
        return builder.toString();
    }
    
    static {
        DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
        TIMESTAMP_FORMAT = new SimpleDateFormat("yy-MM-dd HH:mm:ss");
    }
}
