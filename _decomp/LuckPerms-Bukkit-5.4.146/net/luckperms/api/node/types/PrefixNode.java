// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node.types;

import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.node.NodeType;

public interface PrefixNode extends ChatMetaNode<PrefixNode, Builder>
{
    default NodeType<PrefixNode> getType() {
        return NodeType.PREFIX;
    }
    
    default Builder builder() {
        return LuckPermsProvider.get().getNodeBuilderRegistry().forPrefix();
    }
    
    default Builder builder(final String prefix, final int priority) {
        return ((ChatMetaNode.Builder<N, Builder>)builder().prefix(prefix)).priority(priority);
    }
    
    public interface Builder extends ChatMetaNode.Builder<PrefixNode, Builder>
    {
        Builder prefix(final String p0);
    }
}
