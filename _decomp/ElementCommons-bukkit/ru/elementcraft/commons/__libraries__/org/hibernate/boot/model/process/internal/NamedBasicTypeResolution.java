// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;

public class NamedBasicTypeResolution<J> implements BasicValue.Resolution<J>
{
    private final JavaType<J> domainJtd;
    private final BasicType basicType;
    private final BasicValueConverter valueConverter;
    private final MutabilityPlan<J> mutabilityPlan;
    
    public NamedBasicTypeResolution(final JavaType<J> domainJtd, final BasicType basicType, final BasicValueConverter valueConverter, final Function<TypeConfiguration, MutabilityPlan> explicitMutabilityPlanAccess, final MetadataBuildingContext context) {
        this.domainJtd = domainJtd;
        this.basicType = basicType;
        this.valueConverter = valueConverter;
        final MutabilityPlan explicitPlan = (explicitMutabilityPlanAccess != null) ? explicitMutabilityPlanAccess.apply(context.getBootstrapContext().getTypeConfiguration()) : null;
        this.mutabilityPlan = ((explicitPlan != null) ? explicitPlan : domainJtd.getMutabilityPlan());
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.basicType;
    }
    
    @Override
    public BasicType getLegacyResolvedBasicType() {
        return this.basicType;
    }
    
    @Override
    public JavaType<J> getDomainJavaType() {
        return this.domainJtd;
    }
    
    @Override
    public JavaType<?> getRelationalJavaType() {
        return (this.valueConverter == null) ? this.basicType.getJavaTypeDescriptor() : this.valueConverter.getRelationalJavaType();
    }
    
    @Override
    public JdbcType getJdbcType() {
        return this.basicType.getJdbcType();
    }
    
    @Override
    public BasicValueConverter getValueConverter() {
        return this.valueConverter;
    }
    
    @Override
    public MutabilityPlan<J> getMutabilityPlan() {
        return this.mutabilityPlan;
    }
}
