// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCoalesce;

public class SqmCoalesce<T> extends AbstractSqmExpression<T> implements JpaCoalesce<T>
{
    private final SqmFunctionDescriptor functionDescriptor;
    private final List<SqmExpression<? extends T>> arguments;
    
    public SqmCoalesce(final NodeBuilder nodeBuilder) {
        this(null, nodeBuilder);
    }
    
    public SqmCoalesce(final SqmExpressible<T> type, final NodeBuilder nodeBuilder) {
        super(type, nodeBuilder);
        this.functionDescriptor = nodeBuilder.getQueryEngine().getSqmFunctionRegistry().findFunctionDescriptor("coalesce");
        this.arguments = new ArrayList<SqmExpression<? extends T>>();
    }
    
    public SqmCoalesce(final SqmExpressible<T> type, final int numberOfArguments, final NodeBuilder nodeBuilder) {
        super(type, nodeBuilder);
        this.functionDescriptor = nodeBuilder.getQueryEngine().getSqmFunctionRegistry().findFunctionDescriptor("coalesce");
        this.arguments = new ArrayList<SqmExpression<? extends T>>(numberOfArguments);
    }
    
    @Override
    public SqmCoalesce<T> copy(final SqmCopyContext context) {
        final SqmCoalesce<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCoalesce<T> coalesce = context.registerCopy(this, new SqmCoalesce(this.getNodeType(), this.arguments.size(), this.nodeBuilder()));
        for (final SqmExpression<? extends T> argument : this.arguments) {
            coalesce.arguments.add(argument.copy(context));
        }
        this.copyTo(coalesce, context);
        return coalesce;
    }
    
    public SqmFunctionDescriptor getFunctionDescriptor() {
        return this.functionDescriptor;
    }
    
    public void value(final SqmExpression<? extends T> expression) {
        this.arguments.add(expression);
    }
    
    public List<SqmExpression<? extends T>> getArguments() {
        return this.arguments;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitCoalesce(this);
    }
    
    @Override
    public String asLoggableText() {
        return "coalesce(...)";
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append("coalesce(");
        this.arguments.get(0).appendHqlString(sb);
        for (int i = 1; i < this.arguments.size(); ++i) {
            sb.append(", ");
            this.arguments.get(i).appendHqlString(sb);
        }
        sb.append(')');
    }
    
    @Override
    public SqmCoalesce<T> value(final T value) {
        this.value(this.nodeBuilder().value(value, this.firstOrNull()));
        return this;
    }
    
    private SqmExpression<T> firstOrNull() {
        if (CollectionHelper.isEmpty(this.arguments)) {
            return null;
        }
        return (SqmExpression)this.arguments.get(0);
    }
    
    @Override
    public SqmCoalesce<T> value(final Expression<? extends T> value) {
        this.value((SqmExpression)value);
        return this;
    }
    
    @Override
    public SqmCoalesce<T> value(final JpaExpression<? extends T> value) {
        this.value((SqmExpression)value);
        return this;
    }
    
    @Override
    public SqmCoalesce<T> values(final T... values) {
        final SqmExpression<T> firstOrNull = this.firstOrNull();
        for (final T value : values) {
            this.value(this.nodeBuilder().value(value, (SqmExpression<? extends T>)firstOrNull));
        }
        return this;
    }
}
