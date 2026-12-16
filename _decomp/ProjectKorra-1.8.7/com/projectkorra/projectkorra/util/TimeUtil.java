// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.util.concurrent.TimeUnit;

public class TimeUtil
{
    public static String formatTime(long time) {
        String sign = "";
        if (time < 0L) {
            sign = "-";
            time = Math.abs(time);
        }
        final long days = time / TimeUnit.DAYS.toMillis(1L);
        final long hours = time % TimeUnit.DAYS.toMillis(1L) / TimeUnit.HOURS.toMillis(1L);
        final long minutes = time % TimeUnit.HOURS.toMillis(1L) / TimeUnit.MINUTES.toMillis(1L);
        final long seconds = time % TimeUnit.MINUTES.toMillis(1L) / TimeUnit.SECONDS.toMillis(1L);
        String formatted = sign;
        if (days > 0L) {
            formatted = formatted + days + " \u0434\u0435\u043d\u044c ";
        }
        if (hours > 0L) {
            formatted = formatted + hours + " \u0447\u0430\u0441 ";
        }
        if (minutes > 0L) {
            formatted = formatted + minutes + " \u043c\u0438\u043d. ";
        }
        if (seconds >= 0L) {
            formatted = formatted + seconds + " \u0441\u0435\u043a.";
        }
        return formatted;
    }
}
