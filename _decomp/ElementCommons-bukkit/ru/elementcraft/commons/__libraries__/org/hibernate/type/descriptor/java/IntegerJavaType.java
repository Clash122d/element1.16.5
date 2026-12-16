// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.math.BigDecimal;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.PrimitiveJavaType;

public class IntegerJavaType extends AbstractClassJavaType<Integer> implements PrimitiveJavaType<Integer>, VersionJavaType<Integer>
{
    public static final Integer ZERO;
    public static final IntegerJavaType INSTANCE;
    
    public IntegerJavaType() {
        super(Integer.class);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final Integer value) {
        return (value == null) ? null : value.toString();
    }
    
    @Override
    public Integer fromString(final CharSequence string) {
        return (string == null) ? null : Integer.valueOf(string.toString());
    }
    
    @Override
    public <X> X unwrap(final Integer value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Integer.class.isAssignableFrom(type) || type == Object.class) {
            return (X)value;
        }
        if (Byte.class.isAssignableFrom(type)) {
            return (X)Byte.valueOf(value.byteValue());
        }
        if (Short.class.isAssignableFrom(type)) {
            return (X)Short.valueOf(value.shortValue());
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
    public <X> Integer wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Integer) {
            return (Integer)value;
        }
        if (value instanceof Number) {
            return ((Number)value).intValue();
        }
        if (value instanceof String) {
            return Integer.valueOf((String)value);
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
            case "java.lang.Short": {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public Class<?> getPrimitiveClass() {
        return Integer.TYPE;
    }
    
    @Override
    public Class<Integer[]> getArrayClass() {
        return Integer[].class;
    }
    
    @Override
    public Class<?> getPrimitiveArrayClass() {
        return int[].class;
    }
    
    @Override
    public Integer getDefaultValue() {
        return 0;
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return this.getDefaultSqlPrecision(dialect, jdbcType) + 1;
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return 10;
    }
    
    @Override
    public int getDefaultSqlScale(final Dialect dialect, final JdbcType jdbcType) {
        return 0;
    }
    
    @Override
    public Integer coerce(final Object value, final JavaType.CoercionContext coercionContext) {
        if (value == null) {
            return null;
        }
        if (value instanceof Integer) {
            return (int)value;
        }
        if (value instanceof Short) {
            return CoercionHelper.toInteger((short)value);
        }
        if (value instanceof Byte) {
            return CoercionHelper.toInteger((byte)value);
        }
        if (value instanceof Long) {
            return CoercionHelper.toInteger((long)value);
        }
        if (value instanceof Double) {
            return CoercionHelper.toInteger((double)value);
        }
        if (value instanceof Float) {
            return CoercionHelper.toInteger((float)value);
        }
        if (value instanceof BigInteger) {
            return CoercionHelper.toInteger((BigInteger)value);
        }
        if (value instanceof BigDecimal) {
            return CoercionHelper.toInteger((BigDecimal)value);
        }
        if (value instanceof String) {
            return CoercionHelper.coerceWrappingError(() -> Integer.parseInt((String)value));
        }
        throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce value '%s' [%s] to Integer", value, value.getClass().getName()));
    }
    
    @Override
    public Integer seed(final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return IntegerJavaType.ZERO;
    }
    
    @Override
    public Integer next(final Integer current, final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return current + 1;
    }
    
    static {
        ZERO = 0;
        INSTANCE = new IntegerJavaType();
    }
}
