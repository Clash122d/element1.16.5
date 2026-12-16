// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Time;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum timeModifier
{
    s(1), 
    m(60), 
    h(3600), 
    d(86400), 
    w(604800), 
    M(2592000), 
    Y(31536000);
    
    static Pattern patern;
    private int modifier;
    
    private timeModifier(final int modifier) {
        this.modifier = 0;
        this.modifier = modifier;
    }
    
    public int getModifier() {
        return this.modifier;
    }
    
    public void setModifier(final int modifier) {
        this.modifier = modifier;
    }
    
    public static Long getTimeRangeFromString(String time) {
        try {
            return Long.parseLong(time);
        }
        catch (final Exception ex) {
            final Matcher match = timeModifier.patern.matcher(time);
            Long total = null;
            while (match.find()) {
                final String t = match.group(1);
                for (final timeModifier one : values()) {
                    if (t.endsWith(one.name())) {
                        try {
                            final Long amount = Long.parseLong(t.substring(0, t.length() - one.name().length()));
                            time = time.replace(t, "");
                            if (total == null) {
                                total = 0L;
                            }
                            total += amount * one.getModifier();
                        }
                        catch (final Exception e) {
                            break;
                        }
                    }
                }
            }
            if (!time.isEmpty()) {
                return null;
            }
            return total;
        }
    }
    
    public static Double getDoubleTimeRangeFromString(String time) {
        try {
            return Double.parseDouble(time);
        }
        catch (final Exception ex) {
            final Matcher match = timeModifier.patern.matcher(time);
            Double total = null;
            while (match.find()) {
                final String t = match.group(1);
                for (final timeModifier one : values()) {
                    if (t.endsWith(one.name())) {
                        try {
                            final Double amount = Double.parseDouble(t.substring(0, t.length() - one.name().length()));
                            time = time.replace(t, "");
                            if (total == null) {
                                total = 0.0;
                            }
                            total += amount * one.getModifier();
                        }
                        catch (final Exception e) {
                            break;
                        }
                    }
                }
            }
            if (!time.isEmpty()) {
                return null;
            }
            return total;
        }
    }
    
    static {
        timeModifier.patern = Pattern.compile("(\\d+[mshdwMY])");
    }
}
