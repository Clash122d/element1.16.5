// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmOrderByClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;

public interface SqmFunctionDescriptor
{
     <T> SelfRenderingSqmFunction<T> generateSqmExpression(final List<? extends SqmTypedNode<?>> p0, final ReturnableType<T> p1, final QueryEngine p2);
    
    default <T> SelfRenderingSqmFunction<T> generateAggregateSqmExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        throw new UnsupportedOperationException("Not an aggregate function");
    }
    
    default <T> SelfRenderingSqmFunction<T> generateOrderedSetAggregateSqmExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final SqmOrderByClause withinGroupClause, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        throw new UnsupportedOperationException("Not an ordered set aggregate function");
    }
    
    default <T> SelfRenderingSqmFunction<T> generateWindowSqmExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final Boolean respectNulls, final Boolean fromFirst, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        throw new UnsupportedOperationException("Not a window function");
    }
    
    default <T> SelfRenderingSqmFunction<T> generateSqmExpression(final SqmTypedNode<?> argument, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        return this.generateSqmExpression(Collections.singletonList(argument), impliedResultType, queryEngine);
    }
    
    default <T> SelfRenderingSqmFunction<T> generateSqmExpression(final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        return this.generateSqmExpression(Collections.emptyList(), impliedResultType, queryEngine);
    }
    
    default boolean alwaysIncludesParentheses() {
        return true;
    }
    
    default String getSignature(final String name) {
        return name;
    }
    
    default FunctionKind getFunctionKind() {
        return FunctionKind.NORMAL;
    }
    
    ArgumentsValidator getArgumentsValidator();
}
