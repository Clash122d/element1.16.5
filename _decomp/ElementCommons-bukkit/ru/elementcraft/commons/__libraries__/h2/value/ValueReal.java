// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public final class ValueReal extends Value
{
    static final int PRECISION = 24;
    static final int DECIMAL_PRECISION = 7;
    static final int DISPLAY_SIZE = 15;
    public static final int ZERO_BITS = 0;
    public static final ValueReal ZERO;
    public static final ValueReal ONE;
    private static final ValueReal NAN;
    private final float value;
    
    private ValueReal(final float value) {
        this.value = value;
    }
    
    @Override
    public Value add(final Value value) {
        return get(this.value + ((ValueReal)value).value);
    }
    
    @Override
    public Value subtract(final Value value) {
        return get(this.value - ((ValueReal)value).value);
    }
    
    @Override
    public Value negate() {
        return get(-this.value);
    }
    
    @Override
    public Value multiply(final Value value) {
        return get(this.value * ((ValueReal)value).value);
    }
    
    @Override
    public Value divide(final Value value, final TypeInfo typeInfo) {
        final ValueReal valueReal = (ValueReal)value;
        if (valueReal.value == 0.0) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        return get(this.value / valueReal.value);
    }
    
    @Override
    public Value modulus(final Value value) {
        final ValueReal valueReal = (ValueReal)value;
        if (valueReal.value == 0.0f) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        return get(this.value % valueReal.value);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if ((n & 0x4) == 0x0) {
            return this.getSQL(sb.append("CAST(")).append(" AS REAL)");
        }
        return this.getSQL(sb);
    }
    
    private StringBuilder getSQL(final StringBuilder sb) {
        if (this.value == Float.POSITIVE_INFINITY) {
            return sb.append("'Infinity'");
        }
        if (this.value == Float.NEGATIVE_INFINITY) {
            return sb.append("'-Infinity'");
        }
        if (Float.isNaN(this.value)) {
            return sb.append("'NaN'");
        }
        return sb.append(this.value);
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_REAL;
    }
    
    @Override
    public int getValueType() {
        return 14;
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        return Float.compare(this.value, ((ValueReal)value).value);
    }
    
    @Override
    public int getSignum() {
        return (this.value == 0.0f || Float.isNaN(this.value)) ? 0 : ((this.value < 0.0f) ? -1 : 1);
    }
    
    @Override
    public BigDecimal getBigDecimal() {
        if (Float.isFinite(this.value)) {
            return new BigDecimal(Float.toString(this.value));
        }
        throw DbException.get(22018, Float.toString(this.value));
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
    public String getString() {
        return Float.toString(this.value);
    }
    
    @Override
    public int hashCode() {
        return Float.floatToRawIntBits(this.value);
    }
    
    public static ValueReal get(final float v) {
        if (v == 1.0f) {
            return ValueReal.ONE;
        }
        if (v == 0.0f) {
            return ValueReal.ZERO;
        }
        if (Float.isNaN(v)) {
            return ValueReal.NAN;
        }
        return (ValueReal)Value.cache(new ValueReal(v));
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ValueReal && this.compareTypeSafe((Value)o, null, null) == 0;
    }
    
    static {
        ZERO = new ValueReal(0.0f);
        ONE = new ValueReal(1.0f);
        NAN = new ValueReal(Float.NaN);
    }
}
