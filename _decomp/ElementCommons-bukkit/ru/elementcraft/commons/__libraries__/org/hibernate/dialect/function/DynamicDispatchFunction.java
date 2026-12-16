// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmOrderByClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;

public class DynamicDispatchFunction implements SqmFunctionDescriptor, ArgumentsValidator
{
    private final SqmFunctionRegistry functionRegistry;
    private final String[] functionNames;
    private final FunctionKind functionKind;
    
    public DynamicDispatchFunction(final SqmFunctionRegistry functionRegistry, final String... functionNames) {
        this.functionRegistry = functionRegistry;
        this.functionNames = functionNames;
        FunctionKind functionKind = null;
        for (final String overload : functionNames) {
            final SqmFunctionDescriptor functionDescriptor = functionRegistry.findFunctionDescriptor(overload);
            if (functionDescriptor == null) {
                throw new IllegalArgumentException("No function registered under the name '" + overload);
            }
            if (functionKind == null) {
                functionKind = functionDescriptor.getFunctionKind();
            }
            else if (functionKind != functionDescriptor.getFunctionKind()) {
                throw new IllegalArgumentException("Function has function kind " + functionDescriptor.getFunctionKind() + ", but other overloads have " + functionKind + ". An overloaded function needs a single function kind.");
            }
        }
        this.functionKind = functionKind;
    }
    
    @Override
    public FunctionKind getFunctionKind() {
        return this.functionKind;
    }
    
    @Override
    public <T> SelfRenderingSqmFunction<T> generateSqmExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final SqmFunctionDescriptor functionDescriptor = this.validateGetFunction(arguments, queryEngine.getTypeConfiguration());
        return functionDescriptor.generateSqmExpression(arguments, impliedResultType, queryEngine);
    }
    
    @Override
    public <T> SelfRenderingSqmFunction<T> generateAggregateSqmExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final SqmFunctionDescriptor functionDescriptor = this.validateGetFunction(arguments, queryEngine.getTypeConfiguration());
        return functionDescriptor.generateAggregateSqmExpression(arguments, filter, impliedResultType, queryEngine);
    }
    
    @Override
    public <T> SelfRenderingSqmFunction<T> generateOrderedSetAggregateSqmExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final SqmOrderByClause withinGroupClause, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final SqmFunctionDescriptor functionDescriptor = this.validateGetFunction(arguments, queryEngine.getTypeConfiguration());
        return functionDescriptor.generateOrderedSetAggregateSqmExpression(arguments, filter, withinGroupClause, impliedResultType, queryEngine);
    }
    
    @Override
    public <T> SelfRenderingSqmFunction<T> generateWindowSqmExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final Boolean respectNulls, final Boolean fromFirst, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final SqmFunctionDescriptor functionDescriptor = this.validateGetFunction(arguments, queryEngine.getTypeConfiguration());
        return functionDescriptor.generateWindowSqmExpression(arguments, filter, respectNulls, fromFirst, impliedResultType, queryEngine);
    }
    
    @Override
    public ArgumentsValidator getArgumentsValidator() {
        return this;
    }
    
    @Override
    public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
        this.validateGetFunction(arguments, typeConfiguration);
    }
    
    private SqmFunctionDescriptor validateGetFunction(final List<? extends SqmTypedNode<?>> arguments, final TypeConfiguration typeConfiguration) {
        RuntimeException exception = null;
        final String[] functionNames = this.functionNames;
        final int length = functionNames.length;
        int i = 0;
        while (i < length) {
            final String overload = functionNames[i];
            final SqmFunctionDescriptor functionDescriptor = this.functionRegistry.findFunctionDescriptor(overload);
            if (functionDescriptor == null) {
                throw new IllegalArgumentException("No function registered under the name '" + overload);
            }
            try {
                functionDescriptor.getArgumentsValidator().validate(arguments, overload, typeConfiguration);
                return functionDescriptor;
            }
            catch (final RuntimeException ex) {
                if (exception == null) {
                    exception = ex;
                }
                else {
                    exception.addSuppressed(ex);
                }
                ++i;
                continue;
            }
            break;
        }
        throw exception;
    }
}
