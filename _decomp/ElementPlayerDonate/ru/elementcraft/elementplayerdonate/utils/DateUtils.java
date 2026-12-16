// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementplayerdonate.utils;

import lombok.Generated;

public final class DateUtils
{
    public static String formattedTimeShort(final long time) {
        final long timeSecond = time / 1000L;
        if (timeSecond <= 0L) {
            return "0 \u0441\u0435\u043a\u0443\u043d\u0434";
        }
        final int days = (int)(timeSecond / 86400L);
        final int hours = (int)(timeSecond % 86400L / 3600L);
        final int minutes = (int)(timeSecond % 3600L / 60L);
        final int seconds = (int)(timeSecond % 60L);
        final StringBuilder sb = new StringBuilder();
        if (days > 0) {
            sb.append(days).append(" ").append(convertSu(days, "\u0434\u0435\u043d\u044c", "\u0434\u043d\u044f", "\u0434\u043d\u0435\u0439")).append((hours > 0 || minutes > 0 || seconds > 0) ? " " : "");
        }
        if (hours > 0) {
            sb.append(hours).append(" ").append(convertSu(hours, "\u0447\u0430\u0441", "\u0447\u0430\u0441\u0430", "\u0447\u0430\u0441\u043e\u0432")).append((minutes > 0 || seconds > 0) ? " " : "");
        }
        if (minutes > 0) {
            sb.append(minutes).append(" ").append(convertSu(minutes, "\u043c\u0438\u043d\u0443\u0442\u0430", "\u043c\u0438\u043d\u0443\u0442\u044b", "\u043c\u0438\u043d\u0443\u0442")).append((seconds > 0) ? " " : "");
        }
        if (seconds > 0 && days == 0 && hours == 0) {
            sb.append(seconds).append(" ").append(convertSu(seconds, "\u0441\u0435\u043a\u0443\u043d\u0434\u0430", "\u0441\u0435\u043a\u0443\u043d\u0434\u044b", "\u0441\u0435\u043a\u0443\u043d\u0434"));
        }
        return sb.toString();
    }
    
    public static String formattedTimeLong(final long time) {
        long timeSecond = time / 1000L;
        if (timeSecond <= 0L) {
            return "0 \u0441\u0435\u043a\u0443\u043d\u0434";
        }
        final int day = (int)(timeSecond / 86400L);
        timeSecond -= day * 86400L;
        final int hour = (int)(timeSecond / 3600L);
        final StringBuilder sb = new StringBuilder();
        if (day > 0) {
            sb.append(day).append(" ").append(convertSu(day, "\u0434\u0435\u043d\u044c", "\u0434\u043d\u044f", "\u0434\u043d\u0435\u0439")).append((hour > 0) ? " " : "");
        }
        if (hour > 0) {
            sb.append(hour).append(" ").append(convertSu(hour, "\u0447\u0430\u0441", "\u0447\u0430\u0441\u0430", "\u0447\u0430\u0441\u043e\u0432"));
        }
        return sb.toString();
    }
    
    private static String convertSu(long n, final String s1, final String s2, final String s3) {
        n = Math.abs(n) % 100L;
        final long n2 = n % 10L;
        if (n > 10L && n < 20L) {
            return s3;
        }
        if (n2 > 1L && n2 < 5L) {
            return s2;
        }
        if (n2 == 1L) {
            return s1;
        }
        return s3;
    }
    
    @Generated
    private DateUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
