// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.math.BigDecimal;

public class BigDecimalJavaType extends AbstractClassJavaType<BigDecimal>
{
    public static final BigDecimalJavaType INSTANCE;
    
    public BigDecimalJavaType() {
        super(BigDecimal.class);
    }
    
    @Override
    public String toString(final BigDecimal value) {
        return value.toString();
    }
    
    @Override
    public BigDecimal fromString(final CharSequence string) {
        return new BigDecimal(string.toString());
    }
    
    @Override
    public boolean areEqual(final BigDecimal one, final BigDecimal another) {
        return one == another || (one != null && another != null && one.compareTo(another) == 0);
    }
    
    @Override
    public int extractHashCode(final BigDecimal value) {
        return value.intValue();
    }
    
    @Override
    public <X> X unwrap(final BigDecimal value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (BigDecimal.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (BigInteger.class.isAssignableFrom(type)) {
            return (X)value.toBigIntegerExact();
        }
        if (Byte.class.isAssignableFrom(type)) {
            return (X)Byte.valueOf(value.byteValue());
        }
        if (Short.class.isAssignableFrom(type)) {
            return (X)Short.valueOf(value.shortValue());
        }
        if (Integer.class.isAssignableFrom(type)) {
            return (X)Integer.valueOf(value.intValue());
        }
        if (Long.class.isAssignableFrom(type)) {
            return (X)Long.valueOf(value.longValue());
        }
        if (Double.class.isAssignableFrom(type)) {
            return (X)Double.valueOf(value.doubleValue());
        }
        if (Float.class.isAssignableFrom(type)) {
            return (X)Float.valueOf(value.floatValue());
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)value.toString();
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> BigDecimal wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof BigDecimal) {
            return (BigDecimal)value;
        }
        if (value instanceof BigInteger) {
            return new BigDecimal((BigInteger)value);
        }
        if (value instanceof Number) {
            return BigDecimal.valueOf(((Number)value).doubleValue());
        }
        if (value instanceof String) {
            return new BigDecimal((String)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public boolean isWider(final JavaType<?> javaType) {
        final String typeName = javaType.getTypeName();
        switch (typeName) {
            case "byte":
            case "java.lang.Byte":
            case "short":
            case "java.lang.Short":
            case "int":
            case "java.lang.Integer":
            case "long":
            case "java.lang.Long":
            case "java.math.BigInteger": {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return this.getDefaultSqlPrecision(dialect, jdbcType) + 2;
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return dialect.getDefaultDecimalPrecision();
    }
    
    @Override
    public <X> BigDecimal coerce(final X value, final JavaType.CoercionContext coercionContext) {
        if (value == null) {
            return null;
        }
        if (value instanceof BigDecimal) {
            return (BigDecimal)value;
        }
        if (value instanceof Number) {
            return BigDecimal.valueOf(((Number)value).doubleValue());
        }
        if (value instanceof String) {
            return CoercionHelper.coerceWrappingError(() -> BigDecimal.valueOf(Double.parseDouble((String)value)));
        }
        throw new CoercionException(String.format(Locale.ROOT, "Unable to coerce value [%s (%s)] to BigDecimal", value, value.getClass().getName()));
    }
    
    static {
        INSTANCE = new BigDecimalJavaType();
    }
}
