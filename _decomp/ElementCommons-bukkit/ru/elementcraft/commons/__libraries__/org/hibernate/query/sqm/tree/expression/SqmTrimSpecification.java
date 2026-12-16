// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TrimSpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmNode;

public class SqmTrimSpecification extends AbstractSqmNode implements SqmTypedNode<Void>
{
    private final TrimSpec specification;
    
    public SqmTrimSpecification(final TrimSpec specification, final NodeBuilder nodeBuilder) {
        super(nodeBuilder);
        this.specification = specification;
    }
    
    @Override
    public SqmTrimSpecification copy(final SqmCopyContext context) {
        return this;
    }
    
    public TrimSpec getSpecification() {
        return this.specification;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitTrimSpecification(this);
    }
    
    @Override
    public String asLoggableText() {
        return this.specification.name();
    }
    
    @Override
    public SqmExpressible<Void> getNodeType() {
        return null;
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(this.specification);
    }
}
