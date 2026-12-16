// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;

public final class ValueDate extends Value
{
    public static final int PRECISION = 10;
    private final long dateValue;
    
    private ValueDate(final long n) {
        if (n < -511999999967L || n > 512000000415L) {
            throw new IllegalArgumentException("dateValue out of range " + n);
        }
        this.dateValue = n;
    }
    
    public static ValueDate fromDateValue(final long n) {
        return (ValueDate)Value.cache(new ValueDate(n));
    }
    
    public static ValueDate parse(final String s) {
        try {
            return fromDateValue(DateTimeUtils.parseDateValue(s, 0, s.length()));
        }
        catch (final Exception ex) {
            throw DbException.get(22007, ex, "DATE", s);
        }
    }
    
    public long getDateValue() {
        return this.dateValue;
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_DATE;
    }
    
    @Override
    public int getValueType() {
        return 17;
    }
    
    @Override
    public String getString() {
        return DateTimeUtils.appendDate(new StringBuilder(10), this.dateValue).toString();
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return DateTimeUtils.appendDate(sb.append("DATE '"), this.dateValue).append('\'');
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        return Long.compare(this.dateValue, ((ValueDate)value).dateValue);
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o instanceof ValueDate && this.dateValue == ((ValueDate)o).dateValue);
    }
    
    @Override
    public int hashCode() {
        return (int)(this.dateValue ^ this.dateValue >>> 32);
    }
}
