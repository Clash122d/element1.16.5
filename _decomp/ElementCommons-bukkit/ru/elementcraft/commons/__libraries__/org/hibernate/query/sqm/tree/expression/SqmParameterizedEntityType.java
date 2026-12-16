// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;

public class SqmParameterizedEntityType<T> extends AbstractSqmExpression<T> implements SqmSelectableNode<T>
{
    private final SqmParameter<T> discriminatorSource;
    
    public SqmExpression getDiscriminatorSource() {
        return this.discriminatorSource;
    }
    
    public SqmParameterizedEntityType(final SqmParameter<T> parameterExpression, final NodeBuilder nodeBuilder) {
        super(SqmExpressionHelper.toSqmType((BindableType<? super T>)parameterExpression.getAnticipatedType(), nodeBuilder), nodeBuilder);
        this.discriminatorSource = parameterExpression;
    }
    
    @Override
    public SqmParameterizedEntityType<T> copy(final SqmCopyContext context) {
        final SqmParameterizedEntityType<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmParameterizedEntityType<T> expression = context.registerCopy(this, new SqmParameterizedEntityType((SqmParameter<Object>)this.discriminatorSource.copy(context), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    public void internalApplyInferableType(final SqmExpressible<?> type) {
        this.setExpressibleType(type);
        this.discriminatorSource.applyInferableType(type);
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitParameterizedEntityTypeExpression(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append("type(");
        this.discriminatorSource.appendHqlString(sb);
        sb.append(')');
    }
}
