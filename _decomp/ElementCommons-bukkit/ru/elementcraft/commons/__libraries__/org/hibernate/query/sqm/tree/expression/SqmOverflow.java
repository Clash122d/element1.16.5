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

public class SqmOverflow<T> extends AbstractSqmExpression<T>
{
    private final SqmExpression<T> separatorExpression;
    private final SqmExpression<T> fillerExpression;
    private final boolean withCount;
    
    public SqmOverflow(final SqmExpression<T> separatorExpression, final SqmExpression<T> fillerExpression, final boolean withCount) {
        super(separatorExpression.getNodeType(), separatorExpression.nodeBuilder());
        this.separatorExpression = separatorExpression;
        this.fillerExpression = fillerExpression;
        this.withCount = withCount;
    }
    
    @Override
    public SqmOverflow<T> copy(final SqmCopyContext context) {
        final SqmOverflow<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmOverflow<T> expression = context.registerCopy(this, new SqmOverflow((SqmExpression<Object>)this.separatorExpression.copy(context), (SqmExpression<Object>)((this.fillerExpression == null) ? null : this.fillerExpression.copy(context)), this.withCount));
        this.copyTo(expression, context);
        return expression;
    }
    
    public SqmExpression<T> getSeparatorExpression() {
        return this.separatorExpression;
    }
    
    public SqmExpression<T> getFillerExpression() {
        return this.fillerExpression;
    }
    
    public boolean isWithCount() {
        return this.withCount;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitOverflow(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.separatorExpression.appendHqlString(sb);
        sb.append(" on overflow ");
        if (this.fillerExpression == null) {
            sb.append("error");
        }
        else {
            sb.append("truncate ");
            this.fillerExpression.appendHqlString(sb);
            if (this.withCount) {
                sb.append(" with count");
            }
            else {
                sb.append(" without count");
            }
        }
    }
}
