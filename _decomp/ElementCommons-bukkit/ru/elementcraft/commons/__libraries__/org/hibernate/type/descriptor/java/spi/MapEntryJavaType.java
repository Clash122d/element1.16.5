// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.AbstractClassJavaType;

public class MapEntryJavaType extends AbstractClassJavaType<Map.Entry>
{
    public static final MapEntryJavaType INSTANCE;
    
    public MapEntryJavaType() {
        super(Map.Entry.class);
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        throw new UnsupportedOperationException("Unsupported attempt to resolve JDBC type for Map.Entry");
    }
    
    @Override
    public Map.Entry fromString(final CharSequence string) {
        throw new UnsupportedOperationException("Unsupported attempt create Map.Entry from String");
    }
    
    @Override
    public <X> X unwrap(final Map.Entry value, final Class<X> type, final WrapperOptions options) {
        throw new UnsupportedOperationException("Unsupported attempt to unwrap Map.Entry value");
    }
    
    @Override
    public <X> Map.Entry wrap(final X value, final WrapperOptions options) {
        throw new UnsupportedOperationException("Unsupported attempt to wrap Map.Entry value");
    }
    
    static {
        INSTANCE = new MapEntryJavaType();
    }
}
