// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.utils;

import lombok.Generated;
import java.util.Calendar;
import java.util.regex.Matcher;
import java.util.GregorianCalendar;
import java.util.regex.Pattern;

public final class DateUtils
{
    private static final Pattern TIME_PATTERN;
    private static final int MAX_YEARS = 100;
    
    public static long parseDateDiff(final String time, final boolean future) {
        final Matcher m = DateUtils.TIME_PATTERN.matcher(time);
        int years = 0;
        int months = 0;
        int weeks = 0;
        int days = 0;
        int hours = 0;
        int minutes = 0;
        int seconds = 0;
        boolean found = false;
        while (m.find()) {
            if (m.group() != null) {
                if (m.group().isEmpty()) {
                    continue;
                }
                for (int i = 0; i < m.groupCount(); ++i) {
                    if (m.group(i) != null && !m.group(i).isEmpty()) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    continue;
                }
                if (m.group(1) != null && !m.group(1).isEmpty()) {
                    years = Integer.parseInt(m.group(1));
                }
                if (m.group(2) != null && !m.group(2).isEmpty()) {
                    months = Integer.parseInt(m.group(2));
                }
                if (m.group(3) != null && !m.group(3).isEmpty()) {
                    weeks = Integer.parseInt(m.group(3));
                }
                if (m.group(4) != null && !m.group(4).isEmpty()) {
                    days = Integer.parseInt(m.group(4));
                }
                if (m.group(5) != null && !m.group(5).isEmpty()) {
                    hours = Integer.parseInt(m.group(5));
                }
                if (m.group(6) != null && !m.group(6).isEmpty()) {
                    minutes = Integer.parseInt(m.group(6));
                }
                if (m.group(7) != null && !m.group(7).isEmpty()) {
                    seconds = Integer.parseInt(m.group(7));
                    break;
                }
                break;
            }
        }
        final Calendar c = new GregorianCalendar();
        if (years > 0) {
            if (years > 100) {
                years = 100;
            }
            c.add(1, years * (future ? 1 : -1));
        }
        if (months > 0) {
            c.add(2, months * (future ? 1 : -1));
        }
        if (weeks > 0) {
            c.add(3, weeks * (future ? 1 : -1));
        }
        if (days > 0) {
            c.add(5, days * (future ? 1 : -1));
        }
        if (hours > 0) {
            c.add(11, hours * (future ? 1 : -1));
        }
        if (minutes > 0) {
            c.add(12, minutes * (future ? 1 : -1));
        }
        if (seconds > 0) {
            c.add(13, seconds * (future ? 1 : -1));
        }
        final Calendar max = new GregorianCalendar();
        max.add(1, 10);
        if (c.after(max)) {
            return max.getTimeInMillis();
        }
        return c.getTimeInMillis();
    }
    
    public static String formattedTime(final long time) {
        long timeSecond = time / 1000L;
        if (timeSecond <= 0L) {
            return "0 \u0441\u0435\u043a\u0443\u043d\u0434";
        }
        final int year = (int)(timeSecond / 31536000L);
        timeSecond -= year * 31536000L;
        final int month = (int)(timeSecond / 2678400L);
        timeSecond -= month * 2678400L;
        final int week = (int)(timeSecond / 604800L);
        timeSecond -= week * 604800L;
        final int day = (int)(timeSecond / 86400L);
        timeSecond -= day * 86400L;
        final int hour = (int)(timeSecond / 3600L);
        timeSecond -= hour * 3600L;
        final int min = (int)(timeSecond / 60L);
        timeSecond -= min * 60L;
        final int sec = (int)timeSecond;
        final StringBuilder sb = new StringBuilder();
        if (year > 0) {
            sb.append(year).append(" ").append(convertSu(year, "\u0433\u043e\u0434", "\u0433\u043e\u0434\u0430", "\u043b\u0435\u0442")).append((month > 0 || week > 0 || day > 0 || hour > 0 || min > 0 || sec > 0) ? " " : "");
        }
        if (month > 0) {
            sb.append(month).append(" ").append(convertSu(month, "\u043c\u0435\u0441\u044f\u0446", "\u043c\u0435\u0441\u044f\u0446\u0430", "\u043c\u0435\u0441\u044f\u0446\u0435\u0432")).append((week > 0 || day > 0 || hour > 0 || min > 0 || sec > 0) ? " " : "");
        }
        if (week > 0) {
            sb.append(week).append(" ").append(convertSu(week, "\u043d\u0435\u0434\u0435\u043b\u044e", "\u043d\u0435\u0434\u0435\u043b\u0438", "\u043d\u0435\u0434\u0435\u043b\u044c")).append((day > 0 || hour > 0 || min > 0 || sec > 0) ? " " : "");
        }
        if (day > 0) {
            sb.append(day).append(" ").append(convertSu(day, "\u0434\u0435\u043d\u044c", "\u0434\u043d\u044f", "\u0434\u043d\u0435\u0439")).append((hour > 0 || min > 0 || sec > 0) ? " " : "");
        }
        if (hour > 0) {
            sb.append(hour).append(" ").append(convertSu(hour, "\u0447\u0430\u0441", "\u0447\u0430\u0441\u0430", "\u0447\u0430\u0441\u043e\u0432")).append((min > 0 || sec > 0) ? " " : "");
        }
        if (min > 0) {
            sb.append(min).append(" ").append(convertSu(min, "\u043c\u0438\u043d\u0443\u0442\u0443", "\u043c\u0438\u043d\u0443\u0442\u044b", "\u043c\u0438\u043d\u0443\u0442")).append((sec > 0) ? " " : "");
        }
        if (sec > 0) {
            sb.append(sec).append(" ").append(convertSu(sec, "\u0441\u0435\u043a\u0443\u043d\u0434\u0443", "\u0441\u0435\u043a\u0443\u043d\u0434\u044b", "\u0441\u0435\u043a\u0443\u043d\u0434"));
        }
        return sb.toString();
    }
    
    public static String convertSu(long n, final String s1, final String s2, final String s3) {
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
    
    static {
        TIME_PATTERN = Pattern.compile("(?:([0-9]+)\\s*y[a-z]*[,\\s]*)?(?:([0-9]+)\\s*mo[a-z]*[,\\s]*)?(?:([0-9]+)\\s*w[a-z]*[,\\s]*)?(?:([0-9]+)\\s*d[a-z]*[,\\s]*)?(?:([0-9]+)\\s*h[a-z]*[,\\s]*)?(?:([0-9]+)\\s*m[a-z]*[,\\s]*)?(?:([0-9]+)\\s*(?:s[a-z]*)?)?", 2);
    }
}
