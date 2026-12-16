// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;

public final class ValueTimestampTimeZone extends Value
{
    public static final int DEFAULT_PRECISION = 32;
    public static final int MAXIMUM_PRECISION = 35;
    private final long dateValue;
    private final long timeNanos;
    private final int timeZoneOffsetSeconds;
    
    private ValueTimestampTimeZone(final long n, final long n2, final int n3) {
        if (n < -511999999967L || n > 512000000415L) {
            throw new IllegalArgumentException("dateValue out of range " + n);
        }
        if (n2 < 0L || n2 >= 86400000000000L) {
            throw new IllegalArgumentException("timeNanos out of range " + n2);
        }
        if (n3 < -64800 || n3 > 64800) {
            throw new IllegalArgumentException("timeZoneOffsetSeconds out of range " + n3);
        }
        this.dateValue = n;
        this.timeNanos = n2;
        this.timeZoneOffsetSeconds = n3;
    }
    
    public static ValueTimestampTimeZone fromDateValueAndNanos(final long n, final long n2, final int n3) {
        return (ValueTimestampTimeZone)Value.cache(new ValueTimestampTimeZone(n, n2, n3));
    }
    
    public static ValueTimestampTimeZone parse(final String s, final CastDataProvider castDataProvider) {
        try {
            return (ValueTimestampTimeZone)DateTimeUtils.parseTimestamp(s, castDataProvider, true);
        }
        catch (final Exception ex) {
            throw DbException.get(22007, ex, "TIMESTAMP WITH TIME ZONE", s);
        }
    }
    
    public long getDateValue() {
        return this.dateValue;
    }
    
    public long getTimeNanos() {
        return this.timeNanos;
    }
    
    public int getTimeZoneOffsetSeconds() {
        return this.timeZoneOffsetSeconds;
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_TIMESTAMP_TZ;
    }
    
    @Override
    public int getValueType() {
        return 21;
    }
    
    @Override
    public int getMemory() {
        return 40;
    }
    
    @Override
    public String getString() {
        return this.toString(new StringBuilder(35), false).toString();
    }
    
    public String getISOString() {
        return this.toString(new StringBuilder(35), true).toString();
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return this.toString(sb.append("TIMESTAMP WITH TIME ZONE '"), false).append('\'');
    }
    
    private StringBuilder toString(final StringBuilder sb, final boolean b) {
        DateTimeUtils.appendDate(sb, this.dateValue).append(b ? 'T' : ' ');
        DateTimeUtils.appendTime(sb, this.timeNanos);
        return DateTimeUtils.appendTimeZone(sb, this.timeZoneOffsetSeconds);
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)value;
        long x = this.dateValue;
        long x2 = this.timeNanos - this.timeZoneOffsetSeconds * 1000000000L;
        if (x2 < 0L) {
            x2 += 86400000000000L;
            x = DateTimeUtils.decrementDateValue(x);
        }
        else if (x2 >= 86400000000000L) {
            x2 -= 86400000000000L;
            x = DateTimeUtils.incrementDateValue(x);
        }
        long y = valueTimestampTimeZone.dateValue;
        long y2 = valueTimestampTimeZone.timeNanos - valueTimestampTimeZone.timeZoneOffsetSeconds * 1000000000L;
        if (y2 < 0L) {
            y2 += 86400000000000L;
            y = DateTimeUtils.decrementDateValue(y);
        }
        else if (y2 >= 86400000000000L) {
            y2 -= 86400000000000L;
            y = DateTimeUtils.incrementDateValue(y);
        }
        final int compare = Long.compare(x, y);
        if (compare != 0) {
            return compare;
        }
        return Long.compare(x2, y2);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ValueTimestampTimeZone)) {
            return false;
        }
        final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)o;
        return this.dateValue == valueTimestampTimeZone.dateValue && this.timeNanos == valueTimestampTimeZone.timeNanos && this.timeZoneOffsetSeconds == valueTimestampTimeZone.timeZoneOffsetSeconds;
    }
    
    @Override
    public int hashCode() {
        return (int)(this.dateValue ^ this.dateValue >>> 32 ^ this.timeNanos ^ this.timeNanos >>> 32 ^ (long)this.timeZoneOffsetSeconds);
    }
}
