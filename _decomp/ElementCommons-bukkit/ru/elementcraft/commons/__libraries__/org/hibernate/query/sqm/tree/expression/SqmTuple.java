// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCompoundSelection;

public class SqmTuple<T> extends AbstractSqmExpression<T> implements JpaCompoundSelection<T>
{
    private final List<SqmExpression<?>> groupedExpressions;
    
    public SqmTuple(final NodeBuilder nodeBuilder, final SqmExpression<?>... groupedExpressions) {
        this(Arrays.asList(groupedExpressions), nodeBuilder);
    }
    
    public SqmTuple(final NodeBuilder nodeBuilder, final SqmExpressible<T> type, final SqmExpression<?>... groupedExpressions) {
        this(Arrays.asList(groupedExpressions), type, nodeBuilder);
    }
    
    public SqmTuple(final List<SqmExpression<?>> groupedExpressions, final NodeBuilder nodeBuilder) {
        this(groupedExpressions, null, nodeBuilder);
    }
    
    public SqmTuple(final List<SqmExpression<?>> groupedExpressions, final SqmExpressible<T> type, final NodeBuilder nodeBuilder) {
        super(type, nodeBuilder);
        if (groupedExpressions.isEmpty()) {
            throw new SemanticException("Tuple constructor must have at least one element");
        }
        this.groupedExpressions = groupedExpressions;
        if (type == null) {
            this.setExpressibleType(nodeBuilder.getTypeConfiguration().resolveTupleType(groupedExpressions));
        }
    }
    
    @Override
    public SqmTuple<T> copy(final SqmCopyContext context) {
        final SqmTuple<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final List<SqmExpression<?>> groupedExpressions = new ArrayList<SqmExpression<?>>(this.groupedExpressions.size());
        for (final SqmExpression<?> groupedExpression : this.groupedExpressions) {
            groupedExpressions.add(groupedExpression.copy(context));
        }
        final SqmTuple<T> expression = context.registerCopy(this, new SqmTuple(groupedExpressions, this.getNodeType(), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    public List<SqmExpression<?>> getGroupedExpressions() {
        return this.groupedExpressions;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitTuple(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append('(');
        this.groupedExpressions.get(0).appendHqlString(sb);
        for (int i = 1; i < this.groupedExpressions.size(); ++i) {
            sb.append(", ");
            this.groupedExpressions.get(i).appendHqlString(sb);
        }
        sb.append(')');
    }
    
    @Override
    public String asLoggableText() {
        return this.toString();
    }
    
    @Override
    public boolean isCompoundSelection() {
        return true;
    }
    
    @Override
    public List<? extends JpaSelection<?>> getSelectionItems() {
        return this.getGroupedExpressions();
    }
    
    @Override
    public Integer getTupleLength() {
        return this.groupedExpressions.size();
    }
}
