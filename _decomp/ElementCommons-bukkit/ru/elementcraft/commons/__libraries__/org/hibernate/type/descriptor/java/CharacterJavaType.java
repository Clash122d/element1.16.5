// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.PrimitiveJavaType;

public class CharacterJavaType extends AbstractClassJavaType<Character> implements PrimitiveJavaType<Character>
{
    public static final CharacterJavaType INSTANCE;
    
    public CharacterJavaType() {
        super(Character.class);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final Character value) {
        return value.toString();
    }
    
    @Override
    public Character fromString(final CharSequence string) {
        if (string.length() != 1) {
            throw new HibernateException("multiple or zero characters found parsing string");
        }
        return string.charAt(0);
    }
    
    @Override
    public <X> X unwrap(final Character value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Character.class.isAssignableFrom(type) || type == Object.class) {
            return (X)value;
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)value.toString();
        }
        if (Number.class.isAssignableFrom(type)) {
            return (X)Short.valueOf((short)(char)value);
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Character wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Character) {
            return (Character)value;
        }
        if (value instanceof String) {
            if (value.equals("")) {
                return ' ';
            }
            final String str = (String)value;
            return str.charAt(0);
        }
        else {
            if (value instanceof Number) {
                final Number nbr = (Number)value;
                return (char)nbr.shortValue();
            }
            throw this.unknownWrap(value.getClass());
        }
    }
    
    @Override
    public Class<?> getPrimitiveClass() {
        return Character.TYPE;
    }
    
    @Override
    public Class<Character[]> getArrayClass() {
        return Character[].class;
    }
    
    @Override
    public Class<?> getPrimitiveArrayClass() {
        return char[].class;
    }
    
    @Override
    public Character getDefaultValue() {
        return '\0';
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
    
    static {
        INSTANCE = new CharacterJavaType();
    }
}
