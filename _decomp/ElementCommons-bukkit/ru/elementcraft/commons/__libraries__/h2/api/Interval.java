// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.api;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.IntervalUtils;

public final class Interval
{
    private final IntervalQualifier qualifier;
    private final boolean negative;
    private final long leading;
    private final long remaining;
    
    public static Interval ofYears(final long a) {
        return new Interval(IntervalQualifier.YEAR, a < 0L, Math.abs(a), 0L);
    }
    
    public static Interval ofMonths(final long a) {
        return new Interval(IntervalQualifier.MONTH, a < 0L, Math.abs(a), 0L);
    }
    
    public static Interval ofDays(final long a) {
        return new Interval(IntervalQualifier.DAY, a < 0L, Math.abs(a), 0L);
    }
    
    public static Interval ofHours(final long a) {
        return new Interval(IntervalQualifier.HOUR, a < 0L, Math.abs(a), 0L);
    }
    
    public static Interval ofMinutes(final long a) {
        return new Interval(IntervalQualifier.MINUTE, a < 0L, Math.abs(a), 0L);
    }
    
    public static Interval ofSeconds(final long a) {
        return new Interval(IntervalQualifier.SECOND, a < 0L, Math.abs(a), 0L);
    }
    
    public static Interval ofSeconds(long n, int n2) {
        final boolean b = (n | (long)n2) < 0L;
        if (b) {
            if (n > 0L || n2 > 0) {
                throw new IllegalArgumentException();
            }
            n = -n;
            n2 = -n2;
        }
        return new Interval(IntervalQualifier.SECOND, b, n, n2);
    }
    
    public static Interval ofNanos(long n) {
        final boolean b = n < 0L;
        if (b) {
            n = -n;
            if (n < 0L) {
                return new Interval(IntervalQualifier.SECOND, true, 9223372036L, 854775808L);
            }
        }
        return new Interval(IntervalQualifier.SECOND, b, n / 1000000000L, n % 1000000000L);
    }
    
    public static Interval ofYearsMonths(long n, int n2) {
        final boolean b = (n | (long)n2) < 0L;
        if (b) {
            if (n > 0L || n2 > 0) {
                throw new IllegalArgumentException();
            }
            n = -n;
            n2 = -n2;
        }
        return new Interval(IntervalQualifier.YEAR_TO_MONTH, b, n, n2);
    }
    
    public static Interval ofDaysHours(long n, int n2) {
        final boolean b = (n | (long)n2) < 0L;
        if (b) {
            if (n > 0L || n2 > 0) {
                throw new IllegalArgumentException();
            }
            n = -n;
            n2 = -n2;
        }
        return new Interval(IntervalQualifier.DAY_TO_HOUR, b, n, n2);
    }
    
    public static Interval ofDaysHoursMinutes(long n, int n2, int n3) {
        final boolean b = (n | (long)n2 | (long)n3) < 0L;
        if (b) {
            if (n > 0L || n2 > 0 || n3 > 0) {
                throw new IllegalArgumentException();
            }
            n = -n;
            n2 = -n2;
            n3 = -n3;
            if ((n2 | n3) < 0) {
                throw new IllegalArgumentException();
            }
        }
        if (n3 >= 60) {
            throw new IllegalArgumentException();
        }
        return new Interval(IntervalQualifier.DAY_TO_MINUTE, b, n, n2 * 60L + n3);
    }
    
    public static Interval ofDaysHoursMinutesSeconds(final long n, final int n2, final int n3, final int n4) {
        return ofDaysHoursMinutesNanos(n, n2, n3, n4 * 1000000000L);
    }
    
    public static Interval ofDaysHoursMinutesNanos(long n, int n2, int n3, long n4) {
        final boolean b = (n | (long)n2 | (long)n3 | n4) < 0L;
        if (b) {
            if (n > 0L || n2 > 0 || n3 > 0 || n4 > 0L) {
                throw new IllegalArgumentException();
            }
            n = -n;
            n2 = -n2;
            n3 = -n3;
            n4 = -n4;
            if (((long)(n2 | n3) | n4) < 0L) {
                throw new IllegalArgumentException();
            }
        }
        if (n3 >= 60 || n4 >= 60000000000L) {
            throw new IllegalArgumentException();
        }
        return new Interval(IntervalQualifier.DAY_TO_SECOND, b, n, (n2 * 60L + n3) * 60000000000L + n4);
    }
    
