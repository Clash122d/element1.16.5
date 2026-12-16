// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.math.RoundingMode;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.math.BigDecimal;

public final class ValueNumeric extends ValueBigDecimalBase
{
    public static final ValueNumeric ZERO;
    public static final ValueNumeric ONE;
    public static final int DEFAULT_SCALE = 0;
    public static final int MAXIMUM_SCALE = 100000;
    
    private ValueNumeric(final BigDecimal bigDecimal) {
        super(bigDecimal);
        if (bigDecimal == null) {
            throw new IllegalArgumentException("null");
        }
        final int scale = bigDecimal.scale();
        if (scale < 0 || scale > 100000) {
            throw DbException.get(90151, Integer.toString(scale), "0", "100000");
        }
    }
    
    @Override
    public String getString() {
        return this.value.toPlainString();
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        final String string = this.getString();
        if ((n & 0x4) == 0x0 && string.indexOf(46) < 0 && this.value.compareTo(ValueNumeric.MAX_LONG_DECIMAL) <= 0 && this.value.compareTo(ValueNumeric.MIN_LONG_DECIMAL) >= 0) {
            return sb.append("CAST(").append(this.value).append(" AS NUMERIC(").append(this.value.precision()).append("))");
        }
        return sb.append(string);
    }
    
    @Override
    public TypeInfo getType() {
        TypeInfo type = this.type;
        if (type == null) {
            type = (this.type = new TypeInfo(13, this.value.precision(), this.value.scale(), null));
        }
        return type;
    }
    
    @Override
    public int getValueType() {
        return 13;
    }
    
    @Override
    public Value add(final Value value) {
        return get(this.value.add(((ValueNumeric)value).value));
    }
    
    @Override
    public Value subtract(final Value value) {
        return get(this.value.subtract(((ValueNumeric)value).value));
    }
    
    @Override
    public Value negate() {
        return get(this.value.negate());
    }
    
    @Override
    public Value multiply(final Value value) {
        return get(this.value.multiply(((ValueNumeric)value).value));
    }
    
    @Override
    public Value divide(final Value value, final TypeInfo typeInfo) {
        final BigDecimal value2 = ((ValueNumeric)value).value;
        if (value2.signum() == 0) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        return get(this.value.divide(value2, typeInfo.getScale(), RoundingMode.HALF_DOWN));
    }
    
    @Override
    public Value modulus(final Value value) {
        final ValueNumeric valueNumeric = (ValueNumeric)value;
        if (valueNumeric.value.signum() == 0) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        return get(this.value.remainder(valueNumeric.value));
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        return this.value.compareTo(((ValueNumeric)value).value);
    }
    
    @Override
    public int getSignum() {
        return this.value.signum();
    }
    
    @Override
    public BigDecimal getBigDecimal() {
        return this.value;
    }
    
    @Override
    public float getFloat() {
        return this.value.floatValue();
    }
    
    @Override
    public double getDouble() {
        return this.value.doubleValue();
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + this.value.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ValueNumeric && this.value.equals(((ValueNumeric)o).value);
    }
    
    @Override
    public int getMemory() {
        return this.value.precision() + 120;
    }
    
    public static ValueNumeric get(final BigDecimal bigDecimal) {
        if (BigDecimal.ZERO.equals(bigDecimal)) {
            return ValueNumeric.ZERO;
        }
        if (BigDecimal.ONE.equals(bigDecimal)) {
            return ValueNumeric.ONE;
        }
        return (ValueNumeric)Value.cache(new ValueNumeric(bigDecimal));
    }
    
    public static ValueNumeric getAnyScale(BigDecimal setScale) {
        if (setScale.scale() < 0) {
            setScale = setScale.setScale(0, RoundingMode.UNNECESSARY);
        }
        return get(setScale);
    }
    
    public static ValueNumeric get(final BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return ValueNumeric.ZERO;
        }
        if (BigInteger.ONE.equals(bigInteger)) {
            return ValueNumeric.ONE;
        }
        return (ValueNumeric)Value.cache(new ValueNumeric(new BigDecimal(bigInteger)));
    }
    
    public static BigDecimal setScale(final BigDecimal bigDecimal, final int n) {
        if (n < 0 || n > 100000) {
            throw DbException.getInvalidValueException("scale", n);
        }
        return bigDecimal.setScale(n, RoundingMode.HALF_UP);
    }
    
    static {
        ZERO = new ValueNumeric(BigDecimal.ZERO);
        ONE = new ValueNumeric(BigDecimal.ONE);
    }
}
