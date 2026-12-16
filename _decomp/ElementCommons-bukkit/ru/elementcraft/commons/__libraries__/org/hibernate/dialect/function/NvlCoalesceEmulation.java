// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmFunctionDescriptor;

public class NvlCoalesceEmulation extends AbstractSqmFunctionDescriptor
{
    public NvlCoalesceEmulation() {
        super("coalesce", StandardArgumentsValidators.min(2), StandardFunctionReturnTypeResolvers.useFirstNonNull(), StandardFunctionArgumentTypeResolvers.IMPLIED_RESULT_TYPE);
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final SqmFunctionDescriptor nvl = queryEngine.getSqmFunctionRegistry().namedDescriptorBuilder("nvl").setExactArgumentCount(2).descriptor();
        int pos = arguments.size();
        SqmExpression<?> result = (SqmExpression<?>)arguments.get(--pos);
        SqmExpression<?> next;
        for (ReturnableType<?> type = (ReturnableType)result.getNodeType(); pos > 0; next = (SqmExpression)arguments.get(--pos), result = nvl.generateSqmExpression(Arrays.asList(next, result), type, queryEngine)) {}
        return (SelfRenderingSqmFunction)result;
    }
}
