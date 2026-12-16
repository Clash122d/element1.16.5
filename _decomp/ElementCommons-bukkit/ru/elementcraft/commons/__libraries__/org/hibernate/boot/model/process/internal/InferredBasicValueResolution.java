// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;

public class InferredBasicValueResolution<J, T> implements BasicValue.Resolution<J>
{
    private final JavaType<J> domainJtd;
    private final JavaType<T> relationalJtd;
    private final JdbcType jdbcType;
    private final MutabilityPlan<J> mutabilityPlan;
    private final JdbcMapping jdbcMapping;
    private final BasicType<J> legacyType;
    private BasicType<?> updatedType;
    
    public InferredBasicValueResolution(final JdbcMapping jdbcMapping, final JavaType<J> domainJtd, final JavaType<T> relationalJtd, final JdbcType jdbcType, final BasicType<J> legacyType, final MutabilityPlan<J> mutabilityPlan) {
        this.jdbcMapping = jdbcMapping;
        this.legacyType = legacyType;
        this.domainJtd = domainJtd;
        this.relationalJtd = relationalJtd;
        this.jdbcType = jdbcType;
        this.mutabilityPlan = ((mutabilityPlan == null) ? domainJtd.getMutabilityPlan() : mutabilityPlan);
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return (this.updatedType == null) ? this.jdbcMapping : this.updatedType;
    }
    
    @Override
    public BasicType<J> getLegacyResolvedBasicType() {
        return (BasicType<J>)((this.updatedType == null) ? this.legacyType : this.updatedType);
    }
    
    @Override
    public JavaType<J> getDomainJavaType() {
        return this.domainJtd;
    }
    
    @Override
    public JavaType<?> getRelationalJavaType() {
        return this.relationalJtd;
    }
    
    @Override
    public JdbcType getJdbcType() {
        return (this.updatedType == null) ? this.jdbcType : this.updatedType.getJdbcType();
    }
    
    @Override
    public BasicValueConverter<J, T> getValueConverter() {
        return (BasicValueConverter<J, T>)((this.updatedType == null) ? this.jdbcMapping.getValueConverter() : this.updatedType.getValueConverter());
    }
    
    @Override
    public MutabilityPlan<J> getMutabilityPlan() {
        return this.mutabilityPlan;
    }
    
    @Override
    public void updateResolution(final BasicType<?> type) {
        this.updatedType = type;
    }
}
