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

public class SqmExtractUnit<T> extends AbstractSqmNode implements SqmTypedNode<T>
{
    private final TemporalUnit unit;
    private final ReturnableType<T> type;
    
    public SqmExtractUnit(final TemporalUnit unit, final ReturnableType<T> type, final NodeBuilder nodeBuilder) {
        super(nodeBuilder);
        this.unit = unit;
        this.type = type;
    }
    
    @Override
    public SqmExtractUnit<T> copy(final SqmCopyContext context) {
        return this;
    }
    
    public TemporalUnit getUnit() {
        return this.unit;
    }
    
    public ReturnableType<T> getType() {
        return this.type;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitExtractUnit(this);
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
