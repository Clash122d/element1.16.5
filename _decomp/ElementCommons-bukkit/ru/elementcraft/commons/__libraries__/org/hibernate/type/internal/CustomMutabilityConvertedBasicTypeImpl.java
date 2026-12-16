// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;

public class CustomMutabilityConvertedBasicTypeImpl<J> extends ConvertedBasicTypeImpl<J>
{
    private final MutabilityPlan<J> mutabilityPlan;
    
    public CustomMutabilityConvertedBasicTypeImpl(final String name, final JdbcType jdbcType, final BasicValueConverter<J, ?> converter, final MutabilityPlan<J> mutabilityPlan) {
        super(name, jdbcType, converter);
        this.mutabilityPlan = mutabilityPlan;
    }
    
    public CustomMutabilityConvertedBasicTypeImpl(final String name, final String description, final JdbcType jdbcType, final BasicValueConverter<J, ?> converter, final MutabilityPlan<J> mutabilityPlan) {
        super(name, description, jdbcType, converter);
        this.mutabilityPlan = mutabilityPlan;
    }
    
    @Override
    protected MutabilityPlan<J> getMutabilityPlan() {
        return this.mutabilityPlan;
    }
}
