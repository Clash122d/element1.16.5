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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;

public class SqmToDuration<T> extends AbstractSqmExpression<T>
{
    private final SqmExpression<?> magnitude;
    private final SqmDurationUnit<?> unit;
    
    public SqmToDuration(final SqmExpression<?> magnitude, final SqmDurationUnit<?> unit, final ReturnableType<T> type, final NodeBuilder nodeBuilder) {
        super(type, nodeBuilder);
        this.magnitude = magnitude;
        this.unit = unit;
    }
    
    @Override
    public SqmToDuration<T> copy(final SqmCopyContext context) {
        final SqmToDuration<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmToDuration<T> expression = context.registerCopy(this, new SqmToDuration(this.magnitude.copy(context), this.unit.copy(context), (ReturnableType)this.getNodeType(), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    public SqmExpression<?> getMagnitude() {
        return this.magnitude;
    }
    
    public SqmDurationUnit<?> getUnit() {
        return this.unit;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitToDuration(this);
    }
    
    @Override
    public String asLoggableText() {
        return this.magnitude.asLoggableText() + " " + this.unit.getUnit();
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.magnitude.appendHqlString(sb);
        sb.append(' ');
        sb.append(this.unit.getUnit());
    }
}
