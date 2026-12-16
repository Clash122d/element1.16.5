// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;

public final class ValueTimestamp extends Value
{
    public static final int DEFAULT_PRECISION = 26;
    public static final int MAXIMUM_PRECISION = 29;
    public static final int DEFAULT_SCALE = 6;
    public static final int MAXIMUM_SCALE = 9;
    private final long dateValue;
    private final long timeNanos;
    
    private ValueTimestamp(final long n, final long n2) {
        if (n < -511999999967L || n > 512000000415L) {
            throw new IllegalArgumentException("dateValue out of range " + n);
        }
        if (n2 < 0L || n2 >= 86400000000000L) {
            throw new IllegalArgumentException("timeNanos out of range " + n2);
        }
        this.dateValue = n;
        this.timeNanos = n2;
    }
    
    public static ValueTimestamp fromDateValueAndNanos(final long n, final long n2) {
        return (ValueTimestamp)Value.cache(new ValueTimestamp(n, n2));
    }
    
    public static ValueTimestamp parse(final String s, final CastDataProvider castDataProvider) {
        try {
            return (ValueTimestamp)DateTimeUtils.parseTimestamp(s, castDataProvider, false);
        }
        catch (final Exception ex) {
            throw DbException.get(22007, ex, "TIMESTAMP", s);
        }
    }
    
    public long getDateValue() {
        return this.dateValue;
    }
    
    public long getTimeNanos() {
        return this.timeNanos;
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_TIMESTAMP;
    }
    
    @Override
    public int getValueType() {
        return 20;
    }
    
    @Override
    public int getMemory() {
        return 32;
    }
    
    @Override
    public String getString() {
        return this.toString(new StringBuilder(29), false).toString();
    }
    
    public String getISOString() {
        return this.toString(new StringBuilder(29), true).toString();
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return this.toString(sb.append("TIMESTAMP '"), false).append('\'');
    }
    
    private StringBuilder toString(final StringBuilder sb, final boolean b) {
        DateTimeUtils.appendDate(sb, this.dateValue).append(b ? 'T' : ' ');
        return DateTimeUtils.appendTime(sb, this.timeNanos);
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        final ValueTimestamp valueTimestamp = (ValueTimestamp)value;
        final int compare = Long.compare(this.dateValue, valueTimestamp.dateValue);
        if (compare != 0) {
            return compare;
        }
        return Long.compare(this.timeNanos, valueTimestamp.timeNanos);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ValueTimestamp)) {
            return false;
        }
        final ValueTimestamp valueTimestamp = (ValueTimestamp)o;
        return this.dateValue == valueTimestamp.dateValue && this.timeNanos == valueTimestamp.timeNanos;
    }
    
    @Override
    public int hashCode() {
        return (int)(this.dateValue ^ this.dateValue >>> 32 ^ this.timeNanos ^ this.timeNanos >>> 32);
    }
    
    @Override
    public Value add(final Value value) {
        final ValueTimestamp valueTimestamp = (ValueTimestamp)value;
        long n = DateTimeUtils.absoluteDayFromDateValue(this.dateValue) + DateTimeUtils.absoluteDayFromDateValue(valueTimestamp.dateValue);
        long n2 = this.timeNanos + valueTimestamp.timeNanos;
        if (n2 >= 86400000000000L) {
            n2 -= 86400000000000L;
            ++n;
        }
        return fromDateValueAndNanos(DateTimeUtils.dateValueFromAbsoluteDay(n), n2);
    }
    
    @Override
    public Value subtract(final Value value) {
        final ValueTimestamp valueTimestamp = (ValueTimestamp)value;
        long n = DateTimeUtils.absoluteDayFromDateValue(this.dateValue) - DateTimeUtils.absoluteDayFromDateValue(valueTimestamp.dateValue);
        long n2 = this.timeNanos - valueTimestamp.timeNanos;
        if (n2 < 0L) {
            n2 += 86400000000000L;
            --n;
        }
        return fromDateValueAndNanos(DateTimeUtils.dateValueFromAbsoluteDay(n), n2);
    }
}
