// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public final class ValueTinyint extends Value
{
    static final int PRECISION = 8;
    public static final int DECIMAL_PRECISION = 3;
    static final int DISPLAY_SIZE = 4;
    private final byte value;
    
    private ValueTinyint(final byte value) {
        this.value = value;
    }
    
    @Override
    public Value add(final Value value) {
        return checkRange(this.value + ((ValueTinyint)value).value);
    }
    
    private static ValueTinyint checkRange(final int i) {
        if ((byte)i != i) {
            throw DbException.get(22003, Integer.toString(i));
        }
        return get((byte)i);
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
        return checkRange(this.value - ((ValueTinyint)value).value);
    }
    
    @Override
    public Value multiply(final Value value) {
        return checkRange(this.value * ((ValueTinyint)value).value);
    }
    
    @Override
    public Value divide(final Value value, final TypeInfo typeInfo) {
        final ValueTinyint valueTinyint = (ValueTinyint)value;
        if (valueTinyint.value == 0) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        return checkRange(this.value / valueTinyint.value);
    }
    
    @Override
    public Value modulus(final Value value) {
        final ValueTinyint valueTinyint = (ValueTinyint)value;
        if (valueTinyint.value == 0) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        return get((byte)(this.value % valueTinyint.value));
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if ((n & 0x4) == 0x0) {
            return sb.append("CAST(").append(this.value).append(" AS TINYINT)");
        }
        return sb.append(this.value);
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_TINYINT;
    }
    
    @Override
    public int getValueType() {
        return 9;
    }
    
    @Override
    public byte[] getBytes() {
        return new byte[] { this.value };
    }
    
    @Override
    public byte getByte() {
        return this.value;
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
        return Integer.compare(this.value, ((ValueTinyint)value).value);
    }
    
    @Override
    public String getString() {
        return Integer.toString(this.value);
    }
    
    @Override
    public int hashCode() {
        return this.value;
    }
    
    public static ValueTinyint get(final byte b) {
        return (ValueTinyint)Value.cache(new ValueTinyint(b));
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ValueTinyint && this.value == ((ValueTinyint)o).value;
    }
}
