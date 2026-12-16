// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public final class ValueInteger extends Value
{
    public static final int PRECISION = 32;
    public static final int DECIMAL_PRECISION = 10;
    public static final int DISPLAY_SIZE = 11;
    private static final int STATIC_SIZE = 128;
    private static final int DYNAMIC_SIZE = 256;
    private static final ValueInteger[] STATIC_CACHE;
    private static final ValueInteger[] DYNAMIC_CACHE;
    private final int value;
    
    private ValueInteger(final int value) {
        this.value = value;
    }
    
    public static ValueInteger get(final int n) {
        if (n >= 0 && n < 128) {
            return ValueInteger.STATIC_CACHE[n];
        }
        ValueInteger valueInteger = ValueInteger.DYNAMIC_CACHE[n & 0xFF];
        if (valueInteger == null || valueInteger.value != n) {
            valueInteger = new ValueInteger(n);
            ValueInteger.DYNAMIC_CACHE[n & 0xFF] = valueInteger;
        }
        return valueInteger;
    }
    
    @Override
    public Value add(final Value value) {
        return checkRange(this.value + (long)((ValueInteger)value).value);
    }
    
    private static ValueInteger checkRange(final long i) {
        if ((int)i != i) {
            throw DbException.get(22003, Long.toString(i));
        }
        return get((int)i);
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
        return checkRange(this.value - (long)((ValueInteger)value).value);
    }
    
    @Override
    public Value multiply(final Value value) {
        return checkRange(this.value * (long)((ValueInteger)value).value);
    }
    
    @Override
    public Value divide(final Value value, final TypeInfo typeInfo) {
        final int value2 = ((ValueInteger)value).value;
        if (value2 == 0) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        final int value3 = this.value;
        if (value3 == Integer.MIN_VALUE && value2 == -1) {
            throw DbException.get(22003, "2147483648");
        }
        return get(value3 / value2);
    }
    
    @Override
    public Value modulus(final Value value) {
        final ValueInteger valueInteger = (ValueInteger)value;
        if (valueInteger.value == 0) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        return get(this.value % valueInteger.value);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return sb.append(this.value);
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_INTEGER;
    }
    
    @Override
    public int getValueType() {
        return 11;
    }
    
    @Override
    public byte[] getBytes() {
        final byte[] array = new byte[4];
        Bits.writeInt(array, 0, this.getInt());
        return array;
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
        return (float)this.value;
    }
    
    @Override
    public double getDouble() {
        return this.value;
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        return Integer.compare(this.value, ((ValueInteger)value).value);
    }
    
    @Override
    public String getString() {
        return Integer.toString(this.value);
    }
    
    @Override
    public int hashCode() {
        return this.value;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ValueInteger && this.value == ((ValueInteger)o).value;
    }
    
    static {
        STATIC_CACHE = new ValueInteger[128];
        DYNAMIC_CACHE = new ValueInteger[256];
        for (int i = 0; i < 128; ++i) {
            ValueInteger.STATIC_CACHE[i] = new ValueInteger(i);
        }
    }
}
