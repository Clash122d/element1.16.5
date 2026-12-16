// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node.types;

import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.node.NodeType;

public interface SuffixNode extends ChatMetaNode<SuffixNode, Builder>
{
    default NodeType<SuffixNode> getType() {
        return NodeType.SUFFIX;
    }
    
    default Builder builder() {
        return LuckPermsProvider.get().getNodeBuilderRegistry().forSuffix();
    }
    
    default Builder builder(final String suffix, final int priority) {
        return ((ChatMetaNode.Builder<N, Builder>)builder().suffix(suffix)).priority(priority);
    }
    
    public interface Builder extends ChatMetaNode.Builder<SuffixNode, Builder>
    {
        Builder suffix(final String p0);
    }
}
