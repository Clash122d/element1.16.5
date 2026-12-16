// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.time;

import java.time.temporal.ChronoUnit;
import java.time.Duration;

public enum DurationFormatter
{
    LONG(false, Integer.MAX_VALUE), 
    CONCISE(true, Integer.MAX_VALUE), 
    CONCISE_LOW_ACCURACY(true, 3);
    
    private static final Unit[] UNITS;
    private final int accuracy;
    private final boolean concise;
    
    private DurationFormatter(final boolean concise, final int accuracy) {
        this.concise = concise;
        this.accuracy = accuracy;
    }
    
    public String format(final Duration duration) {
        return format(duration, this.concise, this.accuracy);
    }
    
    public static String format(final Duration duration, final boolean concise, final int elements) {
        long seconds = duration.getSeconds();
        final StringBuilder output = new StringBuilder();
        int outputSize = 0;
        for (final Unit unit : DurationFormatter.UNITS) {
            final long n = seconds / unit.duration;
            if (n > 0L) {
                seconds -= unit.duration * n;
                output.append(' ').append(n).append(unit.toString(concise, n));
                ++outputSize;
            }
            if (seconds <= 0L) {
                break;
            }
            if (outputSize >= elements) {
                break;
            }
        }
        if (output.length() == 0) {
            return "0" + DurationFormatter.UNITS[DurationFormatter.UNITS.length - 1].toString(concise, 0L);
        }
        return output.substring();
    }
    
    public static String format(final Duration duration, final boolean concise) {
        return format(duration, concise, Integer.MAX_VALUE);
    }
    
    static {
        UNITS = new Unit[] { new Unit(ChronoUnit.YEARS), new Unit(ChronoUnit.MONTHS), new Unit(ChronoUnit.WEEKS), new Unit(ChronoUnit.DAYS), new Unit(ChronoUnit.HOURS), new Unit(ChronoUnit.MINUTES), new Unit(ChronoUnit.SECONDS) };
    }
    
    private static final class Unit
    {
        private final long duration;
        private final String formalStringPlural;
        private final String formalStringSingular;
        private final String conciseString;
        
        Unit(final ChronoUnit unit) {
            this.duration = unit.getDuration().getSeconds();
            this.formalStringPlural = " " + unit.name().toLowerCase();
            this.formalStringSingular = " " + unit.name().substring(0, unit.name().length() - 1).toLowerCase();
            this.conciseString = String.valueOf(Character.toLowerCase(unit.name().charAt(0)));
        }
        
        public String toString(final boolean concise, final long n) {
            if (concise) {
                return this.conciseString;
            }
            return (n == 1L) ? this.formalStringSingular : this.formalStringPlural;
        }
    }
}
