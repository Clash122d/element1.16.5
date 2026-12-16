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

public class ByteJavaType extends AbstractClassJavaType<Byte> implements PrimitiveJavaType<Byte>, VersionJavaType<Byte>
{
    private static final Byte ZERO;
    public static final ByteJavaType INSTANCE;
    
    public ByteJavaType() {
        super(Byte.class);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final Byte value) {
        return (value == null) ? null : value.toString();
    }
    
    @Override
    public Byte fromString(final CharSequence string) {
        return Byte.valueOf(string.toString());
    }
    
    @Override
    public <X> X unwrap(final Byte value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Byte.class.isAssignableFrom(type) || type == Object.class) {
            return (X)value;
        }
        if (Short.class.isAssignableFrom(type)) {
            return (X)Short.valueOf(value);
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
    public <X> Byte wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Byte) {
            return (Byte)value;
        }
        if (value instanceof Number) {
            return ((Number)value).byteValue();
        }
        if (value instanceof String) {
            return Byte.valueOf((String)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public Class<Byte> getPrimitiveClass() {
        return Byte.TYPE;
    }
    
    @Override
    public Class<Byte[]> getArrayClass() {
        return Byte[].class;
    }
    
    @Override
    public Class<?> getPrimitiveArrayClass() {
        return byte[].class;
    }
    
    @Override
    public Byte getDefaultValue() {
        return 0;
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return 1L;
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return 3;
    }
    
    @Override
    public int getDefaultSqlScale(final Dialect dialect, final JdbcType jdbcType) {
        return 0;
    }
    
    @Override
    public <X> Byte coerce(final X value, final JavaType.CoercionContext coercionContext) {
        if (value == null) {
            return null;
        }
        if (value instanceof Byte) {
            return (Byte)value;
        }
        if (value instanceof Short) {
            return CoercionHelper.toByte((Short)value);
        }
        if (value instanceof Integer) {
            return CoercionHelper.toByte((Integer)value);
        }
        if (value instanceof Long) {
            return CoercionHelper.toByte((Long)value);
        }
        if (value instanceof Double) {
            return CoercionHelper.toByte((Double)value);
        }
        if (value instanceof Float) {
            return CoercionHelper.toByte((Float)value);
        }
        if (value instanceof BigInteger) {
            return CoercionHelper.toByte((BigInteger)value);
        }
        if (value instanceof BigDecimal) {
            return CoercionHelper.toByte((BigDecimal)value);
        }
        if (value instanceof String) {
            return CoercionHelper.coerceWrappingError(() -> Byte.parseByte((String)value));
        }
        throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce value '%s' [%s] to Byte", value, value.getClass().getName()));
    }
    
    @Override
    public Byte next(final Byte current, final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return (byte)(current + 1);
    }
    
    @Override
    public Byte seed(final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return ByteJavaType.ZERO;
    }
    
    static {
        ZERO = 0;
        INSTANCE = new ByteJavaType();
    }
}
