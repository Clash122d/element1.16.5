// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal.JpaAttributeConverterImpl;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.JpaAttributeConverterCreationContext;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Converter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.ClassmateContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.AutoApplicableConverterDescriptor;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;

public abstract class AbstractConverterDescriptor implements ConverterDescriptor
{
    private final Class<? extends AttributeConverter<?, ?>> converterClass;
    private final ResolvedType domainType;
    private final ResolvedType jdbcType;
    private final AutoApplicableConverterDescriptor autoApplicableDescriptor;
    
    public AbstractConverterDescriptor(final Class<? extends AttributeConverter<?, ?>> converterClass, final Boolean forceAutoApply, final ClassmateContext classmateContext) {
        this.converterClass = converterClass;
        final List<ResolvedType> converterParamTypes = ConverterHelper.resolveConverterClassParamTypes(converterClass, classmateContext);
        this.domainType = converterParamTypes.get(0);
        this.jdbcType = converterParamTypes.get(1);
        this.autoApplicableDescriptor = this.resolveAutoApplicableDescriptor(converterClass, forceAutoApply);
    }
    
    private AutoApplicableConverterDescriptor resolveAutoApplicableDescriptor(final Class<? extends AttributeConverter> converterClass, final Boolean forceAutoApply) {
        boolean autoApply;
        if (forceAutoApply != null) {
            autoApply = forceAutoApply;
        }
        else {
            final Converter annotation = converterClass.getAnnotation(Converter.class);
            autoApply = (annotation != null && annotation.autoApply());
        }
        return autoApply ? new AutoApplicableConverterDescriptorStandardImpl(this) : AutoApplicableConverterDescriptorBypassedImpl.INSTANCE;
    }
    
    @Override
    public Class<? extends AttributeConverter<?, ?>> getAttributeConverterClass() {
        return this.converterClass;
    }
    
    @Override
    public ResolvedType getDomainValueResolvedType() {
        return this.domainType;
    }
    
    @Override
    public ResolvedType getRelationalValueResolvedType() {
        return this.jdbcType;
    }
    
    @Override
    public AutoApplicableConverterDescriptor getAutoApplyDescriptor() {
        return this.autoApplicableDescriptor;
    }
    
    @Override
    public JpaAttributeConverter<?, ?> createJpaAttributeConverter(final JpaAttributeConverterCreationContext context) {
        final JavaType<?> converterJtd = context.getJavaTypeRegistry().getDescriptor(this.getAttributeConverterClass());
        final Class<?> domainJavaType = this.getDomainValueResolvedType().getErasedType();
        final Class<?> jdbcJavaType = this.getRelationalValueResolvedType().getErasedType();
        return new JpaAttributeConverterImpl<Object, Object>(this.createManagedBean(context), (JavaType<? extends AttributeConverter<?, ?>>)converterJtd, domainJavaType, jdbcJavaType, context);
    }
    
    protected abstract ManagedBean<? extends AttributeConverter<?, ?>> createManagedBean(final JpaAttributeConverterCreationContext p0);
}
