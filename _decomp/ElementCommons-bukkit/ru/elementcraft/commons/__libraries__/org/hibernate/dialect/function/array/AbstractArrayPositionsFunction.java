// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.ParameterizedTypeImpl;
import java.lang.reflect.Type;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public abstract class AbstractArrayPositionsFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    public AbstractArrayPositionsFunction(final boolean list, final TypeConfiguration typeConfiguration) {
        super("array_positions" + (list ? "_list" : ""), (ArgumentsValidator)new ArgumentTypesValidator(StandardArgumentsValidators.composite(StandardArgumentsValidators.exactly(2), ArrayAndElementArgumentValidator.DEFAULT_INSTANCE), new FunctionParameterType[] { FunctionParameterType.ANY, FunctionParameterType.ANY }), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.standardBasicTypeForJavaType((Type)(list ? new ParameterizedTypeImpl(List.class, new Type[] { Integer.class }, null) : int[].class))), ArrayAndElementArgumentTypeResolver.DEFAULT_INSTANCE);
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(ARRAY array, OBJECT element)";
    }
}
