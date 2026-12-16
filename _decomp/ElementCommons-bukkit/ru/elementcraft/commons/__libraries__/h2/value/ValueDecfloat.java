// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.math.RoundingMode;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.math.BigDecimal;

public final class ValueDecfloat extends ValueBigDecimalBase
{
    public static final ValueDecfloat ZERO;
    public static final ValueDecfloat ONE;
    public static final ValueDecfloat POSITIVE_INFINITY;
    public static final ValueDecfloat NEGATIVE_INFINITY;
    public static final ValueDecfloat NAN;
    
    private ValueDecfloat(final BigDecimal bigDecimal) {
        super(bigDecimal);
    }
    
    @Override
    public String getString() {
        if (this.value != null) {
            return this.value.toString();
        }
        if (this == ValueDecfloat.POSITIVE_INFINITY) {
            return "Infinity";
        }
        if (this == ValueDecfloat.NEGATIVE_INFINITY) {
            return "-Infinity";
        }
        return "NaN";
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if ((n & 0x4) == 0x0) {
            return this.getSQL(sb.append("CAST(")).append(" AS DECFLOAT)");
        }
        return this.getSQL(sb);
    }
    
    private StringBuilder getSQL(final StringBuilder sb) {
        if (this.value != null) {
            return sb.append(this.value);
        }
        if (this == ValueDecfloat.POSITIVE_INFINITY) {
            return sb.append("'Infinity'");
        }
        if (this == ValueDecfloat.NEGATIVE_INFINITY) {
            return sb.append("'-Infinity'");
        }
        return sb.append("'NaN'");
    }
    
    @Override
    public TypeInfo getType() {
        TypeInfo type = this.type;
        if (type == null) {
            type = (this.type = new TypeInfo(16, (this.value != null) ? this.value.precision() : 1L, 0, null));
        }
        return type;
    }
    
    @Override
    public int getValueType() {
        return 16;
    }
    
    @Override
    public Value add(final Value value) {
        final BigDecimal value2 = ((ValueDecfloat)value).value;
        if (this.value != null) {
            if (value2 != null) {
                return get(this.value.add(value2));
            }
            return value;
        }
        else {
            if (value2 != null || this == value) {
                return this;
            }
            return ValueDecfloat.NAN;
        }
    }
    
    @Override
    public Value subtract(final Value value) {
        final BigDecimal value2 = ((ValueDecfloat)value).value;
        if (this.value != null) {
            if (value2 != null) {
                return get(this.value.subtract(value2));
            }
            return (value == ValueDecfloat.POSITIVE_INFINITY) ? ValueDecfloat.NEGATIVE_INFINITY : ((value == ValueDecfloat.NEGATIVE_INFINITY) ? ValueDecfloat.POSITIVE_INFINITY : ValueDecfloat.NAN);
        }
        else {
            if (value2 != null) {
                return this;
            }
            if (this == ValueDecfloat.POSITIVE_INFINITY) {
                if (value == ValueDecfloat.NEGATIVE_INFINITY) {
                    return ValueDecfloat.POSITIVE_INFINITY;
                }
            }
            else if (this == ValueDecfloat.NEGATIVE_INFINITY && value == ValueDecfloat.POSITIVE_INFINITY) {
                return ValueDecfloat.NEGATIVE_INFINITY;
            }
            return ValueDecfloat.NAN;
        }
    }
    
    @Override
    public Value negate() {
        if (this.value != null) {
            return get(this.value.negate());
        }
        return (this == ValueDecfloat.POSITIVE_INFINITY) ? ValueDecfloat.NEGATIVE_INFINITY : ((this == ValueDecfloat.NEGATIVE_INFINITY) ? ValueDecfloat.POSITIVE_INFINITY : ValueDecfloat.NAN);
    }
    
    @Override
    public Value multiply(final Value value) {
        final BigDecimal value2 = ((ValueDecfloat)value).value;
        if (this.value != null) {
            if (value2 != null) {
                return get(this.value.multiply(value2));
            }
            if (value == ValueDecfloat.POSITIVE_INFINITY) {
                final int signum = this.value.signum();
                if (signum > 0) {
                    return ValueDecfloat.POSITIVE_INFINITY;
                }
                if (signum < 0) {
                    return ValueDecfloat.NEGATIVE_INFINITY;
                }
            }
            else if (value == ValueDecfloat.NEGATIVE_INFINITY) {
                final int signum2 = this.value.signum();
                if (signum2 > 0) {
                    return ValueDecfloat.NEGATIVE_INFINITY;
                }
                if (signum2 < 0) {
                    return ValueDecfloat.POSITIVE_INFINITY;
                }
            }
        }
        else if (value2 != null) {
            if (this == ValueDecfloat.POSITIVE_INFINITY) {
                final int signum3 = value2.signum();
                if (signum3 > 0) {
                    return ValueDecfloat.POSITIVE_INFINITY;
                }
                if (signum3 < 0) {
                    return ValueDecfloat.NEGATIVE_INFINITY;
                }
            }
            else if (this == ValueDecfloat.NEGATIVE_INFINITY) {
                final int signum4 = value2.signum();
                if (signum4 > 0) {
                    return ValueDecfloat.NEGATIVE_INFINITY;
                }
                if (signum4 < 0) {
                    return ValueDecfloat.POSITIVE_INFINITY;
                }
            }
        }
        else if (this == ValueDecfloat.POSITIVE_INFINITY) {
            if (value == ValueDecfloat.POSITIVE_INFINITY) {
                return ValueDecfloat.POSITIVE_INFINITY;
            }
            if (value == ValueDecfloat.NEGATIVE_INFINITY) {
                return ValueDecfloat.NEGATIVE_INFINITY;
            }
        }
        else if (this == ValueDecfloat.NEGATIVE_INFINITY) {
            if (value == ValueDecfloat.POSITIVE_INFINITY) {
                return ValueDecfloat.NEGATIVE_INFINITY;
            }
            if (value == ValueDecfloat.NEGATIVE_INFINITY) {
                return ValueDecfloat.POSITIVE_INFINITY;
            }
        }
        return ValueDecfloat.NAN;
    }
    
