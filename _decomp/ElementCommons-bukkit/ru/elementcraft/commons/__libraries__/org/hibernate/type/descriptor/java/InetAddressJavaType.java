// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.net.UnknownHostException;
import java.net.InetAddress;

public class InetAddressJavaType extends AbstractClassJavaType<InetAddress>
{
    public static final InetAddressJavaType INSTANCE;
    
    public InetAddressJavaType() {
        super(InetAddress.class);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final InetAddress value) {
        return (value == null) ? null : value.toString();
    }
    
    @Override
    public InetAddress fromString(final CharSequence string) {
        try {
            return (string == null) ? null : InetAddress.getByName(string.toString());
        }
        catch (final UnknownHostException e) {
            throw new IllegalArgumentException(e);
        }
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators indicators) {
        return indicators.getJdbcType(3002);
    }
    
    @Override
    public <X> X unwrap(final InetAddress value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (InetAddress.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (byte[].class.isAssignableFrom(type)) {
            return (X)(Object)value.getAddress();
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)value.getHostAddress();
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> InetAddress wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof InetAddress) {
            return (InetAddress)value;
        }
        if (value instanceof byte[]) {
            try {
                return InetAddress.getByAddress((byte[])(Object)value);
            }
            catch (final UnknownHostException e) {
                throw new IllegalArgumentException(e);
            }
        }
        if (value instanceof String) {
            try {
                return InetAddress.getByName((String)value);
            }
            catch (final UnknownHostException e) {
                throw new IllegalArgumentException(e);
            }
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return 19L;
    }
    
    static {
        INSTANCE = new InetAddressJavaType();
    }
}
