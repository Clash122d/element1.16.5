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
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class SqmAliasedNodeRef extends AbstractSqmExpression<Integer>
{
    private final int position;
    private final NavigablePath navigablePath;
    
    public SqmAliasedNodeRef(final int position, final SqmExpressible<Integer> intType, final NodeBuilder criteriaBuilder) {
        super(intType, criteriaBuilder);
        this.position = position;
        this.navigablePath = null;
    }
    
    public SqmAliasedNodeRef(final int position, final NavigablePath navigablePath, final SqmExpressible<Integer> type, final NodeBuilder criteriaBuilder) {
        super(type, criteriaBuilder);
        this.position = position;
        this.navigablePath = navigablePath;
    }
    
    private SqmAliasedNodeRef(final SqmAliasedNodeRef original) {
        super(original.getNodeType(), original.nodeBuilder());
        this.position = original.position;
        this.navigablePath = original.navigablePath;
    }
    
    @Override
    public SqmAliasedNodeRef copy(final SqmCopyContext context) {
        final SqmAliasedNodeRef existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmAliasedNodeRef expression = context.registerCopy(this, new SqmAliasedNodeRef(this));
        this.copyTo(expression, context);
        return expression;
    }
    
    public int getPosition() {
        return this.position;
    }
    
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        if (this.navigablePath == null) {
            sb.append(this.position);
        }
        else {
            sb.append(this.navigablePath.getLocalName());
        }
    }
}
