// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDistinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmOrderByClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmOrderedSetAggregateFunction;

public class SelfRenderingSqmOrderedSetAggregateFunction<T> extends SelfRenderingSqmAggregateFunction<T> implements SqmOrderedSetAggregateFunction<T>
{
    private final SqmOrderByClause withinGroup;
    
    @Deprecated(forRemoval = true)
    public SelfRenderingSqmOrderedSetAggregateFunction(final SqmFunctionDescriptor descriptor, final FunctionRenderingSupport renderingSupport, final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final SqmOrderByClause withinGroupClause, final ReturnableType<T> impliedResultType, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver, final NodeBuilder nodeBuilder, final String name) {
        super(descriptor, renderingSupport, arguments, filter, impliedResultType, argumentsValidator, returnTypeResolver, nodeBuilder, name);
        this.withinGroup = withinGroupClause;
    }
    
    public SelfRenderingSqmOrderedSetAggregateFunction(final SqmFunctionDescriptor descriptor, final FunctionRenderer renderer, final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final SqmOrderByClause withinGroupClause, final ReturnableType<T> impliedResultType, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver, final NodeBuilder nodeBuilder, final String name) {
        super(descriptor, renderer, arguments, filter, impliedResultType, argumentsValidator, returnTypeResolver, nodeBuilder, name);
        this.withinGroup = withinGroupClause;
    }
    
    @Override
    public SelfRenderingSqmOrderedSetAggregateFunction<T> copy(final SqmCopyContext context) {
        final SelfRenderingSqmOrderedSetAggregateFunction<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final List<SqmTypedNode<?>> arguments = new ArrayList<SqmTypedNode<?>>(this.getArguments().size());
        for (final SqmTypedNode<?> argument : this.getArguments()) {
            arguments.add(argument.copy(context));
        }
        final SelfRenderingSqmOrderedSetAggregateFunction<T> expression = context.registerCopy(this, new SelfRenderingSqmOrderedSetAggregateFunction(this.getFunctionDescriptor(), this.getFunctionRenderer(), arguments, (this.getFilter() == null) ? null : this.getFilter().copy(context), (this.withinGroup == null) ? null : this.withinGroup.copy(context), this.getImpliedResultType(), this.getArgumentsValidator(), this.getReturnTypeResolver(), this.nodeBuilder(), this.getFunctionName()));
        this.copyTo(expression, context);
        return expression;
    }
    
    @Override
    public ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression convertToSqlAst(final SqmToSqlAstConverter walker) {
        final ReturnableType<?> resultType = this.resolveResultType(walker);
        final List<SqlAstNode> arguments = this.resolveSqlAstArguments(this.getArguments(), walker);
        final ArgumentsValidator argumentsValidator = this.getArgumentsValidator();
        if (argumentsValidator != null) {
            argumentsValidator.validateSqlTypes(arguments, this.getFunctionName());
        }
        List<SortSpecification> withinGroup;
        if (this.withinGroup == null) {
            withinGroup = Collections.emptyList();
        }
        else {
            walker.getCurrentClauseStack().push(Clause.WITHIN_GROUP);
            try {
                final List<SqmSortSpecification> sortSpecifications = this.withinGroup.getSortSpecifications();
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
        return new SelfRenderingOrderedSetAggregateFunctionSqlAstExpression(this.getFunctionName(), this.getFunctionRenderer(), arguments, (this.getFilter() == null) ? null : walker.visitNestedTopLevelPredicate(this.getFilter()), withinGroup, resultType, this.getMappingModelExpressible(walker, resultType, arguments));
    }
    
    @Override
    public SqmOrderByClause getWithinGroup() {
        return this.withinGroup;
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        final List<? extends SqmTypedNode<?>> arguments = this.getArguments();
        sb.append(this.getFunctionName());
        sb.append('(');
        int i = 1;
        if (arguments.get(0) instanceof SqmDistinct) {
            ((SqmTypedNode)arguments.get(0)).appendHqlString(sb);
            if (arguments.size() > 1) {
                sb.append(' ');
                ((SqmTypedNode)arguments.get(1)).appendHqlString(sb);
                i = 2;
            }
        }
        while (i < arguments.size()) {
            sb.append(", ");
            ((SqmTypedNode)arguments.get(i)).appendHqlString(sb);
            ++i;
        }
        sb.append(')');
        if (this.withinGroup != null) {
            sb.append(" within group (order by ");
            final List<SqmSortSpecification> sortSpecifications = this.withinGroup.getSortSpecifications();
            sortSpecifications.get(0).appendHqlString(sb);
            for (int j = 1; j < sortSpecifications.size(); ++j) {
                sb.append(", ");
                sortSpecifications.get(j).appendHqlString(sb);
            }
            sb.append(')');
        }
        if (this.getFilter() != null) {
            sb.append(" filter (where ");
            this.getFilter().appendHqlString(sb);
            sb.append(')');
        }
    }
}
