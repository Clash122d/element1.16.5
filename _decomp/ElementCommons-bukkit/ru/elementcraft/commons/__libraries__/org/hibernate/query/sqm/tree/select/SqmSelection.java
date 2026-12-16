// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmNode;

public class SqmSelection<T> extends AbstractSqmNode implements SqmAliasedNode<T>
{
    private final SqmSelectableNode<T> selectableNode;
    private final String alias;
    
    public SqmSelection(final SqmSelectableNode<T> selectableNode, final NodeBuilder nodeBuilder) {
        super(nodeBuilder);
        assert selectableNode != null;
        this.selectableNode = selectableNode;
        this.alias = selectableNode.getAlias();
    }
    
    public SqmSelection(final SqmSelectableNode<T> selectableNode, final String alias, final NodeBuilder nodeBuilder) {
        super(nodeBuilder);
        assert selectableNode != null;
        (this.selectableNode = selectableNode).alias(this.alias = alias);
    }
    
    @Override
    public SqmSelection<T> copy(final SqmCopyContext context) {
        return new SqmSelection<T>(this.selectableNode.copy(context), this.alias, this.nodeBuilder());
    }
    
    @Override
    public SqmSelectableNode<T> getSelectableNode() {
        return this.selectableNode;
    }
    
    @Override
    public String getAlias() {
        return this.alias;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitSelection(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.selectableNode.appendHqlString(sb);
        if (this.alias != null) {
            sb.append(" as ").append(this.alias);
        }
    }
}
