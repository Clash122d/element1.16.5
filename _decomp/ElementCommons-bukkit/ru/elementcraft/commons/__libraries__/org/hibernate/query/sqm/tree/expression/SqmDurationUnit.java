// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmNode;

public class SqmDurationUnit<T> extends AbstractSqmNode implements SqmTypedNode<T>
{
    private final TemporalUnit unit;
    private final ReturnableType<T> type;
    
    public SqmDurationUnit(final TemporalUnit unit, final ReturnableType<T> type, final NodeBuilder nodeBuilder) {
        super(nodeBuilder);
        this.type = type;
        this.unit = unit;
    }
    
    @Override
    public SqmDurationUnit<T> copy(final SqmCopyContext context) {
        return this;
    }
    
    public ReturnableType<T> getType() {
        return this.type;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitDurationUnit(this);
    }
    
    public TemporalUnit getUnit() {
        return this.unit;
    }
    
    @Override
    public SqmExpressible<T> getNodeType() {
        return this.type;
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(this.unit);
    }
}
