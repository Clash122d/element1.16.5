// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.RegistryHelper;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.JpaAttributeConverterCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;

public class JpaAttributeConverterImpl<O, R> implements JpaAttributeConverter<O, R>
{
    private final ManagedBean<? extends AttributeConverter<O, R>> attributeConverterBean;
    private final JavaType<? extends AttributeConverter<O, R>> converterJtd;
    private final JavaType<O> domainJtd;
    private final JavaType<R> jdbcJtd;
    
    public JpaAttributeConverterImpl(final ManagedBean<? extends AttributeConverter<O, R>> attributeConverterBean, final JavaType<? extends AttributeConverter<O, R>> converterJtd, final JavaType<O> domainJtd, final JavaType<R> jdbcJtd) {
        this.attributeConverterBean = attributeConverterBean;
        this.converterJtd = converterJtd;
        this.domainJtd = domainJtd;
        this.jdbcJtd = jdbcJtd;
    }
    
    public JpaAttributeConverterImpl(final ManagedBean<? extends AttributeConverter<O, R>> attributeConverterBean, final JavaType<? extends AttributeConverter<O, R>> converterJtd, final Class<O> domainJavaType, final Class<R> jdbcJavaType, final JpaAttributeConverterCreationContext context) {
        this.attributeConverterBean = attributeConverterBean;
        this.converterJtd = converterJtd;
        final JavaTypeRegistry jtdRegistry = context.getJavaTypeRegistry();
        this.jdbcJtd = jtdRegistry.getDescriptor(jdbcJavaType);
        this.domainJtd = jtdRegistry.resolveDescriptor(domainJavaType, () -> RegistryHelper.INSTANCE.createTypeDescriptor(domainJavaType, () -> {
            final Class<? extends AttributeConverter<O, R>> converterClass = attributeConverterBean.getBeanClass();
            final MutabilityPlan<Object> mutabilityPlan = RegistryHelper.INSTANCE.determineMutabilityPlan(converterClass, context.getTypeConfiguration());
            if (mutabilityPlan != null) {
                return mutabilityPlan;
            }
            else {
                return new AttributeConverterMutabilityPlanImpl<Object>(this, true);
            }
        }, context.getTypeConfiguration()));
    }
    
    @Override
    public ManagedBean<? extends AttributeConverter<O, R>> getConverterBean() {
        return this.attributeConverterBean;
    }
    
    @Override
    public O toDomainValue(final R relationalForm) {
        try {
            return ((AttributeConverter)this.attributeConverterBean.getBeanInstance()).convertToEntityAttribute(relationalForm);
        }
        catch (final PersistenceException pe) {
            throw pe;
        }
        catch (final RuntimeException re) {
            throw new PersistenceException("Error attempting to apply AttributeConverter", re);
        }
    }
    
    @Override
    public R toRelationalValue(final O domainForm) {
        try {
            return ((AttributeConverter)this.attributeConverterBean.getBeanInstance()).convertToDatabaseColumn(domainForm);
        }
        catch (final PersistenceException pe) {
            throw pe;
        }
        catch (final RuntimeException re) {
            throw new PersistenceException("Error attempting to apply AttributeConverter: " + re.getMessage(), (Throwable)re);
        }
    }
    
    @Override
    public JavaType<? extends AttributeConverter<O, R>> getConverterJavaType() {
        return this.converterJtd;
    }
    
    @Override
    public JavaType<O> getDomainJavaType() {
        return this.domainJtd;
    }
    
    @Override
    public JavaType<R> getRelationalJavaType() {
        return this.jdbcJtd;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final JpaAttributeConverterImpl<?, ?> that = (JpaAttributeConverterImpl<?, ?>)o;
        return this.attributeConverterBean.equals(that.attributeConverterBean) && this.converterJtd.equals(that.converterJtd) && this.domainJtd.equals(that.domainJtd) && this.jdbcJtd.equals(that.jdbcJtd);
    }
    
    @Override
    public int hashCode() {
        int result = this.attributeConverterBean.hashCode();
        result = 31 * result + this.converterJtd.hashCode();
        result = 31 * result + this.domainJtd.hashCode();
        result = 31 * result + this.jdbcJtd.hashCode();
        return result;
    }
}
