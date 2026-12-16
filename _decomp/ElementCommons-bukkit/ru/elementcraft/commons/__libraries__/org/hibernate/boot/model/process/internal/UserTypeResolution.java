// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CustomType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;

public class UserTypeResolution<T> implements BasicValue.Resolution<T>
{
    private final CustomType<T> userTypeAdapter;
    private final MutabilityPlan<T> mutabilityPlan;
    private final Properties combinedTypeParameters;
    
    public UserTypeResolution(final CustomType<T> userTypeAdapter, final MutabilityPlan<T> explicitMutabilityPlan, final Properties combinedTypeParameters) {
        this.userTypeAdapter = userTypeAdapter;
        this.combinedTypeParameters = combinedTypeParameters;
        this.mutabilityPlan = ((explicitMutabilityPlan != null) ? explicitMutabilityPlan : new UserTypeMutabilityPlanAdapter<T>(userTypeAdapter.getUserType()));
    }
    
    @Override
    public JavaType<T> getDomainJavaType() {
        return this.userTypeAdapter.getJavaTypeDescriptor();
    }
    
    @Override
    public JavaType<?> getRelationalJavaType() {
        return this.userTypeAdapter.getJavaTypeDescriptor();
    }
    
    @Override
    public JdbcType getJdbcType() {
        return this.userTypeAdapter.getJdbcType();
    }
    
    @Override
    public BasicValueConverter<T, ?> getValueConverter() {
        return null;
    }
    
    @Override
    public MutabilityPlan<T> getMutabilityPlan() {
        return this.mutabilityPlan;
    }
    
    @Override
    public BasicType<T> getLegacyResolvedBasicType() {
        return this.userTypeAdapter;
    }
    
    @Override
    public Properties getCombinedTypeParameters() {
        return this.combinedTypeParameters;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.userTypeAdapter;
    }
}
