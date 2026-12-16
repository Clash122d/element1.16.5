// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Locale;
import java.math.BigDecimal;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.PrimitiveJavaType;

public class LongJavaType extends AbstractClassJavaType<Long> implements PrimitiveJavaType<Long>, VersionJavaType<Long>
{
    private static final Long ZERO;
    public static final LongJavaType INSTANCE;
    
    public LongJavaType() {
        super(Long.class);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final Long value) {
        return (value == null) ? null : value.toString();
    }
    
    @Override
    public Long fromString(final CharSequence string) {
        return Long.valueOf(string.toString());
    }
    
    @Override
    public <X> X unwrap(final Long value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Long.class.isAssignableFrom(type) || type == Object.class) {
            return (X)value;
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
        if (Double.class.isAssignableFrom(type)) {
            return (X)Double.valueOf(value);
        }
        if (Float.class.isAssignableFrom(type)) {
            return (X)Float.valueOf(value);
        }
        if (BigInteger.class.isAssignableFrom(type)) {
            return (X)BigInteger.valueOf(value);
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
    public <X> Long wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Long) {
            return (Long)value;
        }
        if (value instanceof Number) {
            return ((Number)value).longValue();
        }
        if (value instanceof String) {
            return Long.valueOf((String)value);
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
            case "java.lang.Integer": {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public <X> Long coerce(final X value, final JavaType.CoercionContext coercionContext) {
        if (value == null) {
            return null;
        }
        if (value instanceof Long) {
            return (Long)value;
        }
        if (value instanceof Byte) {
            return CoercionHelper.toLong((Byte)value);
        }
        if (value instanceof Short) {
            return CoercionHelper.toLong((Short)value);
        }
        if (value instanceof Integer) {
            return CoercionHelper.toLong((Integer)value);
        }
        if (value instanceof Double) {
            return CoercionHelper.toLong((Double)value);
        }
        if (value instanceof Float) {
            return CoercionHelper.toLong((Float)value);
        }
        if (value instanceof BigInteger) {
            return CoercionHelper.toLong((BigInteger)value);
        }
        if (value instanceof BigDecimal) {
            return CoercionHelper.toLong((BigDecimal)value);
        }
        if (value instanceof String) {
            return CoercionHelper.coerceWrappingError(() -> Long.parseLong((String)value));
        }
        throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce value '%s' [%s] to Long", value, value.getClass().getName()));
    }
    
    @Override
    public Class<?> getPrimitiveClass() {
        return Long.TYPE;
    }
    
    @Override
    public Class<Long[]> getArrayClass() {
        return Long[].class;
    }
    
    @Override
    public Class<?> getPrimitiveArrayClass() {
        return long[].class;
    }
    
    @Override
    public Long getDefaultValue() {
        return 0L;
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return this.getDefaultSqlPrecision(dialect, jdbcType) + 1;
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return 19;
    }
    
    @Override
    public int getDefaultSqlScale(final Dialect dialect, final JdbcType jdbcType) {
        return 0;
    }
    
    @Override
    public Long next(final Long current, final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return current + 1L;
    }
    
    @Override
    public Long seed(final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return LongJavaType.ZERO;
    }
    
    static {
        ZERO = 0L;
        INSTANCE = new LongJavaType();
    }
}
