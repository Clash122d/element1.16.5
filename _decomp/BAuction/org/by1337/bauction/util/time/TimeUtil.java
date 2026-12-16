// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.time;

import java.util.Iterator;
import org.by1337.blib.configuration.YamlContext;
import java.util.List;
import org.by1337.bauction.Main;
import java.util.HashMap;
import java.util.Map;

public class TimeUtil
{
    private Map<String, String> map;
    
    public TimeUtil() {
        this.load();
    }
    
    public void reload() {
        this.load();
    }
    
    public void load() {
        this.map = new HashMap<String, String>();
        final YamlContext context = Main.getCfg().getMessage();
        this.map.put("time-format.ago", context.getAsString("time-format.ago"));
        this.map.put("time-format.in", context.getAsString("time-format.in"));
        this.map.put("time-format.just-now", context.getAsString("time-format.just-now"));
        this.map.put("time-format.never", context.getAsString("time-format.never"));
        for (String format : List.of("formats", "years", "months", "days", "hours", "minutes", "seconds")) {
            for (Map.Entry<String, String> entry : context.getMap("time-format." + format, (Class)String.class).entrySet()) {
                this.map.put("time-format." + format + "." + (String)entry.getKey(), (String)entry.getValue());
            }
        }
    }
    
    public String getFormat(final long time) {
        return this.getFormat(time, true);
    }
    
    public String getFormat(final long time, final boolean prefix) {
        final long currentTimeMillis = System.currentTimeMillis();
        long timeDifferenceMillis = currentTimeMillis - time;
        timeDifferenceMillis = ((timeDifferenceMillis < 0L) ? (-timeDifferenceMillis) : timeDifferenceMillis);
        long seconds = timeDifferenceMillis / 1000L;
        long minutes = seconds / 60L;
        long hours = minutes / 60L;
        long days = hours / 24L;
        long months = days / 30L;
        final long years = months / 12L;
        if (timeDifferenceMillis <= 999L) {
            return this.map.get("time-format.just-now");
        }
        minutes %= 60L;
        seconds %= 60L;
        hours %= 24L;
        days %= 30L;
        months %= 12L;
        final String formattedTime = this.formatTime(years, months, days, hours, minutes, seconds);
        if (!prefix) {
            return formattedTime;
        }
        if (time < currentTimeMillis) {
            return formattedTime + " " + (String)this.map.get("time-format.ago");
        }
        return (String)this.map.get("time-format.in") + " " + formattedTime;
    }
    
    private String formatTime(final long years, final long months, final long days, final long hours, final long minutes, final long seconds) {
        String str = this.getFormat(years, months, days, hours, minutes, seconds);
        if (years != 0L) {
            str = str.replace("%years%", String.format("%s %s", years, this.getPluralForm(years, this.map.getOrDefault("time-format.years.form-1", "?"), this.map.getOrDefault("time-format.years.form-2", "?"), this.map.getOrDefault("time-format.years.form-5", "?"))));
        }
        else {
            str = str.replace("%years%", "");
        }
        if (months != 0L) {
            str = str.replace("%months%", String.format("%s %s", months, this.getPluralForm(months, this.map.getOrDefault("time-format.months.form-1", "?"), this.map.getOrDefault("time-format.months.form-2", "?"), this.map.getOrDefault("time-format.months.form-5", "?"))));
        }
        else {
            str = str.replace("%months%", "");
        }
        if (days != 0L) {
            str = str.replace("%days%", String.format("%s %s", days, this.getPluralForm(days, this.map.getOrDefault("time-format.days.form-1", "?"), this.map.getOrDefault("time-format.days.form-2", "?"), this.map.getOrDefault("time-format.days.form-5", "?"))));
        }
        else {
            str = str.replace("%days%", "");
        }
        if (hours != 0L) {
            str = str.replace("%hours%", String.format("%s %s", hours, this.getPluralForm(hours, this.map.getOrDefault("time-format.hours.form-1", "?"), this.map.getOrDefault("time-format.hours.form-2", "?"), this.map.getOrDefault("time-format.hours.form-5", "?"))));
        }
        else {
            str = str.replace("%hours%", "");
        }
        if (minutes != 0L) {
            str = str.replace("%minutes%", String.format("%s %s", minutes, this.getPluralForm(minutes, this.map.getOrDefault("time-format.minutes.form-1", "?"), this.map.getOrDefault("time-format.minutes.form-2", "?"), this.map.getOrDefault("time-format.minutes.form-5", "?"))));
        }
        else {
            str = str.replace("%minutes%", "");
        }
        if (seconds != 0L) {
            str = str.replace("%seconds%", String.format("%s %s", seconds, this.getPluralForm(seconds, this.map.getOrDefault("time-format.seconds.form-1", "?"), this.map.getOrDefault("time-format.seconds.form-2", "?"), this.map.getOrDefault("time-format.seconds.form-5", "?"))));
        }
        else {
            str = str.replace("%seconds%", "");
        }
        return str;
    }
    
    private String getPluralForm(long number, final String form1, final String form2, final String form5) {
        number = Math.abs(number);
        final long lastDigit = number % 10L;
        final long lastTwoDigits = number % 100L;
        if (lastTwoDigits >= 11L && lastTwoDigits <= 19L) {
            return form5;
        }
        if (lastDigit == 1L) {
            return form1;
        }
        if (lastDigit >= 2L && lastDigit <= 4L) {
            return form2;
        }
        return form5;
    }
    
    private String getFormat(final long years, final long months, final long days, final long hours, final long minutes, final long seconds) {
        final int height = ((years != 0L) ? 8 : 0) ^ ((months != 0L) ? 16 : 0) ^ ((days != 0L) ? 32 : 0) ^ ((hours != 0L) ? 64 : 0) ^ ((minutes != 0L) ? 128 : 0) ^ ((seconds != 0L) ? 256 : 0);
        String str;
        if ((height & 0x8) != 0x0) {
            str = "years";
        }
        else if ((height & 0x10) != 0x0) {
            str = "months";
        }
        else if ((height & 0x20) != 0x0) {
            str = "days";
        }
        else if ((height & 0x40) != 0x0) {
            str = "hours";
        }
        else if ((height & 0x80) != 0x0) {
            str = "minutes";
        }
        else if ((height & 0x100) != 0x0) {
            str = "seconds";
        }
        else {
            Main.getMessage().error("height=" + height);
            str = "error";
        }
        return this.map.getOrDefault("time-format.formats." + str, "error");
    }
}
