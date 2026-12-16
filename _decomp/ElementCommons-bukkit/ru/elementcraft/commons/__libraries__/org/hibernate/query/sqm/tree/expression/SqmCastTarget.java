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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmNode;

public class SqmCastTarget<T> extends AbstractSqmNode implements SqmTypedNode<T>
{
    private final ReturnableType<T> type;
    private final Long length;
    private final Integer precision;
    private final Integer scale;
    
    public Long getLength() {
        return this.length;
    }
    
    public Integer getPrecision() {
        return this.precision;
    }
    
    public Integer getScale() {
        return this.scale;
    }
    
    public SqmCastTarget(final ReturnableType<T> type, final NodeBuilder nodeBuilder) {
        this(type, null, nodeBuilder);
    }
    
    public SqmCastTarget(final ReturnableType<T> type, final Long length, final NodeBuilder nodeBuilder) {
        this(type, length, null, null, nodeBuilder);
    }
    
    public SqmCastTarget(final ReturnableType<T> type, final Integer precision, final Integer scale, final NodeBuilder nodeBuilder) {
        this(type, null, precision, scale, nodeBuilder);
    }
    
    public SqmCastTarget(final ReturnableType<T> type, final Long length, final Integer precision, final Integer scale, final NodeBuilder nodeBuilder) {
        super(nodeBuilder);
        this.type = type;
        this.length = length;
        this.precision = precision;
        this.scale = scale;
    }
    
    @Override
    public SqmCastTarget<T> copy(final SqmCopyContext context) {
        return this;
    }
    
    public ReturnableType<T> getType() {
        return this.type;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitCastTarget(this);
    }
    
    @Override
    public SqmExpressible<T> getNodeType() {
        return this.type;
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(this.type.getTypeName());
        if (this.length != null) {
            sb.append('(');
            sb.append(this.length);
            sb.append(')');
        }
        else if (this.precision != null) {
            sb.append('(');
            sb.append(this.precision);
            if (this.scale != null) {
                sb.append(", ");
                sb.append(this.scale);
            }
            sb.append(')');
        }
    }
}
