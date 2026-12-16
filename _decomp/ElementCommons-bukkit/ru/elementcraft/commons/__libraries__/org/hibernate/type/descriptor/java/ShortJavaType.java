// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Locale;
import java.math.BigDecimal;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.PrimitiveJavaType;

public class ShortJavaType extends AbstractClassJavaType<Short> implements PrimitiveJavaType<Short>, VersionJavaType<Short>
{
    private static final Short ZERO;
    public static final ShortJavaType INSTANCE;
    
    public ShortJavaType() {
        super(Short.class);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final Short value) {
        return (value == null) ? null : value.toString();
    }
    
    @Override
    public Short fromString(final CharSequence string) {
        return Short.valueOf(string.toString());
    }
    
    @Override
    public boolean isWider(final JavaType<?> javaType) {
        final String typeName = javaType.getTypeName();
        switch (typeName) {
            case "byte":
            case "java.lang.Byte": {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public <X> X unwrap(final Short value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Short.class.isAssignableFrom(type) || type == Object.class) {
            return (X)value;
        }
        if (Byte.class.isAssignableFrom(type)) {
            return (X)Byte.valueOf(value.byteValue());
        }
        if (Integer.class.isAssignableFrom(type)) {
            return (X)Integer.valueOf(value);
        }
        if (Long.class.isAssignableFrom(type)) {
            return (X)Long.valueOf(value);
        }
        if (Double.class.isAssignableFrom(type)) {
            return (X)Double.valueOf(value);
        }
        if (Float.class.isAssignableFrom(type)) {
            return (X)Float.valueOf(value);
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)value.toString();
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Short wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Short) {
            return (Short)value;
        }
        if (value instanceof Number) {
            return ((Number)value).shortValue();
        }
        if (value instanceof String) {
            return Short.valueOf((String)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public Class<Short> getPrimitiveClass() {
        return Short.TYPE;
    }
    
    @Override
    public Class<Short[]> getArrayClass() {
        return Short[].class;
    }
    
    @Override
    public Class<?> getPrimitiveArrayClass() {
        return short[].class;
    }
    
    @Override
    public Short getDefaultValue() {
        return 0;
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return this.getDefaultSqlPrecision(dialect, jdbcType) + 1;
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return 5;
    }
    
    @Override
    public int getDefaultSqlScale(final Dialect dialect, final JdbcType jdbcType) {
        return 0;
    }
    
    @Override
    public Short coerce(final Object value, final JavaType.CoercionContext coercionContext) {
        if (value == null) {
            return null;
        }
        if (value instanceof Short) {
            return (short)value;
        }
        if (value instanceof Byte) {
            return CoercionHelper.toShort((Byte)value);
        }
        if (value instanceof Integer) {
            return CoercionHelper.toShort((Integer)value);
        }
        if (value instanceof Long) {
            return CoercionHelper.toShort((Long)value);
        }
        if (value instanceof Double) {
            return CoercionHelper.toShort((Double)value);
        }
        if (value instanceof Float) {
            return CoercionHelper.toShort((Float)value);
        }
        if (value instanceof BigInteger) {
            return CoercionHelper.toShort((BigInteger)value);
        }
        if (value instanceof BigDecimal) {
            return CoercionHelper.toShort((BigDecimal)value);
        }
        if (value instanceof String) {
            return CoercionHelper.coerceWrappingError(() -> Short.parseShort((String)value));
        }
        throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce value '%s' [%s] to Short", value, value.getClass().getName()));
    }
    
    @Override
    public Short seed(final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return ShortJavaType.ZERO;
    }
    
    @Override
    public Short next(final Short current, final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return (short)(current + 1);
    }
    
    static {
        ZERO = 0;
        INSTANCE = new ShortJavaType();
    }
}
