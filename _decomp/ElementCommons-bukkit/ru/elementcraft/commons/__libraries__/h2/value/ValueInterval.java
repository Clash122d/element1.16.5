// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.api.Interval;
import java.math.RoundingMode;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.IntervalUtils;
import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;

public final class ValueInterval extends Value
{
    public static final int DEFAULT_PRECISION = 2;
    public static final int MAXIMUM_PRECISION = 18;
    public static final int DEFAULT_SCALE = 6;
    public static final int MAXIMUM_SCALE = 9;
    private static final long[] MULTIPLIERS;
    private final int valueType;
    private final boolean negative;
    private final long leading;
    private final long remaining;
    
    public static ValueInterval from(final IntervalQualifier intervalQualifier, final boolean b, final long n, final long n2) {
        return (ValueInterval)Value.cache(new ValueInterval(intervalQualifier.ordinal() + 22, IntervalUtils.validateInterval(intervalQualifier, b, n, n2), n, n2));
    }
    
    public static int getDisplaySize(final int i, final int n, final int n2) {
        switch (i) {
            case 22:
            case 25: {
                return 17 + n;
            }
            case 23: {
                return 18 + n;
            }
            case 24: {
                return 16 + n;
            }
            case 26: {
                return 19 + n;
            }
            case 27: {
                return (n2 > 0) ? (20 + n + n2) : (19 + n);
            }
            case 28: {
                return 29 + n;
            }
            case 29: {
                return 27 + n;
            }
            case 30: {
                return 32 + n;
            }
            case 31: {
                return (n2 > 0) ? (36 + n + n2) : (35 + n);
            }
            case 32: {
                return 30 + n;
            }
            case 33: {
                return (n2 > 0) ? (34 + n + n2) : (33 + n);
            }
            case 34: {
                return (n2 > 0) ? (33 + n + n2) : (32 + n);
            }
            default: {
                throw DbException.getUnsupportedException(Integer.toString(i));
            }
        }
    }
    
    private ValueInterval(final int valueType, final boolean negative, final long leading, final long remaining) {
        this.valueType = valueType;
        this.negative = negative;
        this.leading = leading;
        this.remaining = remaining;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return IntervalUtils.appendInterval(sb, this.getQualifier(), this.negative, this.leading, this.remaining);
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.getTypeInfo(this.valueType);
    }
    
    @Override
    public int getValueType() {
        return this.valueType;
    }
    
    @Override
    public int getMemory() {
        return 48;
    }
    
    boolean checkPrecision(final long n) {
        if (n < 18L) {
            final long leading = this.leading;
            long n2 = 1L;
            long n3 = 0L;
            while (leading >= n2) {
                if (++n3 > n) {
                    return false;
                }
                n2 *= 10L;
            }
        }
        return true;
    }
    
    ValueInterval setPrecisionAndScale(final TypeInfo typeInfo, final Object o) {
        final int scale = typeInfo.getScale();
        ValueInterval from = this;
        Label_0182: {
            if (scale < 9) {
                long n = 0L;
                switch (this.valueType) {
                    case 27: {
                        n = 1000000000L;
                        break;
                    }
                    case 31: {
                        n = 86400000000000L;
                        break;
                    }
                    case 33: {
                        n = 3600000000000L;
                        break;
                    }
                    case 34: {
                        n = 60000000000L;
                        break;
                    }
                    default: {
                        break Label_0182;
                    }
                }
                long leading = this.leading;
                long convertScale = DateTimeUtils.convertScale(this.remaining, scale, (leading == 999999999999999999L) ? n : Long.MAX_VALUE);
                if (convertScale != this.remaining) {
                    if (convertScale >= n) {
                        ++leading;
                        convertScale -= n;
                    }
                    from = from(from.getQualifier(), from.isNegative(), leading, convertScale);
                }
            }
        }
        if (!from.checkPrecision(typeInfo.getPrecision())) {
            throw from.getValueTooLongException(typeInfo, o);
        }
        return from;
    }
    
