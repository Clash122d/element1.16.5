// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.net.MalformedURLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.net.URL;

public class UrlJavaType extends AbstractClassJavaType<URL>
{
    public static final UrlJavaType INSTANCE;
    
    public UrlJavaType() {
        super(URL.class);
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        return context.getJdbcType(12);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final URL value) {
        return value.toExternalForm();
    }
    
    @Override
    public URL fromString(final CharSequence string) {
        try {
            return new URL(string.toString());
        }
        catch (final MalformedURLException e) {
            throw new HibernateException("Unable to convert string [" + string + "] to URL : " + e);
        }
    }
    
    @Override
    public <X> X unwrap(final URL value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (URL.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)this.toString(value);
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> URL wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof URL) {
            return (URL)value;
        }
        if (value instanceof CharSequence) {
            return this.fromString((CharSequence)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    static {
        INSTANCE = new UrlJavaType();
    }
}