    public static Interval ofHoursMinutes(long n, int n2) {
        final boolean b = (n | (long)n2) < 0L;
        if (b) {
            if (n > 0L || n2 > 0) {
                throw new IllegalArgumentException();
            }
            n = -n;
            n2 = -n2;
        }
        return new Interval(IntervalQualifier.HOUR_TO_MINUTE, b, n, n2);
    }
    
    public static Interval ofHoursMinutesSeconds(final long n, final int n2, final int n3) {
        return ofHoursMinutesNanos(n, n2, n3 * 1000000000L);
    }
    
    public static Interval ofHoursMinutesNanos(long n, int n2, long n3) {
        final boolean b = (n | (long)n2 | n3) < 0L;
        if (b) {
            if (n > 0L || n2 > 0 || n3 > 0L) {
                throw new IllegalArgumentException();
            }
            n = -n;
            n2 = -n2;
            n3 = -n3;
            if (((long)n2 | n3) < 0L) {
                throw new IllegalArgumentException();
            }
        }
        if (n3 >= 60000000000L) {
            throw new IllegalArgumentException();
        }
        return new Interval(IntervalQualifier.HOUR_TO_SECOND, b, n, n2 * 60000000000L + n3);
    }
    
    public static Interval ofMinutesSeconds(final long n, final int n2) {
        return ofMinutesNanos(n, n2 * 1000000000L);
    }
    
    public static Interval ofMinutesNanos(long n, long n2) {
        final boolean b = (n | n2) < 0L;
        if (b) {
            if (n > 0L || n2 > 0L) {
                throw new IllegalArgumentException();
            }
            n = -n;
            n2 = -n2;
        }
        return new Interval(IntervalQualifier.MINUTE_TO_SECOND, b, n, n2);
    }
    
    public Interval(final IntervalQualifier qualifier, final boolean b, final long leading, final long remaining) {
        this.qualifier = qualifier;
        try {
            this.negative = IntervalUtils.validateInterval(qualifier, b, leading, remaining);
        }
        catch (final DbException ex) {
            throw new IllegalArgumentException();
        }
        this.leading = leading;
        this.remaining = remaining;
    }
    
    public IntervalQualifier getQualifier() {
        return this.qualifier;
    }
    
    public boolean isNegative() {
        return this.negative;
    }
    
    public long getLeading() {
        return this.leading;
    }
    
    public long getRemaining() {
        return this.remaining;
    }
    
    public long getYears() {
        return IntervalUtils.yearsFromInterval(this.qualifier, this.negative, this.leading, this.remaining);
    }
    
    public long getMonths() {
        return IntervalUtils.monthsFromInterval(this.qualifier, this.negative, this.leading, this.remaining);
    }
    
    public long getDays() {
        return IntervalUtils.daysFromInterval(this.qualifier, this.negative, this.leading, this.remaining);
    }
    
    public long getHours() {
        return IntervalUtils.hoursFromInterval(this.qualifier, this.negative, this.leading, this.remaining);
    }
    
    public long getMinutes() {
        return IntervalUtils.minutesFromInterval(this.qualifier, this.negative, this.leading, this.remaining);
    }
    
    public long getSeconds() {
        if (this.qualifier == IntervalQualifier.SECOND) {
            return this.negative ? (-this.leading) : this.leading;
        }
        return this.getSecondsAndNanos() / 1000000000L;
    }
    
    public long getNanosOfSecond() {
        if (this.qualifier == IntervalQualifier.SECOND) {
            return this.negative ? (-this.remaining) : this.remaining;
        }
        return this.getSecondsAndNanos() % 1000000000L;
    }
    
    public long getSecondsAndNanos() {
        return IntervalUtils.nanosFromInterval(this.qualifier, this.negative, this.leading, this.remaining);
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 * (31 * (31 * 1 + this.qualifier.hashCode()) + (this.negative ? 1231 : 1237)) + (int)(this.leading ^ this.leading >>> 32)) + (int)(this.remaining ^ this.remaining >>> 32);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Interval)) {
            return false;
        }
        final Interval interval = (Interval)o;
        return this.qualifier == interval.qualifier && this.negative == interval.negative && this.leading == interval.leading && this.remaining == interval.remaining;
    }
    
    @Override
    public String toString() {
        return IntervalUtils.appendInterval(new StringBuilder(), this.getQualifier(), this.negative, this.leading, this.remaining).toString();
    }
}
