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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public class SqmByUnit extends AbstractSqmExpression<Long>
{
    private final SqmDurationUnit<?> unit;
    private final SqmExpression<?> duration;
    
    public SqmByUnit(final SqmDurationUnit<?> unit, final SqmExpression<?> duration, final SqmExpressible longType, final NodeBuilder nodeBuilder) {
        super(longType, nodeBuilder);
        this.unit = unit;
        this.duration = duration;
    }
    
    @Override
    public SqmByUnit copy(final SqmCopyContext context) {
        final SqmByUnit existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmByUnit expression = context.registerCopy(this, new SqmByUnit(this.unit.copy(context), this.duration.copy(context), this.getNodeType(), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    public SqmDurationUnit<?> getUnit() {
        return this.unit;
    }
    
    public SqmExpression<?> getDuration() {
        return this.duration;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitByUnit(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.duration.appendHqlString(sb);
        sb.append(" by ");
        sb.append(this.unit.getUnit());
    }
}
