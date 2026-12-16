// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.math.BigInteger;

public final class ValueBigint extends Value
{
    public static final ValueBigint MIN;
    public static final ValueBigint MAX;
    public static final BigInteger MAX_BI;
    static final int PRECISION = 64;
    public static final int DECIMAL_PRECISION = 19;
    public static final int DISPLAY_SIZE = 20;
    private static final int STATIC_SIZE = 100;
    private static final ValueBigint[] STATIC_CACHE;
    private final long value;
    
    private ValueBigint(final long value) {
        this.value = value;
    }
    
    @Override
    public Value add(final Value value) {
        final long value2 = this.value;
        final long value3 = ((ValueBigint)value).value;
        final long n = value2 + value3;
        if (((value2 ^ n) & (value3 ^ n)) < 0L) {
            throw this.getOverflow();
        }
        return get(n);
    }
    
    @Override
    public int getSignum() {
        return Long.signum(this.value);
    }
    
    @Override
    public Value negate() {
        if (this.value == Long.MIN_VALUE) {
            throw this.getOverflow();
        }
        return get(-this.value);
    }
    
    private DbException getOverflow() {
        return DbException.get(22003, Long.toString(this.value));
    }
    
    @Override
    public Value subtract(final Value value) {
        final long value2 = this.value;
        final long value3 = ((ValueBigint)value).value;
        final long n = value2 - value3;
        if (((value2 ^ value3) & (value2 ^ n)) < 0L) {
            throw this.getOverflow();
        }
        return get(n);
    }
    
    @Override
    public Value multiply(final Value value) {
        final long value2 = this.value;
        final long value3 = ((ValueBigint)value).value;
        final long n = value2 * value3;
        if ((Math.abs(value2) | Math.abs(value3)) >>> 31 != 0L && value3 != 0L && (n / value3 != value2 || (value2 == Long.MIN_VALUE && value3 == -1L))) {
            throw this.getOverflow();
        }
        return get(n);
    }
    
    @Override
    public Value divide(final Value value, final TypeInfo typeInfo) {
        final long value2 = ((ValueBigint)value).value;
        if (value2 == 0L) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        final long value3 = this.value;
        if (value3 == Long.MIN_VALUE && value2 == -1L) {
            throw this.getOverflow();
        }
        return get(value3 / value2);
    }
    
    @Override
    public Value modulus(final Value value) {
        final ValueBigint valueBigint = (ValueBigint)value;
        if (valueBigint.value == 0L) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        return get(this.value % valueBigint.value);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if ((n & 0x4) == 0x0 && this.value == (int)this.value) {
            return sb.append("CAST(").append(this.value).append(" AS BIGINT)");
        }
        return sb.append(this.value);
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_BIGINT;
    }
    
    @Override
    public int getValueType() {
        return 12;
    }
    
    @Override
    public byte[] getBytes() {
        final byte[] array = new byte[8];
        Bits.writeLong(array, 0, this.getLong());
        return array;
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
        return (double)this.value;
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        return Long.compare(this.value, ((ValueBigint)value).value);
    }
    
    @Override
    public String getString() {
        return Long.toString(this.value);
    }
    
    @Override
    public int hashCode() {
        return (int)(this.value ^ this.value >> 32);
    }
    
    public static ValueBigint get(final long n) {
        if (n >= 0L && n < 100L) {
            return ValueBigint.STATIC_CACHE[(int)n];
        }
        return (ValueBigint)Value.cache(new ValueBigint(n));
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ValueBigint && this.value == ((ValueBigint)o).value;
    }
    
    static {
        MIN = get(Long.MIN_VALUE);
        MAX = get(Long.MAX_VALUE);
        MAX_BI = BigInteger.valueOf(Long.MAX_VALUE);
        STATIC_CACHE = new ValueBigint[100];
        for (int i = 0; i < 100; ++i) {
            ValueBigint.STATIC_CACHE[i] = new ValueBigint(i);
        }
    }
}
