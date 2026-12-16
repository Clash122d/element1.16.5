// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public class AsWrapperSqmExpression<T> extends AbstractSqmExpression<T>
{
    private final SqmExpression<?> expression;
    
    AsWrapperSqmExpression(final SqmExpressible<T> type, final SqmExpression<?> expression) {
        super(type, expression.nodeBuilder());
        this.expression = expression;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitAsWrapperExpression(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append("wrap(");
        this.expression.appendHqlString(sb);
        sb.append(" as ");
        sb.append(this.getNodeType().getReturnedClassName());
        sb.append(")");
    }
    
    @Override
    public <X> SqmExpression<X> as(final Class<X> type) {
        return this.expression.as(type);
    }
    
    @Override
    public SqmExpression<T> copy(final SqmCopyContext context) {
        return new AsWrapperSqmExpression(this.getExpressible(), this.expression.copy(context));
    }
    
    public SqmExpression<?> getExpression() {
        return this.expression;
    }
    
    @Override
    public BasicType<T> getNodeType() {
        return (BasicType)super.getNodeType();
    }
}
