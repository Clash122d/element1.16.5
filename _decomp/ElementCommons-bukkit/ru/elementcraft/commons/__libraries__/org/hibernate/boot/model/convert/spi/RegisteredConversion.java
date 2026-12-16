// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal.JpaAttributeConverterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.AutoApplicableConverterDescriptorBypassedImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.AutoApplicableConverterDescriptorStandardImpl;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.ConverterHelper;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;

public class RegisteredConversion
{
    private final Class<?> explicitDomainType;
    private final Class<? extends AttributeConverter<?, ?>> converterType;
    private final boolean autoApply;
    private final ConverterDescriptor converterDescriptor;
    
    public RegisteredConversion(final Class<?> explicitDomainType, final Class<? extends AttributeConverter<?, ?>> converterType, final boolean autoApply, final MetadataBuildingContext context) {
        assert converterType != null;
        this.explicitDomainType = explicitDomainType;
        this.converterType = converterType;
        this.autoApply = autoApply;
        this.converterDescriptor = determineConverterDescriptor(explicitDomainType, converterType, autoApply, context);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RegisteredConversion that = (RegisteredConversion)o;
        return this.autoApply == that.autoApply && Objects.equals(this.explicitDomainType, that.explicitDomainType) && this.converterType.equals(that.converterType);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.explicitDomainType, this.converterType);
    }
    
    private static ConverterDescriptor determineConverterDescriptor(final Class<?> explicitDomainType, final Class<? extends AttributeConverter<?, ?>> converterType, final boolean autoApply, final MetadataBuildingContext context) {
        final List<ResolvedType> resolvedParamTypes = ConverterHelper.resolveConverterClassParamTypes(converterType, context.getBootstrapContext().getClassmateContext());
        final ResolvedType relationalType = resolvedParamTypes.get(1);
        ResolvedType domainTypeToMatch;
        if (!Void.TYPE.equals(explicitDomainType)) {
            domainTypeToMatch = context.getBootstrapContext().getClassmateContext().getTypeResolver().resolve(explicitDomainType, new Type[0]);
        }
        else {
            domainTypeToMatch = resolvedParamTypes.get(0);
        }
        return new ConverterDescriptorImpl(converterType, domainTypeToMatch, relationalType, autoApply);
    }
    
    public Class<?> getExplicitDomainType() {
        return this.explicitDomainType;
    }
    
    public Class<? extends AttributeConverter<?, ?>> getConverterType() {
        return this.converterType;
    }
    
    public boolean isAutoApply() {
        return this.autoApply;
    }
    
    public ConverterDescriptor getConverterDescriptor() {
        return this.converterDescriptor;
    }
    
    private static class ConverterDescriptorImpl implements ConverterDescriptor
    {
        private final Class<? extends AttributeConverter<?, ?>> converterType;
        private final ResolvedType domainTypeToMatch;
        private final ResolvedType relationalType;
        private final boolean autoApply;
        private final AutoApplicableConverterDescriptor autoApplyDescriptor;
        
        public ConverterDescriptorImpl(final Class<? extends AttributeConverter<?, ?>> converterType, final ResolvedType domainTypeToMatch, final ResolvedType relationalType, final boolean autoApply) {
            this.converterType = converterType;
            this.domainTypeToMatch = domainTypeToMatch;
            this.relationalType = relationalType;
            this.autoApply = autoApply;
            this.autoApplyDescriptor = (autoApply ? new AutoApplicableConverterDescriptorStandardImpl(this) : AutoApplicableConverterDescriptorBypassedImpl.INSTANCE);
        }
        
        @Override
        public Class<? extends AttributeConverter<?, ?>> getAttributeConverterClass() {
            return this.converterType;
        }
        
        @Override
        public ResolvedType getDomainValueResolvedType() {
            return this.domainTypeToMatch;
        }
        
        @Override
        public ResolvedType getRelationalValueResolvedType() {
            return this.relationalType;
        }
        
        @Override
        public AutoApplicableConverterDescriptor getAutoApplyDescriptor() {
            return this.autoApplyDescriptor;
        }
        
        @Override
        public JpaAttributeConverter<?, ?> createJpaAttributeConverter(final JpaAttributeConverterCreationContext context) {
            final ManagedBean<? extends AttributeConverter<?, ?>> converterBean = context.getManagedBeanRegistry().getBean(this.converterType);
            final TypeConfiguration typeConfiguration = context.getTypeConfiguration();
            final JavaTypeRegistry javaTypeRegistry = typeConfiguration.getJavaTypeRegistry();
            javaTypeRegistry.resolveDescriptor(this.domainTypeToMatch.getErasedType());
            return new JpaAttributeConverterImpl<Object, Object>(converterBean, javaTypeRegistry.getDescriptor(converterBean.getBeanClass()), javaTypeRegistry.resolveDescriptor(this.domainTypeToMatch.getErasedType()), javaTypeRegistry.resolveDescriptor(this.relationalType.getErasedType()));
        }
    }
}
