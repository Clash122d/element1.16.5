// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public final class ValueSmallint extends Value
{
    static final int PRECISION = 16;
    public static final int DECIMAL_PRECISION = 5;
    static final int DISPLAY_SIZE = 6;
    private final short value;
    
    private ValueSmallint(final short value) {
        this.value = value;
    }
    
    @Override
    public Value add(final Value value) {
        return checkRange(this.value + ((ValueSmallint)value).value);
    }
    
    private static ValueSmallint checkRange(final int i) {
        if ((short)i != i) {
            throw DbException.get(22003, Integer.toString(i));
        }
        return get((short)i);
    }
    
    @Override
    public int getSignum() {
        return Integer.signum(this.value);
    }
    
    @Override
    public Value negate() {
        return checkRange(-this.value);
    }
    
    @Override
    public Value subtract(final Value value) {
        return checkRange(this.value - ((ValueSmallint)value).value);
    }
    
    @Override
    public Value multiply(final Value value) {
        return checkRange(this.value * ((ValueSmallint)value).value);
    }
    
    @Override
    public Value divide(final Value value, final TypeInfo typeInfo) {
        final ValueSmallint valueSmallint = (ValueSmallint)value;
        if (valueSmallint.value == 0) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        return checkRange(this.value / valueSmallint.value);
    }
    
    @Override
    public Value modulus(final Value value) {
        final ValueSmallint valueSmallint = (ValueSmallint)value;
        if (valueSmallint.value == 0) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        return get((short)(this.value % valueSmallint.value));
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if ((n & 0x4) == 0x0) {
            return sb.append("CAST(").append(this.value).append(" AS SMALLINT)");
        }
        return sb.append(this.value);
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_SMALLINT;
    }
    
    @Override
    public int getValueType() {
        return 10;
    }
    
    @Override
    public byte[] getBytes() {
        final short value = this.value;
        return new byte[] { (byte)(value >> 8), (byte)value };
    }
    
    @Override
    public short getShort() {
        return this.value;
    }
    
    @Override
    public int getInt() {
        return this.value;
    }
    
    @Override
    public long getLong() {
        return this.value;
    }
    
    @Override
    public BigDecimal getBigDecimal() {
        return BigDecimal.valueOf(this.value);
    }
    
    @Override
    public float getFloat() {
        return this.value;
    }
    
    @Override
    public double getDouble() {
        return this.value;
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        return Integer.compare(this.value, ((ValueSmallint)value).value);
    }
    
    @Override
    public String getString() {
        return Integer.toString(this.value);
    }
    
    @Override
    public int hashCode() {
        return this.value;
    }
    
    public static ValueSmallint get(final short n) {
        return (ValueSmallint)Value.cache(new ValueSmallint(n));
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ValueSmallint && this.value == ((ValueSmallint)o).value;
    }
}
