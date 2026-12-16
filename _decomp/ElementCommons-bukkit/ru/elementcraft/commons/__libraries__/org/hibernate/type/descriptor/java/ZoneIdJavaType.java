// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.time.ZoneId;

public class ZoneIdJavaType extends AbstractClassJavaType<ZoneId>
{
    public static final ZoneIdJavaType INSTANCE;
    
    public ZoneIdJavaType() {
        super(ZoneId.class);
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators indicators) {
        return indicators.getJdbcType(12);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final ZoneId value) {
        return (value == null) ? null : value.getId();
    }
    
    @Override
    public ZoneId fromString(final CharSequence string) {
        return (string == null) ? null : ZoneId.of(string.toString());
    }
    
    @Override
    public <X> X unwrap(final ZoneId value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (ZoneId.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)this.toString(value);
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> ZoneId wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof ZoneId) {
            return (ZoneId)value;
        }
        if (value instanceof String) {
            return this.fromString((CharSequence)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    static {
        INSTANCE = new ZoneIdJavaType();
    }
}
