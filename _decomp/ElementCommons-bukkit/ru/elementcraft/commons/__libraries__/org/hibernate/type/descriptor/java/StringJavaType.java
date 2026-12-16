// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.sql.Clob;
import java.sql.NClob;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.CharacterStreamImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.CharacterStream;
import java.io.StringReader;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;

public class StringJavaType extends AbstractClassJavaType<String>
{
    public static final StringJavaType INSTANCE;
    
    public StringJavaType() {
        super(String.class);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final String value) {
        return value;
    }
    
    @Override
    public String fromString(final CharSequence string) {
        return string.toString();
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators stdIndicators) {
        final TypeConfiguration typeConfiguration = stdIndicators.getTypeConfiguration();
        final JdbcTypeRegistry stdRegistry = typeConfiguration.getJdbcTypeRegistry();
        if (stdIndicators.isLob()) {
            return stdIndicators.isNationalized() ? stdRegistry.getDescriptor(2011) : stdRegistry.getDescriptor(2005);
        }
        if (stdIndicators.isNationalized()) {
            return stdRegistry.getDescriptor(-9);
        }
        return super.getRecommendedJdbcType(stdIndicators);
    }
    
    @Override
    public <X> X unwrap(final String value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (Reader.class.isAssignableFrom(type)) {
            return (X)new StringReader(value);
        }
        if (CharacterStream.class.isAssignableFrom(type)) {
            return (X)new CharacterStreamImpl(value);
        }
        if (DataHelper.isNClob(type)) {
            return (X)options.getLobCreator().createNClob(value);
        }
        if (NClob.class.isAssignableFrom(type)) {
            return (X)options.getLobCreator().createNClob(value);
        }
        if (Clob.class.isAssignableFrom(type)) {
            return (X)options.getLobCreator().createClob(value);
        }
        if (Integer.class.isAssignableFrom(type)) {
            final Integer parsed = Integer.parseInt(value);
            return (X)parsed;
        }
        if (Long.class.isAssignableFrom(type)) {
            final Long parsed2 = Long.parseLong(value);
            return (X)parsed2;
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> String wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof String) {
            return (String)value;
        }
        if (value instanceof char[]) {
            return new String((char[])(Object)value);
        }
        if (value instanceof Reader) {
            return DataHelper.extractString((Reader)value);
        }
        if (value instanceof Clob) {
            return DataHelper.extractString((Clob)value);
        }
        if (value instanceof Integer) {
            return value.toString();
        }
        if (value instanceof Long) {
            return value.toString();
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public boolean isWider(final JavaType<?> javaType) {
        final String typeName = javaType.getTypeName();
        switch (typeName) {
            case "char":
            case "char[]":
            case "java.lang.Character":
            case "java.lang.Character[]": {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public <X> String coerce(final X value, final JavaType.CoercionContext coercionContext) {
        return this.wrap(value, null);
    }
    
    static {
        INSTANCE = new StringJavaType();
    }
}
