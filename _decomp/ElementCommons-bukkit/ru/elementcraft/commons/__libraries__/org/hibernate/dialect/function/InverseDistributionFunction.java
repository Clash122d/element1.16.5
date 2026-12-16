// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmAggregateFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmOrderedSetAggregateFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmOrderByClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class InverseDistributionFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    public InverseDistributionFunction(final String name, final FunctionParameterType parameterType, final TypeConfiguration typeConfiguration) {
        super(name, FunctionKind.ORDERED_SET_AGGREGATE, (parameterType == null) ? StandardArgumentsValidators.exactly(0) : new ArgumentTypesValidator(StandardArgumentsValidators.exactly(1), new FunctionParameterType[] { parameterType }), null, (parameterType == null) ? null : StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, parameterType));
    }
    
    @Override
    public <T> SelfRenderingSqmOrderedSetAggregateFunction<T> generateSqmOrderedSetAggregateFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final SqmOrderByClause withinGroupClause, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        return new SelfRenderingInverseDistributionFunction<T>(arguments, filter, withinGroupClause, impliedResultType, queryEngine);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, null, Collections.emptyList(), returnType, walker);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, filter, Collections.emptyList(), returnType, walker);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final List<SortSpecification> withinGroup, final ReturnableType<?> returnType, final SqlAstTranslator<?> translator) {
        if (filter != null && !translator.supportsFilterClause()) {
            throw new IllegalArgumentException("Can't emulate filter clause for inverse distribution function [" + this.getName());
        }
        sqlAppender.appendSql(this.getName());
        sqlAppender.appendSql('(');
        if (!sqlAstArguments.isEmpty()) {
            ((SqlAstNode)sqlAstArguments.get(0)).accept(translator);
            for (int i = 1; i < sqlAstArguments.size(); ++i) {
                sqlAppender.append(',');
                ((SqlAstNode)sqlAstArguments.get(i)).accept(translator);
            }
        }
        sqlAppender.appendSql(')');
        if (withinGroup != null && !withinGroup.isEmpty()) {
            translator.getCurrentClauseStack().push(Clause.WITHIN_GROUP);
            sqlAppender.appendSql(" within group (order by ");
            withinGroup.get(0).accept(translator);
            for (int i = 1; i < withinGroup.size(); ++i) {
                sqlAppender.appendSql(',');
                withinGroup.get(i).accept(translator);
            }
            sqlAppender.appendSql(')');
            translator.getCurrentClauseStack().pop();
        }
        if (filter != null) {
            translator.getCurrentClauseStack().push(Clause.WHERE);
            sqlAppender.appendSql(" filter (where ");
            filter.accept(translator);
            sqlAppender.appendSql(')');
            translator.getCurrentClauseStack().pop();
        }
    }
    
    protected class SelfRenderingInverseDistributionFunction<T> extends SelfRenderingSqmOrderedSetAggregateFunction<T>
    {
        public SelfRenderingInverseDistributionFunction(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final SqmOrderByClause withinGroupClause, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
            super(InverseDistributionFunction.this, InverseDistributionFunction.this, arguments, filter, withinGroupClause, impliedResultType, InverseDistributionFunction.this.getArgumentsValidator(), InverseDistributionFunction.this.getReturnTypeResolver(), queryEngine.getCriteriaBuilder(), InverseDistributionFunction.this.getName());
            if (withinGroupClause == null) {
                throw new SemanticException("Inverse distribution function '" + this.getFunctionName() + "' must specify 'WITHIN GROUP'");
            }
        }
        
        @Override
        protected ReturnableType<?> determineResultType(final SqmToSqlAstConverter converter, final TypeConfiguration typeConfiguration) {
            return (ReturnableType)this.getWithinGroup().getSortSpecifications().get(0).getSortExpression().getExpressible().getSqmType();
        }
        
        @Override
        protected MappingModelExpressible<?> getMappingModelExpressible(final SqmToSqlAstConverter walker, final ReturnableType<?> resultType, final List<SqlAstNode> arguments) {
            MappingModelExpressible<?> mapping;
            if (resultType instanceof MappingModelExpressible) {
                mapping = (MappingModelExpressible)resultType;
            }
            else {
                final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression expression = this.getWithinGroup().getSortSpecifications().get(0).getSortExpression().accept((SemanticQueryWalker<ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression>)walker);
                final JdbcMappingContainer expressionType = expression.getExpressionType();
                if (expressionType instanceof BasicValuedMapping) {
                    return (BasicValuedMapping)expressionType;
                }
                try {
                    final MappingMetamodelImplementor mappingMetamodel = walker.getCreationContext().getSessionFactory().getRuntimeMetamodels().getMappingMetamodel();
                    final SqmExpressible<T> nodeType = this.getNodeType();
                    final FromClauseAccess fromClauseAccess = walker.getFromClauseAccess();
                    Objects.requireNonNull(fromClauseAccess);
                    return mappingMetamodel.resolveMappingExpressible(nodeType, fromClauseAccess::getTableGroup);
                }
                catch (final Exception e) {
                    return null;
                }
            }
            return mapping;
        }
    }
}
