// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;

public final class ValueTimeTimeZone extends Value
{
    public static final int DEFAULT_PRECISION = 14;
    public static final int MAXIMUM_PRECISION = 24;
    private final long nanos;
    private final int timeZoneOffsetSeconds;
    
    private ValueTimeTimeZone(final long nanos, final int timeZoneOffsetSeconds) {
        this.nanos = nanos;
        this.timeZoneOffsetSeconds = timeZoneOffsetSeconds;
    }
    
    public static ValueTimeTimeZone fromNanos(final long n, final int i) {
        if (n < 0L || n >= 86400000000000L) {
            throw DbException.get(22007, "TIME WITH TIME ZONE", DateTimeUtils.appendTime(new StringBuilder(), n).toString());
        }
        if (i < -64800 || i > 64800) {
            throw new IllegalArgumentException("timeZoneOffsetSeconds " + i);
        }
        return (ValueTimeTimeZone)Value.cache(new ValueTimeTimeZone(n, i));
    }
    
    public static ValueTimeTimeZone parse(final String s) {
        try {
            return DateTimeUtils.parseTimeWithTimeZone(s, null);
        }
        catch (final Exception ex) {
            throw DbException.get(22007, ex, "TIME WITH TIME ZONE", s);
        }
    }
    
    public long getNanos() {
        return this.nanos;
    }
    
    public int getTimeZoneOffsetSeconds() {
        return this.timeZoneOffsetSeconds;
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_TIME_TZ;
    }
    
    @Override
    public int getValueType() {
        return 19;
    }
    
    @Override
    public int getMemory() {
        return 32;
    }
    
    @Override
    public String getString() {
        return this.toString(new StringBuilder(24)).toString();
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return this.toString(sb.append("TIME WITH TIME ZONE '")).append('\'');
    }
    
    private StringBuilder toString(final StringBuilder sb) {
        return DateTimeUtils.appendTimeZone(DateTimeUtils.appendTime(sb, this.nanos), this.timeZoneOffsetSeconds);
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        final ValueTimeTimeZone valueTimeTimeZone = (ValueTimeTimeZone)value;
        return Long.compare(this.nanos - this.timeZoneOffsetSeconds * 1000000000L, valueTimeTimeZone.nanos - valueTimeTimeZone.timeZoneOffsetSeconds * 1000000000L);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ValueTimeTimeZone)) {
            return false;
        }
        final ValueTimeTimeZone valueTimeTimeZone = (ValueTimeTimeZone)o;
        return this.nanos == valueTimeTimeZone.nanos && this.timeZoneOffsetSeconds == valueTimeTimeZone.timeZoneOffsetSeconds;
    }
    
    @Override
    public int hashCode() {
        return (int)(this.nanos ^ this.nanos >>> 32 ^ (long)this.timeZoneOffsetSeconds);
    }
}
