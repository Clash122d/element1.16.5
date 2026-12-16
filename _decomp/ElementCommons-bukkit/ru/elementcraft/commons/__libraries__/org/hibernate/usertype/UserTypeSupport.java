// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.usertype;

import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfigurationAware;

public class UserTypeSupport<T> extends BaseUserTypeSupport<T> implements TypeConfigurationAware
{
    private final Class<?> returnedClass;
    private final int jdbcTypeCode;
    private TypeConfiguration typeConfiguration;
    
    public UserTypeSupport(final Class<?> returnedClass, final int jdbcTypeCode) {
        this.returnedClass = returnedClass;
        this.jdbcTypeCode = jdbcTypeCode;
    }
    
    @Override
    protected void resolve(final BiConsumer<BasicJavaType<T>, JdbcType> resolutionConsumer) {
        assert this.typeConfiguration != null;
        resolutionConsumer.accept((BasicJavaType)this.typeConfiguration.getJavaTypeRegistry().getDescriptor(this.returnedClass), this.typeConfiguration.getJdbcTypeRegistry().getDescriptor(this.jdbcTypeCode));
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.typeConfiguration;
    }
    
    @Override
    public void setTypeConfiguration(final TypeConfiguration typeConfiguration) {
        this.typeConfiguration = typeConfiguration;
    }
}
