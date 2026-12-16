// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JavaTimeJdbcType;
import java.time.temporal.Temporal;

public abstract class AbstractJavaTimeJdbcType<T extends Temporal> implements JavaTimeJdbcType
{
    private final Class<T> javaTimeType;
    
    public AbstractJavaTimeJdbcType(final Class<T> javaTimeType) {
        this.javaTimeType = javaTimeType;
    }
    
    @Override
    public Class<T> getPreferredJavaTypeClass(final WrapperOptions options) {
        return this.javaTimeType;
    }
    
    @Override
    public <X> JavaType<X> getJdbcRecommendedJavaTypeMapping(final Integer precision, final Integer scale, final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getJavaTypeRegistry().getDescriptor(this.javaTimeType);
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new SetObjectBinder<X>(javaType, this, this.javaTimeType, this.getDdlTypeCode());
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new GetObjectExtractor<X>(javaType, this, this.javaTimeType);
    }
}
