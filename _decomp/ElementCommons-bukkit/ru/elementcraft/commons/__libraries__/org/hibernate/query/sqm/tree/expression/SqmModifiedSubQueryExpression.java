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

public class SqmModifiedSubQueryExpression<T> extends AbstractSqmExpression<T>
{
    private final SqmSubQuery<T> subQuery;
    private final Modifier modifier;
    
    public SqmModifiedSubQueryExpression(final SqmSubQuery<T> subquery, final Modifier modifier, final NodeBuilder builder) {
        this(subquery, modifier, subquery.getNodeType(), builder);
    }
    
    public SqmModifiedSubQueryExpression(final SqmSubQuery<T> subQuery, final Modifier modifier, final SqmExpressible<T> resultType, final NodeBuilder builder) {
        super(resultType, builder);
        this.subQuery = subQuery;
        this.modifier = modifier;
    }
    
    @Override
    public SqmModifiedSubQueryExpression<T> copy(final SqmCopyContext context) {
        final SqmModifiedSubQueryExpression<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmModifiedSubQueryExpression<T> expression = context.registerCopy(this, new SqmModifiedSubQueryExpression((SqmSubQuery<Object>)this.subQuery.copy(context), this.modifier, this.getNodeType(), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    public Modifier getModifier() {
        return this.modifier;
    }
    
    public SqmSubQuery<T> getSubQuery() {
        return this.subQuery;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitModifiedSubQueryExpression(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(this.modifier);
        sb.append(" (");
        this.subQuery.appendHqlString(sb);
        sb.append(')');
    }
    
    public enum Modifier
    {
        ALL, 
        ANY, 
        SOME;
    }
}
