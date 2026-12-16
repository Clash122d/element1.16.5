// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.math.BigDecimal;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.PrimitiveJavaType;

public class FloatJavaType extends AbstractClassJavaType<Float> implements PrimitiveJavaType<Float>
{
    public static final FloatJavaType INSTANCE;
    
    public FloatJavaType() {
        super(Float.class);
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators indicators) {
        return indicators.getJdbcType(6);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final Float value) {
        return (value == null) ? null : value.toString();
    }
    
    @Override
    public Float fromString(final CharSequence string) {
        return Float.valueOf(string.toString());
    }
    
    @Override
    public <X> X unwrap(final Float value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Float.class.isAssignableFrom(type) || type == Object.class) {
            return (X)value;
        }
        if (Double.class.isAssignableFrom(type)) {
            return (X)Double.valueOf(value);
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
    public <X> Float wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Float) {
            return (Float)value;
        }
        if (value instanceof Number) {
            return ((Number)value).floatValue();
        }
        if (value instanceof String) {
            return Float.valueOf((String)value);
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
        return Float.TYPE;
    }
    
    @Override
    public Class<Float[]> getArrayClass() {
        return Float[].class;
    }
    
    @Override
    public Class<?> getPrimitiveArrayClass() {
        return float[].class;
    }
    
    @Override
    public Float getDefaultValue() {
        return 0.0f;
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return 14L;
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return dialect.getFloatPrecision();
    }
    
    @Override
    public <X> Float coerce(final X value, final JavaType.CoercionContext coercionContext) {
        if (value == null) {
            return null;
        }
        if (value instanceof Float) {
            return (Float)value;
        }
        if (value instanceof Double) {
            return ((Double)value).floatValue();
        }
        if (value instanceof Byte) {
            return (float)value;
        }
        if (value instanceof Short) {
            return (float)value;
        }
        if (value instanceof Integer) {
            return (float)value;
        }
        if (value instanceof Long) {
            return (float)value;
        }
        if (value instanceof BigInteger) {
            return ((BigInteger)value).floatValue();
        }
        if (value instanceof BigDecimal) {
            return ((BigDecimal)value).floatValue();
        }
        if (value instanceof String) {
            return CoercionHelper.coerceWrappingError(() -> Float.parseFloat((String)value));
        }
        throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce value '%s' [%s] to Float", value, value.getClass().getName()));
    }
    
    static {
        INSTANCE = new FloatJavaType();
    }
}
