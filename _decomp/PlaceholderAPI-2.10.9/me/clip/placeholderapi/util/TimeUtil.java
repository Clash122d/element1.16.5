// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.util;

import java.time.Duration;

public class TimeUtil
{
    public static String getRemaining(final int seconds, final TimeFormat type) {
        if (seconds < 60) {
            switch (type) {
                case DAYS:
                case HOURS:
                case MINUTES: {
                    return "0";
                }
                case SECONDS: {
                    return String.valueOf(seconds);
                }
                default: {
                    return String.valueOf(seconds);
                }
            }
        }
        else {
            final int minutes = seconds / 60;
            final int s = 60 * minutes;
            final int secondsLeft = seconds - s;
            if (minutes < 60) {
                switch (type) {
                    case DAYS:
                    case HOURS: {
                        return "0";
                    }
                    case MINUTES: {
                        return String.valueOf(minutes);
                    }
                    case SECONDS: {
                        return String.valueOf(secondsLeft);
                    }
                    default: {
                        return String.valueOf(seconds);
                    }
                }
            }
            else if (minutes < 1440) {
                final int hours = minutes / 60;
                final int inMins = 60 * hours;
                final int leftOver = minutes - inMins;
                switch (type) {
                    case DAYS: {
                        return "0";
                    }
                    case HOURS: {
                        return String.valueOf(hours);
                    }
                    case MINUTES: {
                        return String.valueOf(leftOver);
                    }
                    case SECONDS: {
                        return String.valueOf(secondsLeft);
                    }
                    default: {
                        return String.valueOf(seconds);
                    }
                }
            }
            else {
                final int days = minutes / 1440;
                final int inMins = 1440 * days;
                final int leftOver = minutes - inMins;
                if (leftOver < 60) {
                    switch (type) {
                        case DAYS: {
                            return String.valueOf(days);
                        }
                        case HOURS: {
                            return String.valueOf(0);
                        }
                        case MINUTES: {
                            return String.valueOf(leftOver);
                        }
                        case SECONDS: {
                            return String.valueOf(secondsLeft);
                        }
                        default: {
                            return String.valueOf(seconds);
                        }
                    }
                }
                else {
                    final int hours2 = leftOver / 60;
                    final int hoursInMins = 60 * hours2;
                    final int minsLeft = leftOver - hoursInMins;
                    switch (type) {
                        case DAYS: {
                            return String.valueOf(days);
                        }
                        case HOURS: {
                            return String.valueOf(hours2);
                        }
                        case MINUTES: {
                            return String.valueOf(minsLeft);
                        }
                        case SECONDS: {
                            return String.valueOf(secondsLeft);
                        }
                        default: {
                            return String.valueOf(seconds);
                        }
                    }
                }
            }
        }
    }
    
    public static String getTime(final int seconds) {
        return getTime(Duration.ofSeconds(seconds));
    }
    
    public static String getTime(final Duration duration) {
        final StringBuilder builder = new StringBuilder();
        long seconds = duration.getSeconds();
        long minutes = seconds / 60L;
        long hours = minutes / 60L;
        long days = hours / 24L;
        seconds %= 60L;
        minutes %= 60L;
        hours %= 60L;
        days %= 24L;
        if (seconds > 0L) {
            builder.insert(0, seconds + "s");
        }
        if (minutes > 0L) {
            if (builder.length() > 0) {
                builder.insert(0, ' ');
            }
            builder.insert(0, minutes + "m");
        }
        if (hours > 0L) {
            if (builder.length() > 0) {
                builder.insert(0, ' ');
            }
            builder.insert(0, hours + "h");
        }
        if (days > 0L) {
            if (builder.length() > 0) {
                builder.insert(0, ' ');
            }
            builder.insert(0, days + "d");
        }
        return builder.toString();
    }
}
