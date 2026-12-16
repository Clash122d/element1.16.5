// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public abstract class AbstractArrayIncludesFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    protected final boolean nullable;
    
    public AbstractArrayIncludesFunction(final boolean nullable, final TypeConfiguration typeConfiguration) {
        super("array_includes" + (nullable ? "_nullable" : ""), StandardArgumentsValidators.composite(StandardArgumentsValidators.exactly(2), ArrayIncludesArgumentValidator.INSTANCE), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.standardBasicTypeForJavaType(Boolean.class)), ArrayIncludesArgumentTypeResolver.INSTANCE);
        this.nullable = nullable;
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(ARRAY haystackArray, OBJECT needleArray)";
    }
}
