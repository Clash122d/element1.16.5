// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmAggregateFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingFunctionSqlAstExpression;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Over;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingOrderedSetAggregateFunctionSqlAstExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import java.util.ArrayList;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmOrderedSetAggregateFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmOrderByClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeReference;

public class HypotheticalSetWindowEmulation extends HypotheticalSetFunction
{
    public HypotheticalSetWindowEmulation(final String name, final BasicTypeReference<?> returnType, final TypeConfiguration typeConfiguration) {
        super(name, returnType, typeConfiguration);
    }
    
    @Override
    public <T> SelfRenderingSqmOrderedSetAggregateFunction<T> generateSqmOrderedSetAggregateFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final SqmOrderByClause withinGroupClause, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        return new SelfRenderingSqmOrderedSetAggregateFunction<T>(this, this, arguments, filter, withinGroupClause, impliedResultType, this.getArgumentsValidator(), this.getReturnTypeResolver(), queryEngine.getCriteriaBuilder(), this.getName()) {
            @Override
            public ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression convertToSqlAst(final SqmToSqlAstConverter walker) {
                final Clause currentClause = walker.getCurrentClauseStack().getCurrent();
                if (currentClause == Clause.OVER) {
                    return super.convertToSqlAst(walker);
                }
                if (currentClause != Clause.SELECT) {
                    throw new IllegalArgumentException("Can't emulate [" + HypotheticalSetWindowEmulation.this.getName() + "] in clause " + currentClause + ". Only the SELECT clause is supported");
                }
                final ReturnableType<?> resultType = this.resolveResultType(walker);
                final List<SqlAstNode> arguments = this.resolveSqlAstArguments(this.getArguments(), walker);
                final ArgumentsValidator argumentsValidator = this.getArgumentsValidator();
                if (argumentsValidator != null) {
                    argumentsValidator.validateSqlTypes(arguments, this.getFunctionName());
                }
                List<SortSpecification> withinGroup;
                if (this.getWithinGroup() == null) {
                    withinGroup = Collections.emptyList();
                }
                else {
                    walker.getCurrentClauseStack().push(Clause.ORDER);
                    try {
                        final List<SqmSortSpecification> sortSpecifications = this.getWithinGroup().getSortSpecifications();
                        withinGroup = new ArrayList<SortSpecification>(sortSpecifications.size());
                        for (final SqmSortSpecification sortSpecification : sortSpecifications) {
                            final SortSpecification specification = ((SemanticQueryWalker<SortSpecification>)walker).visitSortSpecification(sortSpecification);
                            if (specification != null) {
                                withinGroup.add(specification);
                            }
                        }
                    }
                    finally {
                        walker.getCurrentClauseStack().pop();
                    }
                }
                final SelfRenderingFunctionSqlAstExpression function = new SelfRenderingOrderedSetAggregateFunctionSqlAstExpression(this.getFunctionName(), this.getFunctionRenderer(), Collections.emptyList(), (this.getFilter() == null) ? null : this.getFilter().accept((SemanticQueryWalker<Predicate>)walker), Collections.emptyList(), resultType, this.getMappingModelExpressible(walker, resultType, arguments));
                final Over<Object> windowFunction = new Over<Object>(function, new ArrayList<ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression>(), withinGroup);
                walker.registerQueryTransformer(new AggregateWindowEmulationQueryTransformer(windowFunction, withinGroup, arguments));
                return windowFunction;
            }
        };
    }
}
