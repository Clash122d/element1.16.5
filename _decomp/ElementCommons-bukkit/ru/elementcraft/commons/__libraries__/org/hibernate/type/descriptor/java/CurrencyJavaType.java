// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.Currency;

public class CurrencyJavaType extends AbstractClassJavaType<Currency>
{
    public static final CurrencyJavaType INSTANCE;
    
    public CurrencyJavaType() {
        super(Currency.class);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final Currency value) {
        return value.getCurrencyCode();
    }
    
    @Override
    public Currency fromString(final CharSequence string) {
        return Currency.getInstance(string.toString());
    }
    
    @Override
    public <X> X unwrap(final Currency value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Currency.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)value.getCurrencyCode();
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Currency wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Currency) {
            return (Currency)value;
        }
        if (value instanceof String) {
            return Currency.getInstance((String)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return 3L;
    }
    
    static {
        INSTANCE = new CurrencyJavaType();
    }
}