    @Override
    public Value divide(final Value value, final TypeInfo typeInfo) {
        final BigDecimal value2 = ((ValueDecfloat)value).value;
        if (value2 != null && value2.signum() == 0) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        if (this.value != null) {
            if (value2 != null) {
                return divide(this.value, value2, typeInfo);
            }
            if (value != ValueDecfloat.NAN) {
                return ValueDecfloat.ZERO;
            }
        }
        else if (value2 != null && this != ValueDecfloat.NAN) {
            return (this == ValueDecfloat.POSITIVE_INFINITY == value2.signum() > 0) ? ValueDecfloat.POSITIVE_INFINITY : ValueDecfloat.NEGATIVE_INFINITY;
        }
        return ValueDecfloat.NAN;
    }
    
    public static ValueDecfloat divide(final BigDecimal bigDecimal, final BigDecimal divisor, final TypeInfo typeInfo) {
        final int n = (int)typeInfo.getPrecision();
        BigDecimal bigDecimal2 = bigDecimal.divide(divisor, bigDecimal.scale() - bigDecimal.precision() + divisor.precision() - divisor.scale() + n, RoundingMode.HALF_DOWN);
        final int precision = bigDecimal2.precision();
        if (precision > n) {
            bigDecimal2 = bigDecimal2.setScale(bigDecimal2.scale() - precision + n, RoundingMode.HALF_UP);
        }
        return get(bigDecimal2);
    }
    
    @Override
    public Value modulus(final Value value) {
        final BigDecimal value2 = ((ValueDecfloat)value).value;
        if (value2 != null && value2.signum() == 0) {
            throw DbException.get(22012, this.getTraceSQL());
        }
        if (this.value != null) {
            if (value2 != null) {
                return get(this.value.remainder(value2));
            }
            if (value != ValueDecfloat.NAN) {
                return this;
            }
        }
        return ValueDecfloat.NAN;
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        final BigDecimal value2 = ((ValueDecfloat)value).value;
        if (this.value != null) {
            if (value2 != null) {
                return this.value.compareTo(value2);
            }
            return (value == ValueDecfloat.NEGATIVE_INFINITY) ? 1 : -1;
        }
        else {
            if (value2 != null) {
                return (this == ValueDecfloat.NEGATIVE_INFINITY) ? -1 : 1;
            }
            if (this == value) {
                return 0;
            }
            if (this == ValueDecfloat.NEGATIVE_INFINITY) {
                return -1;
            }
            if (value == ValueDecfloat.NEGATIVE_INFINITY) {
                return 1;
            }
            return (this == ValueDecfloat.POSITIVE_INFINITY) ? -1 : 1;
        }
    }
    
    @Override
    public int getSignum() {
        if (this.value != null) {
            return this.value.signum();
        }
        return (this == ValueDecfloat.POSITIVE_INFINITY) ? 1 : ((this == ValueDecfloat.NEGATIVE_INFINITY) ? -1 : 0);
    }
    
    @Override
    public BigDecimal getBigDecimal() {
        if (this.value != null) {
            return this.value;
        }
        throw this.getDataConversionError(13);
    }
    
    @Override
    public float getFloat() {
        if (this.value != null) {
            return this.value.floatValue();
        }
        if (this == ValueDecfloat.POSITIVE_INFINITY) {
            return Float.POSITIVE_INFINITY;
        }
        if (this == ValueDecfloat.NEGATIVE_INFINITY) {
            return Float.NEGATIVE_INFINITY;
        }
        return Float.NaN;
    }
    
    @Override
    public double getDouble() {
        if (this.value != null) {
            return this.value.doubleValue();
        }
        if (this == ValueDecfloat.POSITIVE_INFINITY) {
            return Double.POSITIVE_INFINITY;
        }
        if (this == ValueDecfloat.NEGATIVE_INFINITY) {
            return Double.NEGATIVE_INFINITY;
        }
        return Double.NaN;
    }
    
    @Override
    public int hashCode() {
        return (this.value != null) ? (this.getClass().hashCode() * 31 + this.value.hashCode()) : System.identityHashCode(this);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o instanceof ValueDecfloat) {
            final BigDecimal value = ((ValueDecfloat)o).value;
            if (this.value != null) {
                return this.value.equals(value);
            }
            if (value == null && this == o) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int getMemory() {
        return (this.value != null) ? (this.value.precision() + 120) : 32;
    }
    
    public boolean isFinite() {
        return this.value != null;
    }
    
    public static ValueDecfloat get(BigDecimal stripTrailingZeros) {
        stripTrailingZeros = stripTrailingZeros.stripTrailingZeros();
        if (BigDecimal.ZERO.equals(stripTrailingZeros)) {
            return ValueDecfloat.ZERO;
        }
        if (BigDecimal.ONE.equals(stripTrailingZeros)) {
            return ValueDecfloat.ONE;
        }
        return (ValueDecfloat)Value.cache(new ValueDecfloat(stripTrailingZeros));
    }
    
    static {
        ZERO = new ValueDecfloat(BigDecimal.ZERO);
        ONE = new ValueDecfloat(BigDecimal.ONE);
        POSITIVE_INFINITY = new ValueDecfloat(null);
        NEGATIVE_INFINITY = new ValueDecfloat(null);
        NAN = new ValueDecfloat(null);
    }
}
