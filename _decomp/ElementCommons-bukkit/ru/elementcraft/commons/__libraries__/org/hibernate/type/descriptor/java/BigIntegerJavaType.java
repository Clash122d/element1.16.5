// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.math.BigInteger;

public class BigIntegerJavaType extends AbstractClassJavaType<BigInteger>
{
    public static final BigIntegerJavaType INSTANCE;
    
    public BigIntegerJavaType() {
        super(BigInteger.class);
    }
    
    @Override
    public String toString(final BigInteger value) {
        return value.toString();
    }
    
    @Override
    public BigInteger fromString(final CharSequence string) {
        return new BigInteger(string.toString());
    }
    
    @Override
    public int extractHashCode(final BigInteger value) {
        return value.intValue();
    }
    
    @Override
    public <X> X unwrap(final BigInteger value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (BigInteger.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (BigDecimal.class.isAssignableFrom(type)) {
            return (X)new BigDecimal(value);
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
    public <X> BigInteger wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof BigInteger) {
            return (BigInteger)value;
        }
        if (value instanceof BigDecimal) {
            return ((BigDecimal)value).toBigIntegerExact();
        }
        if (value instanceof Number) {
            return BigInteger.valueOf(((Number)value).longValue());
        }
        if (value instanceof String) {
            return new BigInteger((String)value);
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
            case "java.lang.Long": {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return this.getDefaultSqlPrecision(dialect, jdbcType) + 1;
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return dialect.getDefaultDecimalPrecision();
    }
    
    @Override
    public int getDefaultSqlScale(final Dialect dialect, final JdbcType jdbcType) {
        return 0;
    }
    
    @Override
    public <X> BigInteger coerce(final X value, final JavaType.CoercionContext coercionContext) {
        if (value == null) {
            return null;
        }
        if (value instanceof BigInteger) {
            return (BigInteger)value;
        }
        if (value instanceof Byte) {
            return BigInteger.valueOf((byte)value);
        }
        if (value instanceof Short) {
            return BigInteger.valueOf((short)value);
        }
        if (value instanceof Integer) {
            return BigInteger.valueOf((int)value);
        }
        if (value instanceof Long) {
            return BigInteger.valueOf((long)value);
        }
        if (value instanceof Double) {
            return CoercionHelper.toBigInteger((Double)value);
        }
        if (value instanceof Float) {
            return CoercionHelper.toBigInteger((Float)value);
        }
        if (value instanceof BigDecimal) {
            return CoercionHelper.toBigInteger((BigDecimal)value);
        }
        if (value instanceof String) {
            return CoercionHelper.coerceWrappingError(() -> BigInteger.valueOf(Long.parseLong((String)value)));
        }
        throw new CoercionException(String.format(Locale.ROOT, "Unable to coerce value [%s (%s)] to BigInteger", value, value.getClass().getName()));
    }
    
    static {
        INSTANCE = new BigIntegerJavaType();
    }
}
