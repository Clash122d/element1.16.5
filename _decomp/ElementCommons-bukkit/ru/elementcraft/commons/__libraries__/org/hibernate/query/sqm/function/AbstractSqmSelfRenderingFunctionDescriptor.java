// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmOrderByClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;

public abstract class AbstractSqmSelfRenderingFunctionDescriptor extends AbstractSqmFunctionDescriptor implements FunctionRenderer
{
    private final FunctionKind functionKind;
    
    public AbstractSqmSelfRenderingFunctionDescriptor(final String name, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver, final FunctionArgumentTypeResolver argumentTypeResolver) {
        super(name, argumentsValidator, returnTypeResolver, argumentTypeResolver);
        this.functionKind = FunctionKind.NORMAL;
    }
    
    public AbstractSqmSelfRenderingFunctionDescriptor(final String name, final FunctionKind functionKind, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver, final FunctionArgumentTypeResolver argumentTypeResolver) {
        super(name, argumentsValidator, returnTypeResolver, argumentTypeResolver);
        this.functionKind = functionKind;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, walker);
    }
    
    @Override
    public FunctionKind getFunctionKind() {
        return this.functionKind;
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        switch (this.functionKind) {
            case ORDERED_SET_AGGREGATE: {
                return this.generateOrderedSetAggregateSqmExpression(arguments, null, null, impliedResultType, queryEngine);
            }
            case AGGREGATE: {
                return this.generateAggregateSqmExpression(arguments, null, impliedResultType, queryEngine);
            }
            case WINDOW: {
                return this.generateWindowSqmExpression(arguments, null, null, null, impliedResultType, queryEngine);
            }
            default: {
                return new SelfRenderingSqmFunction<T>(this, this, arguments, impliedResultType, this.getArgumentsValidator(), this.getReturnTypeResolver(), queryEngine.getCriteriaBuilder(), this.getName());
            }
        }
    }
    
    public <T> SelfRenderingSqmAggregateFunction<T> generateSqmAggregateFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        if (this.functionKind != FunctionKind.AGGREGATE) {
            throw new UnsupportedOperationException("The function " + this.getName() + " is not an aggregate function");
        }
        return new SelfRenderingSqmAggregateFunction<T>(this, this, arguments, filter, impliedResultType, this.getArgumentsValidator(), this.getReturnTypeResolver(), queryEngine.getCriteriaBuilder(), this.getName());
    }
    
    public <T> SelfRenderingSqmOrderedSetAggregateFunction<T> generateSqmOrderedSetAggregateFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final SqmOrderByClause withinGroupClause, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        if (this.functionKind != FunctionKind.ORDERED_SET_AGGREGATE) {
            throw new UnsupportedOperationException("The function " + this.getName() + " is not an ordered set-aggregate function");
        }
        return new SelfRenderingSqmOrderedSetAggregateFunction<T>(this, this, arguments, filter, withinGroupClause, impliedResultType, this.getArgumentsValidator(), this.getReturnTypeResolver(), queryEngine.getCriteriaBuilder(), this.getName());
    }
    
    @Override
    protected <T> SelfRenderingSqmWindowFunction<T> generateSqmWindowFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final Boolean respectNulls, final Boolean fromFirst, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        if (this.functionKind != FunctionKind.WINDOW) {
            throw new UnsupportedOperationException("The function " + this.getName() + " is not a window function");
        }
        return new SelfRenderingSqmWindowFunction<T>(this, this, arguments, filter, respectNulls, fromFirst, impliedResultType, this.getArgumentsValidator(), this.getReturnTypeResolver(), queryEngine.getCriteriaBuilder(), this.getName());
    }
}
