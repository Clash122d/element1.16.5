// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TrimSpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTrimSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmFunctionDescriptor;

public class LpadRpadPadEmulation extends AbstractSqmFunctionDescriptor
{
    public LpadRpadPadEmulation(final TypeConfiguration typeConfiguration) {
        super("pad", new ArgumentTypesValidator(StandardArgumentsValidators.between(3, 4), new FunctionParameterType[] { FunctionParameterType.STRING, FunctionParameterType.INTEGER, FunctionParameterType.TRIM_SPEC, FunctionParameterType.STRING }), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.STRING)), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, FunctionParameterType.STRING, FunctionParameterType.INTEGER, FunctionParameterType.TRIM_SPEC, FunctionParameterType.STRING));
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final SqmTrimSpecification padSpec = (SqmTrimSpecification)arguments.get(2);
        final String padName = (padSpec.getSpecification() == TrimSpec.LEADING) ? "lpad" : "rpad";
        return queryEngine.getSqmFunctionRegistry().findFunctionDescriptor(padName).generateSqmExpression((arguments.size() > 3) ? Arrays.asList((SqmTypedNode)arguments.get(0), (SqmTypedNode)arguments.get(1), (SqmTypedNode)arguments.get(3)) : Arrays.asList((SqmTypedNode)arguments.get(0), (SqmTypedNode)arguments.get(1)), impliedResultType, queryEngine);
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(STRING string with INTEGER length {leading|trailing}[ STRING character])";
    }
}
