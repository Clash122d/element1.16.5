// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.ConvertedBasicTypeImpl;

public class DiscriminatorTypeImpl<O> extends ConvertedBasicTypeImpl<O> implements DiscriminatorType<O>
{
    private final JavaType<O> domainJavaType;
    private final BasicType<?> underlyingJdbcMapping;
    
    public DiscriminatorTypeImpl(final BasicType<?> underlyingJdbcMapping, final DiscriminatorConverter<O, ?> discriminatorValueConverter) {
        super(discriminatorValueConverter.getDiscriminatorName(), "Discriminator type " + discriminatorValueConverter.getDiscriminatorName(), underlyingJdbcMapping.getJdbcType(), (BasicValueConverter<O, ?>)discriminatorValueConverter);
        assert underlyingJdbcMapping.getJdbcJavaType() == discriminatorValueConverter.getRelationalJavaType();
        this.domainJavaType = discriminatorValueConverter.getDomainJavaType();
        this.underlyingJdbcMapping = underlyingJdbcMapping;
    }
    
    @Override
    public BasicType<?> getUnderlyingJdbcMapping() {
        return this.underlyingJdbcMapping;
    }
    
    @Override
    public DiscriminatorConverter getValueConverter() {
        return (DiscriminatorConverter)super.getValueConverter();
    }
    
    @Override
    public Class getJavaType() {
        return this.domainJavaType.getJavaTypeClass();
    }
    
    @Override
    public boolean canDoExtraction() {
        return this.underlyingJdbcMapping.canDoExtraction();
    }
    
    @Override
    public JavaType<O> getExpressibleJavaType() {
        return this.domainJavaType;
    }
}
