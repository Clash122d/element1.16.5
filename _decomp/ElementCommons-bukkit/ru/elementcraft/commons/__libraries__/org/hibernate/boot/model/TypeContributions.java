// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.CustomType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeConstructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public interface TypeContributions
{
    TypeConfiguration getTypeConfiguration();
    
    default void contributeJavaType(final JavaType<?> descriptor) {
        this.getTypeConfiguration().getJavaTypeRegistry().addDescriptor(descriptor);
    }
    
    default void contributeJdbcType(final JdbcType descriptor) {
        this.getTypeConfiguration().getJdbcTypeRegistry().addDescriptor(descriptor);
    }
    
    default void contributeJdbcTypeConstructor(final JdbcTypeConstructor typeConstructor) {
        this.getTypeConfiguration().getJdbcTypeRegistry().addTypeConstructor(typeConstructor);
    }
    
    default void contributeType(final UserType<?> type) {
        this.contributeType(type, type.returnedClass().getTypeName());
    }
    
    @Incubating
    default void contributeType(final CompositeUserType<?> type) {
        throw new UnsupportedOperationException();
    }
    
    @Incubating
    default void contributeAttributeConverter(final Class<? extends AttributeConverter<?, ?>> converterClass) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated(since = "6.0")
    default void contributeType(final BasicType<?> type) {
        this.getTypeConfiguration().getBasicTypeRegistry().register(type);
        final JavaType<?> javaType = type.getJavaTypeDescriptor();
        this.getTypeConfiguration().getJavaTypeRegistry().resolveDescriptor(javaType.getJavaType(), () -> javaType);
    }
    
    @Deprecated(since = "5.3")
    default void contributeType(final BasicType<?> type, final String... keys) {
        this.getTypeConfiguration().getBasicTypeRegistry().register(type, keys);
        final JavaType<?> javaType = type.getJavaTypeDescriptor();
        this.getTypeConfiguration().getJavaTypeRegistry().resolveDescriptor(javaType.getJavaType(), () -> javaType);
    }
    
    @Deprecated(since = "5.3")
    default void contributeType(final UserType<?> type, final String... keys) {
        final CustomType<?> customType = this.getTypeConfiguration().getBasicTypeRegistry().register(type, keys);
        final JavaType<?> javaType = customType.getJavaTypeDescriptor();
        this.getTypeConfiguration().getJavaTypeRegistry().resolveDescriptor(javaType.getJavaType(), () -> javaType);
    }
}
