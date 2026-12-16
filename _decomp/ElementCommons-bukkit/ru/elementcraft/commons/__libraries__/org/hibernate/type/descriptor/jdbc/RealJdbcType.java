// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

@Deprecated
public class RealJdbcType extends FloatJdbcType
{
    public static final RealJdbcType INSTANCE;
    
    @Override
    public int getJdbcTypeCode() {
        return 7;
    }
    
    @Override
    public String getFriendlyName() {
        return "REAL";
    }
    
    @Override
    public String toString() {
        return "RealTypeDescriptor";
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer length, final Integer scale, final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getJavaTypeRegistry().getDescriptor(Float.class);
    }
    
    @Override
    public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
        return Float.class;
    }
    
    static {
        INSTANCE = new RealJdbcType();
    }
}
