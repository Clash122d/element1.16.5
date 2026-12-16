// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards.utils;

import lombok.Generated;

public final class TimeUtils
{
    public static String formattedTime(long timeSecond) {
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
            sb.append(year).append(" ").append("\u0433\u043e\u0434").append((month > 0 || week > 0 || day > 0 || hour > 0 || min > 0 || sec > 0) ? " " : "");
        }
        if (month > 0) {
            sb.append(month).append(" ").append("\u043c\u0435\u0441\u044f\u0446").append((week > 0 || day > 0 || hour > 0 || min > 0 || sec > 0) ? " " : "");
        }
        if (week > 0) {
            sb.append(week).append(" ").append("\u043d\u0435\u0434\u0435\u043b\u044f").append((day > 0 || hour > 0 || min > 0 || sec > 0) ? " " : "");
        }
        if (day > 0) {
            sb.append(day).append(" ").append("\u0434\u0435\u043d\u044c").append((hour > 0 || min > 0 || sec > 0) ? " " : "");
        }
        if (hour > 0) {
            sb.append(hour).append(" ").append("\u0447\u0430\u0441.").append((min > 0 || sec > 0) ? " " : "");
        }
        if (min > 0) {
            sb.append(min).append(" ").append("\u043c\u0438\u043d.").append((sec > 0) ? " " : "");
        }
        if (sec > 0) {
            sb.append(sec).append(" ").append("\u0441\u0435\u043a.");
        }
        return sb.toString();
    }
    
    @Generated
    private TimeUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
