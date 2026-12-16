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

public class SqmPositionalParameter<T> extends AbstractSqmParameter<T>
{
    private final int position;
    
    public SqmPositionalParameter(final int position, final boolean canBeMultiValued, final NodeBuilder nodeBuilder) {
        this(position, canBeMultiValued, null, nodeBuilder);
    }
    
    public SqmPositionalParameter(final int position, final boolean canBeMultiValued, final SqmExpressible<T> expressibleType, final NodeBuilder nodeBuilder) {
        super(canBeMultiValued, expressibleType, nodeBuilder);
        this.position = position;
    }
    
    @Override
    public SqmPositionalParameter<T> copy(final SqmCopyContext context) {
        final SqmPositionalParameter<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmPositionalParameter<T> expression = context.registerCopy(this, new SqmPositionalParameter(this.position, this.allowMultiValuedBinding(), this.getNodeType(), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    @Override
    public Integer getPosition() {
        return this.position;
    }
    
    @Override
    public SqmParameter<T> copy() {
        return new SqmPositionalParameter(this.getPosition(), this.allowMultiValuedBinding(), this.getNodeType(), this.nodeBuilder());
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitPositionalParameterExpression(this);
    }
    
    @Override
    public String toString() {
        return "SqmPositionalParameter(" + this.getPosition();
    }
    
    @Override
    public String asLoggableText() {
        return "?" + this.getPosition();
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append('?');
        sb.append(this.getPosition());
    }
    
    @Override
    public int compareTo(final SqmParameter anotherParameter) {
        return (anotherParameter instanceof SqmPositionalParameter) ? this.getPosition().compareTo(((SqmPositionalParameter)anotherParameter).getPosition()) : 1;
    }
}
