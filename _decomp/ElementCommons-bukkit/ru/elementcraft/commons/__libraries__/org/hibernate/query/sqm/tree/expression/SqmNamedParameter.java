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

public class SqmNamedParameter<T> extends AbstractSqmParameter<T>
{
    private final String name;
    
    public SqmNamedParameter(final String name, final boolean canBeMultiValued, final NodeBuilder nodeBuilder) {
        this(name, canBeMultiValued, null, nodeBuilder);
    }
    
    public SqmNamedParameter(final String name, final boolean canBeMultiValued, final SqmExpressible<T> inherentType, final NodeBuilder nodeBuilder) {
        super(canBeMultiValued, inherentType, nodeBuilder);
        this.name = name;
    }
    
    @Override
    public SqmNamedParameter<T> copy(final SqmCopyContext context) {
        final SqmNamedParameter<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmNamedParameter<T> expression = context.registerCopy(this, new SqmNamedParameter(this.name, this.allowMultiValuedBinding(), this.getNodeType(), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitNamedParameterExpression(this);
    }
    
    @Override
    public String asLoggableText() {
        return ":" + this.getName();
    }
    
    @Override
    public String toString() {
        return "SqmNamedParameter(" + this.getName();
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public SqmParameter<T> copy() {
        return new SqmNamedParameter(this.getName(), this.allowMultiValuedBinding(), this.getNodeType(), this.nodeBuilder());
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(':');
        sb.append(this.getName());
    }
    
    @Override
    public int compareTo(final SqmParameter anotherParameter) {
        return (anotherParameter instanceof SqmNamedParameter) ? this.getName().compareTo(((SqmNamedParameter)anotherParameter).getName()) : -1;
    }
}
