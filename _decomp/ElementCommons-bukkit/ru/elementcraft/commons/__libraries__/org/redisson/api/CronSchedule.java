// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.TimeZone;
import java.time.ZoneId;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.CronExpression;

public final class CronSchedule
{
    private final CronExpression expression;
    private final ZoneId zoneId;
    
    CronSchedule(final CronExpression expression, final ZoneId zoneId) {
        this.expression = expression;
        this.zoneId = zoneId;
    }
    
    public static CronSchedule of(final String expression) {
        return of(expression, ZoneId.systemDefault());
    }
    
    public static CronSchedule of(final String expression, final ZoneId zoneId) {
        final CronExpression ce = new CronExpression(expression);
        ce.setTimeZone(TimeZone.getTimeZone(zoneId));
        return new CronSchedule(ce, zoneId);
    }
    
    public static CronSchedule dailyAtHourAndMinute(final int hour, final int minute) {
        final String expression = String.format("0 %d %d ? * *", minute, hour);
        return of(expression);
    }
    
    public static CronSchedule dailyAtHourAndMinute(final int hour, final int minute, final ZoneId zoneId) {
        final String expression = String.format("0 %d %d ? * *", minute, hour);
        return of(expression, zoneId);
    }
    
    public static CronSchedule weeklyOnDayAndHourAndMinute(final int hour, final int minute, final Integer... daysOfWeek) {
        if (daysOfWeek == null || daysOfWeek.length == 0) {
            throw new IllegalArgumentException("You must specify at least one day of week.");
        }
        String expression = String.format("0 %d %d ? * %d", minute, hour, daysOfWeek[0]);
        for (int i = 1; i < daysOfWeek.length; ++i) {
            expression = expression + "," + daysOfWeek[i];
        }
        return of(expression);
    }
    
    public static CronSchedule weeklyOnDayAndHourAndMinute(final int hour, final int minute, final ZoneId zoneId, final Integer... daysOfWeek) {
        if (daysOfWeek == null || daysOfWeek.length == 0) {
            throw new IllegalArgumentException("You must specify at least one day of week.");
        }
        String expression = String.format("0 %d %d ? * %d", minute, hour, daysOfWeek[0]);
        for (int i = 1; i < daysOfWeek.length; ++i) {
            expression = expression + "," + daysOfWeek[i];
        }
        return of(expression, zoneId);
    }
    
    public static CronSchedule monthlyOnDayAndHourAndMinute(final int dayOfMonth, final int hour, final int minute) {
        final String expression = String.format("0 %d %d %d * ?", minute, hour, dayOfMonth);
        return of(expression);
    }
    
    public static CronSchedule monthlyOnDayAndHourAndMinute(final int dayOfMonth, final int hour, final int minute, final ZoneId zoneId) {
        final String expression = String.format("0 %d %d %d * ?", minute, hour, dayOfMonth);
        return of(expression, zoneId);
    }
    
    public CronExpression getExpression() {
        return this.expression;
    }
    
    public ZoneId getZoneId() {
        return this.zoneId;
    }
}
