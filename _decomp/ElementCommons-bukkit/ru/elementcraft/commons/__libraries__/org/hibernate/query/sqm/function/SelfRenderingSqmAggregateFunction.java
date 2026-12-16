// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDistinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAggregateFunction;

public class SelfRenderingSqmAggregateFunction<T> extends SelfRenderingSqmFunction<T> implements SqmAggregateFunction<T>
{
    private final SqmPredicate filter;
    
    @Deprecated(forRemoval = true)
    public SelfRenderingSqmAggregateFunction(final SqmFunctionDescriptor descriptor, final FunctionRenderingSupport renderingSupport, final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final ReturnableType<T> impliedResultType, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver, final NodeBuilder nodeBuilder, final String name) {
        super(descriptor, renderingSupport, arguments, impliedResultType, argumentsValidator, returnTypeResolver, nodeBuilder, name);
        this.filter = filter;
    }
    
    public SelfRenderingSqmAggregateFunction(final SqmFunctionDescriptor descriptor, final FunctionRenderer renderer, final List<? extends SqmTypedNode<?>> arguments, final SqmPredicate filter, final ReturnableType<T> impliedResultType, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver, final NodeBuilder nodeBuilder, final String name) {
        super(descriptor, renderer, arguments, impliedResultType, argumentsValidator, returnTypeResolver, nodeBuilder, name);
        this.filter = filter;
    }
    
    @Override
    public SelfRenderingSqmAggregateFunction<T> copy(final SqmCopyContext context) {
        final SelfRenderingSqmAggregateFunction<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final List<SqmTypedNode<?>> arguments = new ArrayList<SqmTypedNode<?>>(this.getArguments().size());
        for (final SqmTypedNode<?> argument : this.getArguments()) {
            arguments.add(argument.copy(context));
        }
        final SelfRenderingSqmAggregateFunction<T> expression = context.registerCopy(this, new SelfRenderingSqmAggregateFunction(this.getFunctionDescriptor(), this.getFunctionRenderer(), arguments, (this.filter == null) ? null : this.filter.copy(context), this.getImpliedResultType(), this.getArgumentsValidator(), this.getReturnTypeResolver(), this.nodeBuilder(), this.getFunctionName()));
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
        return new SelfRenderingAggregateFunctionSqlAstExpression(this.getFunctionName(), this.getFunctionRenderer(), arguments, (this.filter == null) ? null : walker.visitNestedTopLevelPredicate(this.filter), resultType, this.getMappingModelExpressible(walker, resultType, arguments));
    }
    
    @Override
    public SqmPredicate getFilter() {
        return this.filter;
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
        if (this.filter != null) {
            sb.append(" filter (where ");
            this.filter.appendHqlString(sb);
            sb.append(')');
        }
    }
}
