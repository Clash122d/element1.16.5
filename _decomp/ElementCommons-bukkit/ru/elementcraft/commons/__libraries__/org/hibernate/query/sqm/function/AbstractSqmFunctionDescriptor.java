// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmOrderByClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;

public abstract class AbstractSqmFunctionDescriptor implements SqmFunctionDescriptor
{
    private final ArgumentsValidator argumentsValidator;
    private final FunctionReturnTypeResolver returnTypeResolver;
    private final FunctionArgumentTypeResolver functionArgumentTypeResolver;
    private final String name;
    
    public AbstractSqmFunctionDescriptor(final String name) {
        this(name, null, null, null);
    }
    
    public AbstractSqmFunctionDescriptor(final String name, final ArgumentsValidator argumentsValidator) {
        this(name, argumentsValidator, null, null);
    }
    
    public AbstractSqmFunctionDescriptor(final String name, final ArgumentsValidator argumentsValidator, final FunctionArgumentTypeResolver argumentTypeResolver) {
        this(name, argumentsValidator, null, argumentTypeResolver);
    }
    
    public AbstractSqmFunctionDescriptor(final String name, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver, final FunctionArgumentTypeResolver argumentTypeResolver) {
        this.name = name;
        this.argumentsValidator = ((argumentsValidator == null) ? StandardArgumentsValidators.NONE : argumentsValidator);
        this.returnTypeResolver = ((returnTypeResolver == null) ? StandardFunctionReturnTypeResolvers.useFirstNonNull() : returnTypeResolver);
        this.functionArgumentTypeResolver = ((argumentTypeResolver == null) ? StandardFunctionArgumentTypeResolvers.NULL : argumentTypeResolver);
    }
    
    public String getName() {
        return this.name;
    }
    
    @Override
    public String getSignature(final String name) {
        return this.getReturnSignature() + name + this.getArgumentListSignature();
    }
    
    @Override
    public ArgumentsValidator getArgumentsValidator() {
        return this.argumentsValidator;
    }
    
    public FunctionReturnTypeResolver getReturnTypeResolver() {
        return this.returnTypeResolver;
    }
    
    public FunctionArgumentTypeResolver getArgumentTypeResolver() {
        return this.functionArgumentTypeResolver;
    }
    
    public String getReturnSignature() {
        final String result = this.returnTypeResolver.getReturnType();
        return result.isEmpty() ? "" : result;
    }
    
    public String getArgumentListSignature() {
        final String args = this.argumentsValidator.getSignature();
        return this.alwaysIncludesParentheses() ? args : ("()".equals(args) ? "" : ("[" + args));
    }
    
    @Override
    public final <T> SelfRenderingSqmFunction<T> generateSqmExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        this.argumentsValidator.validate(arguments, this.getName(), queryEngine.getTypeConfiguration());
        return (SelfRenderingSqmFunction<T>)this.generateSqmFunctionExpression(arguments, (ReturnableType<Object>)impliedResultType, queryEngine);
    }
    
    @Override
    public final <T> SelfRenderingSqmFunction<T> generateAggregateSqmExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        this.argumentsValidator.validate(arguments, this.getName(), queryEngine.getTypeConfiguration());
        return this.generateSqmAggregateFunctionExpression(arguments, filter, impliedResultType, queryEngine);
    }
    
    @Override
    public final <T> SelfRenderingSqmFunction<T> generateOrderedSetAggregateSqmExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final SqmOrderByClause withinGroupClause, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        this.argumentsValidator.validate(arguments, this.getName(), queryEngine.getTypeConfiguration());
        return this.generateSqmOrderedSetAggregateFunctionExpression(arguments, filter, withinGroupClause, impliedResultType, queryEngine);
    }
    
    @Override
    public final <T> SelfRenderingSqmFunction<T> generateWindowSqmExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final Boolean respectNulls, final Boolean fromFirst, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        this.argumentsValidator.validate(arguments, this.getName(), queryEngine.getTypeConfiguration());
        return this.generateSqmWindowFunctionExpression(arguments, filter, respectNulls, fromFirst, impliedResultType, queryEngine);
    }
    
    protected abstract <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> p0, final ReturnableType<T> p1, final QueryEngine p2);
    
    protected <T> SelfRenderingSqmAggregateFunction<T> generateSqmAggregateFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        return (SelfRenderingSqmAggregateFunction)this.generateSqmExpression(arguments, impliedResultType, queryEngine);
    }
    
    protected <T> SelfRenderingSqmAggregateFunction<T> generateSqmOrderedSetAggregateFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final SqmOrderByClause withinGroupClause, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        return (SelfRenderingSqmAggregateFunction)this.generateSqmExpression(arguments, impliedResultType, queryEngine);
    }
    
    protected <T> SelfRenderingSqmWindowFunction<T> generateSqmWindowFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final Boolean respectNulls, final Boolean fromFirst, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        return (SelfRenderingSqmWindowFunction)this.generateSqmExpression(arguments, impliedResultType, queryEngine);
    }
}
