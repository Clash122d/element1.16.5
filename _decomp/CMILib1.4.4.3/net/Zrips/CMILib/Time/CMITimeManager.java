// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Time;

import java.util.Collection;
import java.util.LinkedList;
import java.util.Arrays;
import net.Zrips.CMILib.Locale.LC;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.ArrayList;
import java.util.List;

public class CMITimeManager
{
    static double tPHour;
    static double tPMin;
    static double tPSec;
    static int dayTime;
    static int sunriseTime;
    static int sunsetTime;
    static int nightTime;
    private List<String> worlds;
    
    public CMITimeManager() {
        this.worlds = new ArrayList<String>();
    }
    
    public List<String> getWorlds() {
        return this.worlds;
    }
    
    public static int timeInInt() {
        return timeInInt(System.currentTimeMillis());
    }
    
    public static int timeInInt(final Long time) {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time);
        return Integer.valueOf(new SimpleDateFormat("YYMMdd").format(calendar.getTime()));
    }
    
    public static String to24hour(final Long ticks) {
        long hours = ticks / 1000L + 6L;
        final long minutes = ticks % 1000L * 60L / 1000L;
        if (hours >= 24L) {
            hours -= 24L;
        }
        return hours + ":" + ((minutes < 10L) ? ("0" + minutes) : Long.valueOf(minutes));
    }
    
    public static String to24hourShort(final Long ticks) {
        return to24hourShort(ticks, true);
    }
    
    public static String to24hourShort(Long ticks, final boolean trim) {
        final long years = ticks / 1000L / 60L / 60L / 24L / 365L;
        ticks -= years * 1000L * 60L * 60L * 24L * 365L;
        final long days = ticks / 1000L / 60L / 60L / 24L;
        ticks -= days * 1000L * 60L * 60L * 24L;
        final long hours = ticks / 1000L / 60L / 60L;
        ticks -= hours * 1000L * 60L * 60L;
        final long minutes = ticks / 1000L / 60L;
        ticks -= minutes * 1000L * 60L;
        final long sec = ticks / 1000L;
        ticks -= sec * 1000L;
        String time = "";
        if (years > 0L) {
            time += ((years == 1L) ? LC.info_oneYear.getLocale("[years]", years) : LC.info_years.getLocale("[years]", years));
        }
        if (days > 0L || (!trim && years > 0L)) {
            time += ((days == 1L) ? LC.info_oneDay.getLocale("[days]", days) : LC.info_day.getLocale("[days]", days));
        }
        if (hours > 0L || (!trim && (days > 0L || years > 0L))) {
            time += ((hours == 1L) ? LC.info_oneHour.getLocale("[hours]", hours) : LC.info_hour.getLocale("[hours]", hours));
        }
        if (minutes > 0L || (!trim && (hours > 0L || days > 0L || years > 0L))) {
            time += LC.info_min.getLocale("[mins]", minutes);
        }
        if (sec > 0L || (!trim && (minutes > 0L || hours > 0L || days > 0L || years > 0L))) {
            time += LC.info_sec.getLocale("[secs]", sec);
        }
        if (time.isEmpty()) {
            time += LC.info_sec.getLocale("[secs]", 0);
        }
        return time;
    }
    
    public static String to24hourAproximateShort(Long ticks, final boolean trim) {
        final long years = ticks / 1000L / 60L / 60L / 24L / 365L;
        if (years > 0L) {
            ticks = ticks / 1000L / 60L / 60L / 24L * 1000L * 60L * 60L * 24L;
        }
        ticks -= years * 1000L * 60L * 60L * 24L * 365L;
        int months = 0;
        int weeks = 0;
        long days = ticks / 1000L / 60L / 60L / 24L;
        if (days > 30L) {
            months = (int)(days / 30L);
            days -= months * 30;
        }
        if (days > 7L) {
            weeks = (int)(days / 7L);
            days -= weeks * 7;
        }
        if (months > 0) {
            ticks = ticks / 1000L / 60L / 60L * 1000L * 60L * 60L;
        }
        if (weeks > 0) {
            ticks = ticks / 1000L / 60L * 1000L * 60L;
        }
        ticks -= months * 1000L * 60L * 60L * 24L * 30L;
        ticks -= weeks * 1000L * 60L * 60L * 24L * 7L;
        ticks -= days * 1000L * 60L * 60L * 24L;
        final long hours = ticks / 1000L / 60L / 60L;
        ticks -= hours * 1000L * 60L * 60L;
        final long minutes = ticks / 1000L / 60L;
        ticks -= minutes * 1000L * 60L;
        final long sec = ticks / 1000L;
        ticks -= sec * 1000L;
        String time = "";
        if (years > 0L) {
            time += ((years == 1L) ? LC.info_oneYear.getLocale("[years]", years) : LC.info_years.getLocale("[years]", years));
        }
        if (months > 0 || (!trim && years > 0L)) {
            time += ((months == 1) ? LC.info_oneMonth.getLocale("[months]", months) : LC.info_months.getLocale("[months]", months));
        }
        if (weeks > 0 || (!trim && (months > 0 || years > 0L))) {
            time += ((weeks == 1) ? LC.info_oneWeek.getLocale("[weeks]", weeks) : LC.info_weeks.getLocale("[weeks]", weeks));
        }
        if (days > 0L || (!trim && (weeks > 0 || months > 0) && years == 0L)) {
            time += ((days == 1L) ? LC.info_oneDay.getLocale("[days]", days) : LC.info_day.getLocale("[days]", days));
        }
        if (hours > 0L || (!trim && (days > 0L || weeks > 0 || months > 0 || years > 0L))) {
            time += ((hours == 1L) ? LC.info_oneHour.getLocale("[hours]", hours) : LC.info_hour.getLocale("[hours]", hours));
        }
        if (minutes > 0L || (!trim && (hours > 0L || days > 0L || weeks > 0 || months > 0 || years > 0L))) {
            time += LC.info_min.getLocale("[mins]", minutes);
        }
        if (sec > 0L || (!trim && (minutes > 0L || hours > 0L || days > 0L || weeks > 0 || months > 0 || years > 0L))) {
            time += LC.info_sec.getLocale("[secs]", sec);
        }
        if (time.isEmpty()) {
            time += LC.info_sec.getLocale("[secs]", 0);
        }
        return time;
    }
    
    public static String toOnlyHoursShort(Long ticks, final boolean trim, final boolean includeMinutes) {
        final long years = ticks / 1000L / 60L / 60L / 24L / 365L;
        ticks -= years * 1000L * 60L * 60L * 24L * 365L;
        final long days = ticks / 1000L / 60L / 60L / 24L;
        ticks -= days * 1000L * 60L * 60L * 24L;
        long hours = ticks / 1000L / 60L / 60L;
        ticks -= hours * 1000L * 60L * 60L;
        final long minutes = ticks / 1000L / 60L;
        ticks -= minutes * 1000L * 60L;
        final long sec = ticks / 1000L;
        ticks -= sec * 1000L;
        String time = "";
        hours += years * 365L * 24L + days * 24L;
        String fraction = "";
        if (minutes != 0L && !trim && !includeMinutes) {
            fraction = "." + minutes * 100L / 60L;
        }
        if (hours > 0L || (!trim && (days > 0L || years > 0L))) {
            time += ((hours == 1L) ? LC.info_oneHour.getLocale("[hours]", hours + fraction) : LC.info_hour.getLocale("[hours]", hours + fraction));
        }
        if (includeMinutes && (minutes > 0L || (!trim && (hours > 0L || days > 0L || years > 0L)))) {
            time += LC.info_min.getLocale("[mins]", minutes);
        }
        return time;
    }
    
    public static String to12hour(final Long ticks) {
        long hours = ticks / 1000L + 6L;
        final long minutes = ticks % 1000L * 60L / 1000L;
        if (hours >= 24L) {
            hours -= 24L;
        }
        String form = LC.info_variables_am.getLocale(new Object[0]);
        if (hours >= 12L) {
            form = LC.info_variables_pm.getLocale(new Object[0]);
        }
        if (hours > 12L) {
            hours -= 12L;
        }
        return hours + ":" + ((minutes < 10L) ? ("0" + minutes) : Long.valueOf(minutes)) + form;
    }
    
    public static TimeInfo convertToTicks(final TimeInfo tInfo) {
        final double minticks = tInfo.getMinutes() * CMITimeManager.tPMin * 100.0 % 100.0;
        double Fmin = tInfo.getMinutes() * CMITimeManager.tPMin;
        if (minticks > 60.0) {
            Fmin += 2.0;
        }
        else if (minticks > 30.0) {
            ++Fmin;
        }
        tInfo.setTicks((int)(tInfo.getHours() * CMITimeManager.tPHour + Fmin + tInfo.getSeconds() * CMITimeManager.tPSec));
        tInfo.setTicks(tInfo.getTicks() - 6000);
        tInfo.setTicks((tInfo.getTicks() < 0) ? (24000 - tInfo.getTicks()) : tInfo.getTicks());
        tInfo.setTicks((tInfo.getTicks() > 24000) ? (24000 - tInfo.getTicks() % 24000) : tInfo.getTicks());
        return tInfo;
    }
    
    public static TimeInfo stringToTimeInfo(String time) {
        final TimeInfo tInfo = new TimeInfo();
        time = time.toLowerCase();
        final List<String> splited = new ArrayList<String>();
        int additional = 0;
        if (time.contains("pm")) {
            time = time.replace("pm", "");
            additional = 12;
        }
        else if (time.contains("am")) {
            time = time.replace("am", "");
        }
        else if (time.contains("ticks")) {
            time = time.replace("ticks", "");
            long ticks = -1L;
            try {
                ticks = Long.parseLong(time);
            }
            catch (final NumberFormatException e) {
                return tInfo;
            }
            if (ticks < 0L) {
                return tInfo;
            }
            tInfo.setTicks((int)ticks);
            return tInfo;
        }
        if (time.contains(":")) {
            splited.addAll(new LinkedList<String>(Arrays.asList(time.split(":"))));
        }
        else {
            splited.add(time);
        }
        try {
            tInfo.setHours(Integer.parseInt(splited.get(0)));
        }
        catch (final NumberFormatException ex) {}
        if (tInfo.getHours() > 24 || tInfo.getHours() < 0) {
            tInfo.setHours(-1);
        }
        if (splited.size() > 1) {
            try {
                tInfo.setMinutes(Integer.parseInt(splited.get(1)));
            }
            catch (final NumberFormatException ex2) {}
        }
        if (tInfo.getMinutes() > 60 || tInfo.getMinutes() < 0) {
            tInfo.setHours(-1);
        }
        if (splited.size() > 2) {
            try {
                tInfo.setSeconds(Integer.parseInt(splited.get(2)));
            }
            catch (final NumberFormatException ex3) {}
        }
        if (tInfo.getSeconds() > 60 || tInfo.getSeconds() < 0) {
            tInfo.setHours(-1);
        }
        tInfo.setHours(tInfo.getHours() + additional);
        return tInfo;
    }
    
    public static String MiliToDate(final long currentTime) {
        final SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTime);
        return formatter.format(calendar.getTime());
    }
    
    public static int[] splitToComponentDate(final Long biggys) {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(biggys);
        final int mYear = calendar.get(1);
        final int mMonth = calendar.get(2);
        final int mDay = calendar.get(5);
        final int[] ints = { mYear, mMonth, mDay };
        return ints;
    }
    
    public static int[] splitToComponentTimes(final Long biggys) {
        final int biggy = (int)(System.currentTimeMillis() - biggys) / 1000;
        final int hours = biggy / 3600;
        final int mins = biggy % 3600 / 60;
        final int secs = biggy % 60;
        final int[] ints = { hours, mins, secs };
        return ints;
    }
    
    static {
        CMITimeManager.tPHour = 1000.0;
        CMITimeManager.tPMin = 16.666666666666668;
        CMITimeManager.tPSec = 0.2777777777777778;
        CMITimeManager.dayTime = 600;
        CMITimeManager.sunriseTime = 90;
        CMITimeManager.sunsetTime = 90;
        CMITimeManager.nightTime = 420;
    }
}