    @Override
    public String getString() {
        return IntervalUtils.appendInterval(new StringBuilder(), this.getQualifier(), this.negative, this.leading, this.remaining).toString();
    }
    
    @Override
    public long getLong() {
        long leading = this.leading;
        if (this.valueType >= 27 && this.remaining != 0L && this.remaining >= ValueInterval.MULTIPLIERS[this.valueType - 27] >> 1) {
            ++leading;
        }
        return this.negative ? (-leading) : leading;
    }
    
    @Override
    public BigDecimal getBigDecimal() {
        if (this.valueType < 27 || this.remaining == 0L) {
            return BigDecimal.valueOf(this.negative ? (-this.leading) : this.leading);
        }
        final BigDecimal value = BigDecimal.valueOf(ValueInterval.MULTIPLIERS[this.valueType - 27]);
        final BigDecimal stripTrailingZeros = BigDecimal.valueOf(this.leading).add(BigDecimal.valueOf(this.remaining).divide(value, value.precision(), RoundingMode.HALF_DOWN)).stripTrailingZeros();
        return this.negative ? stripTrailingZeros.negate() : stripTrailingZeros;
    }
    
    @Override
    public float getFloat() {
        if (this.valueType < 27 || this.remaining == 0L) {
            return this.negative ? ((float)(-this.leading)) : ((float)this.leading);
        }
        return this.getBigDecimal().floatValue();
    }
    
    @Override
    public double getDouble() {
        if (this.valueType < 27 || this.remaining == 0L) {
            return this.negative ? ((double)(-this.leading)) : ((double)this.leading);
        }
        return this.getBigDecimal().doubleValue();
    }
    
    public Interval getInterval() {
        return new Interval(this.getQualifier(), this.negative, this.leading, this.remaining);
    }
    
    public IntervalQualifier getQualifier() {
        return IntervalQualifier.valueOf(this.valueType - 22);
    }
    
    public boolean isNegative() {
        return this.negative;
    }
    
    public long getLeading() {
        return this.leading;
    }
    
    public long getRemaining() {
        return this.remaining;
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 * (31 * (31 * 1 + this.valueType) + (this.negative ? 1231 : 1237)) + (int)(this.leading ^ this.leading >>> 32)) + (int)(this.remaining ^ this.remaining >>> 32);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ValueInterval)) {
            return false;
        }
        final ValueInterval valueInterval = (ValueInterval)o;
        return this.valueType == valueInterval.valueType && this.negative == valueInterval.negative && this.leading == valueInterval.leading && this.remaining == valueInterval.remaining;
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        final ValueInterval valueInterval = (ValueInterval)value;
        if (this.negative != valueInterval.negative) {
            return this.negative ? -1 : 1;
        }
        int n = Long.compare(this.leading, valueInterval.leading);
        if (n == 0) {
            n = Long.compare(this.remaining, valueInterval.remaining);
        }
        return this.negative ? (-n) : n;
    }
    
    @Override
    public int getSignum() {
        return this.negative ? -1 : ((this.leading == 0L && this.remaining == 0L) ? 0 : 1);
    }
    
    @Override
    public Value add(final Value value) {
        return IntervalUtils.intervalFromAbsolute(this.getQualifier(), IntervalUtils.intervalToAbsolute(this).add(IntervalUtils.intervalToAbsolute((ValueInterval)value)));
    }
    
    @Override
    public Value subtract(final Value value) {
        return IntervalUtils.intervalFromAbsolute(this.getQualifier(), IntervalUtils.intervalToAbsolute(this).subtract(IntervalUtils.intervalToAbsolute((ValueInterval)value)));
    }
    
    @Override
    public Value negate() {
        if (this.leading == 0L && this.remaining == 0L) {
            return this;
        }
        return Value.cache(new ValueInterval(this.valueType, !this.negative, this.leading, this.remaining));
    }
    
    static {
        MULTIPLIERS = new long[] { 1000000000L, 12L, 24L, 1440L, 86400000000000L, 60L, 3600000000000L, 60000000000L };
    }
}
