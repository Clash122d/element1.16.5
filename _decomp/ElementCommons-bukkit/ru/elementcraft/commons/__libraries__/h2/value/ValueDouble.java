// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public final class ValueDouble extends Value
{
    static final int PRECISION = 53;
    public static final int DECIMAL_PRECISION = 17;
    public static final int DISPLAY_SIZE = 24;
    public static final long ZERO_BITS = 0L;
    public static final ValueDouble ZERO;
    public static final ValueDouble ONE;
    private static final ValueDouble NAN;
    private final double value;
    
    private ValueDouble(final double value) {
        this.value = value;
    }
    
    @Override
    public Value add(final Value value) {
        return get(this.value + ((ValueDouble)value).value);
    }
    
    @Override
    public Value subtract(final Value value) {
        return get(this.value - ((ValueDouble)value).value);
    }
    
    @Override
    public Value negate() {
        return get(-this.value);
    }
    
    @Override
    public Value multiply(final Value value) {
        return get(this.value * ((ValueDouble)value).value);
    }
    
    @Override
    public Value divide(final Value value, final TypeInfo typeInfo) {
        final ValueDouble valueDouble = (ValueDouble)value;
        if (valueDouble.value == 0.0) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        return get(this.value / valueDouble.value);
    }
    
    @Override
    public ValueDouble modulus(final Value value) {
        final ValueDouble valueDouble = (ValueDouble)value;
        if (valueDouble.value == 0.0) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        return get(this.value % valueDouble.value);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if ((n & 0x4) == 0x0) {
            return this.getSQL(sb.append("CAST(")).append(" AS DOUBLE PRECISION)");
        }
        return this.getSQL(sb);
    }
    
    private StringBuilder getSQL(final StringBuilder sb) {
        if (this.value == Double.POSITIVE_INFINITY) {
            return sb.append("'Infinity'");
        }
        if (this.value == Double.NEGATIVE_INFINITY) {
            return sb.append("'-Infinity'");
        }
        if (Double.isNaN(this.value)) {
            return sb.append("'NaN'");
        }
        return sb.append(this.value);
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_DOUBLE;
    }
    
    @Override
    public int getValueType() {
        return 15;
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        return Double.compare(this.value, ((ValueDouble)value).value);
    }
    
    @Override
    public int getSignum() {
        return (this.value == 0.0 || Double.isNaN(this.value)) ? 0 : ((this.value < 0.0) ? -1 : 1);
    }
    
    @Override
    public BigDecimal getBigDecimal() {
        if (Double.isFinite(this.value)) {
            return BigDecimal.valueOf(this.value);
        }
        throw DbException.get(22018, Double.toString(this.value));
    }
    
    @Override
    public float getFloat() {
        return (float)this.value;
    }
    
    @Override
    public double getDouble() {
        return this.value;
    }
    
    @Override
    public String getString() {
        return Double.toString(this.value);
    }
    
    @Override
    public int hashCode() {
        final long doubleToRawLongBits = Double.doubleToRawLongBits(this.value);
        return (int)(doubleToRawLongBits ^ doubleToRawLongBits >>> 32);
    }
    
    public static ValueDouble get(final double v) {
        if (v == 1.0) {
            return ValueDouble.ONE;
        }
        if (v == 0.0) {
            return ValueDouble.ZERO;
        }
        if (Double.isNaN(v)) {
            return ValueDouble.NAN;
        }
        return (ValueDouble)Value.cache(new ValueDouble(v));
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ValueDouble && this.compareTypeSafe((Value)o, null, null) == 0;
    }
    
    static {
        ZERO = new ValueDouble(0.0);
        ONE = new ValueDouble(1.0);
        NAN = new ValueDouble(Double.NaN);
    }
}
