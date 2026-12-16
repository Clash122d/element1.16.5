// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.boards;

import java.time.chrono.ChronoLocalDateTime;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.time.DayOfWeek;

public enum TimedType
{
    ALLTIME, 
    HOURLY, 
    DAILY, 
    WEEKLY, 
    MONTHLY, 
    YEARLY;
    
    private final String lowerName;
    private static DayOfWeek weeklyResetDay;
    
    private TimedType() {
        this.lowerName = this.name().toLowerCase(Locale.ROOT);
    }
    
    public String lowerName() {
        return this.lowerName;
    }
    
    public static List<String> lowerNames() {
        final List<String> names = new ArrayList<String>();
        for (final TimedType type : values()) {
            names.add(type.lowerName());
        }
        return names;
    }
    
    public static void setWeeklyResetDay(final DayOfWeek dayOfWeek) {
        TimedType.weeklyResetDay = dayOfWeek;
    }
    
    public LocalDateTime getNextReset() {
        final LocalDateTime now = LocalDateTime.now();
        switch (this) {
            case ALLTIME: {
                throw new IllegalStateException("ALLTIME doesnt have a reset date!");
            }
            case HOURLY: {
                return now.plusHours(1L).withMinute(0).withSecond(0).withNano(0);
            }
            case DAILY: {
                return now.plusDays(1L).withHour(0).withMinute(0).withSecond(0).withNano(0);
            }
            case WEEKLY: {
                LocalDateTime weekly = now.plusDays(TimedType.weeklyResetDay.getValue() - now.getDayOfWeek().getValue()).withHour(0).withMinute(0).withSecond(0).withNano(0);
                if (weekly.isBefore(now)) {
                    weekly = weekly.plusWeeks(1L);
                }
                return weekly;
            }
            case MONTHLY: {
                return now.plusMonths(1L).withDayOfMonth(1).withHour(0).withMinute(0).withSecond(0).withNano(0);
            }
            case YEARLY: {
                return now.plusYears(1L).withMonth(1).withDayOfMonth(1).withHour(0).withMinute(0).withSecond(0).withNano(0);
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }
    
    public LocalDateTime getEstimatedLastReset() {
        final LocalDateTime now = LocalDateTime.now();
        switch (this) {
            case ALLTIME: {
                throw new IllegalStateException("ALLTIME doesnt have a reset date!");
            }
            case HOURLY: {
                return now.withMinute(0).withSecond(0).withNano(0);
            }
            case DAILY: {
                return now.withHour(0).withMinute(0).withSecond(0).withNano(0);
            }
            case WEEKLY: {
                LocalDateTime weekly = now.minusDays(now.getDayOfWeek().getValue() - TimedType.weeklyResetDay.getValue()).withHour(0).withMinute(0).withSecond(0).withNano(0);
                if (weekly.isAfter(now)) {
                    weekly = weekly.minusWeeks(1L);
                }
                return weekly;
            }
            case MONTHLY: {
                return now.withDayOfMonth(1).withHour(0).withMinute(0).withSecond(0).withNano(0);
            }
            case YEARLY: {
                return now.withMonth(1).withDayOfMonth(1).withHour(0).withMinute(0).withSecond(0).withNano(0);
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }
    
    public static TimedType of(final String string) {
        try {
            return valueOf(string.toUpperCase(Locale.ROOT));
        }
        catch (final IllegalArgumentException e) {
            return null;
        }
    }
    
    static {
        TimedType.weeklyResetDay = DayOfWeek.SUNDAY;
    }
}
