// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;

public class CustomMutabilityConvertedPrimitiveBasicTypeImpl<J> extends CustomMutabilityConvertedBasicTypeImpl<J>
{
    private final Class<J> primitiveClass;
    
    public CustomMutabilityConvertedPrimitiveBasicTypeImpl(final String name, final String description, final JdbcType jdbcType, final BasicValueConverter<J, ?> converter, final Class<J> primitiveClass, final MutabilityPlan<J> mutabilityPlan) {
        super(name, description, jdbcType, converter, mutabilityPlan);
        assert primitiveClass.isPrimitive();
        this.primitiveClass = primitiveClass;
    }
    
    @Override
    public Class<J> getJavaType() {
        return this.primitiveClass;
    }
}
