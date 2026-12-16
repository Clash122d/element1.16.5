// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;

public class SqmEvery<T> extends AbstractSqmExpression<T>
{
    private final SqmSubQuery<T> subquery;
    
    public SqmEvery(final SqmSubQuery<T> subquery, final NodeBuilder criteriaBuilder) {
        super(subquery.getNodeType(), criteriaBuilder);
        this.subquery = subquery;
    }
    
    @Override
    public SqmExpressible<T> getNodeType() {
        return this.subquery.getNodeType();
    }
    
    @Override
    public Integer getTupleLength() {
        return this.subquery.getTupleLength();
    }
    
    @Override
    public SqmEvery<T> copy(final SqmCopyContext context) {
        final SqmEvery<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmEvery<T> expression = context.registerCopy(this, new SqmEvery((SqmSubQuery<Object>)this.subquery.copy(context), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    public SqmSubQuery<T> getSubquery() {
        return this.subquery;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitEvery(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append("all ");
        this.subquery.appendHqlString(sb);
    }
}
