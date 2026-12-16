// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node.types;

import net.luckperms.api.node.NodeBuilder;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.node.NodeType;
import net.luckperms.api.node.ScopedNode;

public interface WeightNode extends ScopedNode<WeightNode, Builder>
{
    default NodeType<WeightNode> getType() {
        return NodeType.WEIGHT;
    }
    
    int getWeight();
    
    default Builder builder() {
        return LuckPermsProvider.get().getNodeBuilderRegistry().forWeight();
    }
    
    default Builder builder(final int weight) {
        return builder().weight(weight);
    }
    
    public interface Builder extends NodeBuilder<WeightNode, Builder>
    {
        Builder weight(final int p0);
    }
}
