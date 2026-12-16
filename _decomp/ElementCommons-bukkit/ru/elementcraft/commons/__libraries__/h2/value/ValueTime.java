// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;

public final class ValueTime extends Value
{
    public static final int DEFAULT_PRECISION = 8;
    public static final int MAXIMUM_PRECISION = 18;
    public static final int DEFAULT_SCALE = 0;
    public static final int MAXIMUM_SCALE = 9;
    private final long nanos;
    
    private ValueTime(final long nanos) {
        this.nanos = nanos;
    }
    
    public static ValueTime fromNanos(final long n) {
        if (n < 0L || n >= 86400000000000L) {
            throw DbException.get(22007, "TIME", DateTimeUtils.appendTime(new StringBuilder(), n).toString());
        }
        return (ValueTime)Value.cache(new ValueTime(n));
    }
    
    public static ValueTime parse(final String s) {
        try {
            return fromNanos(DateTimeUtils.parseTimeNanos(s, 0, s.length()));
        }
        catch (final Exception ex) {
            throw DbException.get(22007, ex, "TIME", s);
        }
    }
    
    public long getNanos() {
        return this.nanos;
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_TIME;
    }
    
    @Override
    public int getValueType() {
        return 18;
    }
    
    @Override
    public String getString() {
        return DateTimeUtils.appendTime(new StringBuilder(18), this.nanos).toString();
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return DateTimeUtils.appendTime(sb.append("TIME '"), this.nanos).append('\'');
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        return Long.compare(this.nanos, ((ValueTime)value).nanos);
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o instanceof ValueTime && this.nanos == ((ValueTime)o).nanos);
    }
    
    @Override
    public int hashCode() {
        return (int)(this.nanos ^ this.nanos >>> 32);
    }
    
    @Override
    public Value add(final Value value) {
        return fromNanos(this.nanos + ((ValueTime)value).getNanos());
    }
    
    @Override
    public Value subtract(final Value value) {
        return fromNanos(this.nanos - ((ValueTime)value).getNanos());
    }
    
    @Override
    public Value multiply(final Value value) {
        return fromNanos((long)(this.nanos * value.getDouble()));
    }
    
    @Override
    public Value divide(final Value value, final TypeInfo typeInfo) {
        return fromNanos((long)(this.nanos / value.getDouble()));
    }
}
