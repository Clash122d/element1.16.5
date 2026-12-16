// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.math.BigDecimal;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.DoubleJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.PrimitiveJavaType;

public class DoubleJavaType extends AbstractClassJavaType<Double> implements PrimitiveJavaType<Double>
{
    public static final DoubleJavaType INSTANCE;
    
    public DoubleJavaType() {
        super(Double.class);
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators indicators) {
        return DoubleJdbcType.INSTANCE;
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final Double value) {
        return (value == null) ? null : value.toString();
    }
    
    @Override
    public Double fromString(final CharSequence string) {
        return Double.valueOf(string.toString());
    }
    
    @Override
    public <X> X unwrap(final Double value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Double.class.isAssignableFrom(type) || type == Object.class) {
            return (X)value;
        }
        if (Float.class.isAssignableFrom(type)) {
            return (X)Float.valueOf(value.floatValue());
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
        if (BigInteger.class.isAssignableFrom(type)) {
            return (X)BigInteger.valueOf(value.longValue());
        }
        if (BigDecimal.class.isAssignableFrom(type)) {
            return (X)BigDecimal.valueOf(value);
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)value.toString();
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Double wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Double) {
            return (Double)value;
        }
        if (value instanceof Number) {
            return ((Number)value).doubleValue();
        }
        if (value instanceof String) {
            return Double.valueOf((String)value);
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
            case "float":
            case "java.lang.Float":
            case "java.math.BigInteger":
            case "java.math.BigDecimal": {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public Class<?> getPrimitiveClass() {
        return Double.TYPE;
    }
    
    @Override
    public Class<Double[]> getArrayClass() {
        return Double[].class;
    }
    
    @Override
    public Class<?> getPrimitiveArrayClass() {
        return double[].class;
    }
    
    @Override
    public Double getDefaultValue() {
        return 0.0;
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return 24L;
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return dialect.getDoublePrecision();
    }
    
    @Override
    public <X> Double coerce(final X value, final JavaType.CoercionContext coercionContext) {
        if (value == null) {
            return null;
        }
        if (value instanceof Double) {
            return (Double)value;
        }
        if (value instanceof Byte) {
            return (double)value;
        }
        if (value instanceof Short) {
            return (double)value;
        }
        if (value instanceof Integer) {
            return (double)value;
        }
        if (value instanceof Long) {
            return (double)value;
        }
        if (value instanceof Float) {
            return CoercionHelper.toDouble((Float)value);
        }
        if (value instanceof BigInteger) {
            return CoercionHelper.toDouble((BigInteger)value);
        }
        if (value instanceof BigDecimal) {
            return CoercionHelper.toDouble((BigDecimal)value);
        }
        if (value instanceof String) {
            return CoercionHelper.coerceWrappingError(() -> Double.parseDouble((String)value));
        }
        throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce value '%s' [%s] to Double", value, value.getClass().getName()));
    }
    
    static {
        INSTANCE = new DoubleJavaType();
    }
}
