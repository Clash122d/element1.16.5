// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class DynamicModelJavaType implements JavaType<Map<?, ?>>
{
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Map<?, ?> fromString(final CharSequence string) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <X> X unwrap(final Map<?, ?> value, final Class<X> type, final WrapperOptions options) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <X> Map<?, ?> wrap(final X value, final WrapperOptions options) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Class<Map<?, ?>> getJavaTypeClass() {
        return (Class<Map<?, ?>>)Map.class;
    }
}
