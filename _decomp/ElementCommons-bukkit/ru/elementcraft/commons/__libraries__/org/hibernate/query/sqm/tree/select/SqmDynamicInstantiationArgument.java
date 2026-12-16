// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;

public class SqmDynamicInstantiationArgument<T> implements SqmAliasedNode<T>
{
    private final SqmSelectableNode<T> selectableNode;
    private final String alias;
    private final NodeBuilder nodeBuilder;
    
    public SqmDynamicInstantiationArgument(final SqmSelectableNode<T> selectableNode, final String alias, final NodeBuilder nodeBuilder) {
        this.selectableNode = selectableNode;
        this.alias = alias;
        this.nodeBuilder = nodeBuilder;
    }
    
    @Override
    public SqmDynamicInstantiationArgument<T> copy(final SqmCopyContext context) {
        return new SqmDynamicInstantiationArgument<T>(this.selectableNode.copy(context), this.alias, this.nodeBuilder);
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
    public NodeBuilder nodeBuilder() {
        return this.nodeBuilder;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return this.selectableNode.accept(walker);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.selectableNode.appendHqlString(sb);
        if (this.alias != null) {
            sb.append(" as ").append(this.alias);
        }
    }
}
