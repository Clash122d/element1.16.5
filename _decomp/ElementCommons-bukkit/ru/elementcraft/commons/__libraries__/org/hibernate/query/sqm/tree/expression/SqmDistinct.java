// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmNode;

public class SqmDistinct<T> extends AbstractSqmNode implements SqmTypedNode<T>
{
    private final SqmExpression<T> expression;
    
    public SqmDistinct(final SqmExpression<T> expression, final NodeBuilder builder) {
        super(builder);
        this.expression = expression;
    }
    
    @Override
    public SqmDistinct<T> copy(final SqmCopyContext context) {
        final SqmDistinct<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        return context.registerCopy(this, new SqmDistinct((SqmExpression<Object>)this.expression.copy(context), this.nodeBuilder()));
    }
    
    public SqmExpression<T> getExpression() {
        return this.expression;
    }
    
    @Override
    public SqmExpressible<T> getNodeType() {
        return this.expression.getNodeType();
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitDistinct(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append("distinct ");
        this.expression.appendHqlString(sb);
    }
}
