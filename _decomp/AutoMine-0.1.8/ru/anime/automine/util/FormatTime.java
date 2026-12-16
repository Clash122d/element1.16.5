// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine.util;

import ru.anime.automine.Main;

public class FormatTime
{
    private static String timeFormat;
    
    public static String integerFormat(final int Sec) {
        final int hour = Sec / 3600;
        final int min = Sec % 3600 / 60;
        final int sec = Sec % 60;
        String sHour;
        if (hour < 10) {
            sHour = "0" + hour;
        }
        else {
            sHour = String.valueOf(hour);
        }
        String sMin;
        if (min < 10) {
            sMin = "0" + min;
        }
        else {
            sMin = String.valueOf(min);
        }
        String sSec;
        if (sec < 10) {
            sSec = "0" + sec;
        }
        else {
            sSec = String.valueOf(sec);
        }
        String str = Main.getCfg().getString("timeFormat");
        if (str == null) {
            return hour + ":" + min + ":" + sec;
        }
        str = str.replace("h", sHour);
        str = str.replace("m", sMin);
        str = str.replace("s", sSec);
        return str;
    }
    
    public static String stringFormat(final int Sec) {
        final int hour = Sec / 3600;
        final int min = Sec % 3600 / 60;
        final int sec = Sec % 60;
        final StringBuilder formattedTime = new StringBuilder();
        if (hour > 0) {
            formattedTime.append(formatUnit(hour, "\u0447\u0430\u0441", "\u0447\u0430\u0441\u0430", "\u0447\u0430\u0441\u043e\u0432")).append(" ");
        }
        if (min > 0) {
            formattedTime.append(formatUnit(min, "\u043c\u0438\u043d\u0443\u0442\u0430", "\u043c\u0438\u043d\u0443\u0442\u044b", "\u043c\u0438\u043d\u0443\u0442")).append(" ");
        }
        if (hour == 0 && min == 0 && sec > 0) {
            formattedTime.append(formatUnit(sec, "\u0441\u0435\u043a\u0443\u043d\u0434\u0430", "\u0441\u0435\u043a\u0443\u043d\u0434\u044b", "\u0441\u0435\u043a\u0443\u043d\u0434"));
        }
        if (hour == 0 && min == 0 && sec == 0) {
            formattedTime.append(formatUnit(sec, "\u0441\u0435\u043a\u0443\u043d\u0434", "\u0441\u0435\u043a\u0443\u043d\u0434", "\u0441\u0435\u043a\u0443\u043d\u0434"));
        }
        return formattedTime.toString().trim();
    }
    
    private static String formatUnit(int value, final String form1, final String form2, final String form5) {
        value = Math.abs(value);
        final int remainder10 = value % 10;
        final int remainder11 = value % 100;
        if (remainder10 == 1 && remainder11 != 11) {
            return String.format("%d %s", value, form1);
        }
        if (remainder10 >= 2 && remainder10 <= 4 && (remainder11 < 10 || remainder11 >= 20)) {
            return String.format("%d %s", value, form2);
        }
        return String.format("%d %s", value, form5);
    }
}
