// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node.types;

import net.luckperms.api.node.NodeBuilder;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.node.NodeType;
import net.luckperms.api.node.ScopedNode;

public interface MetaNode extends ScopedNode<MetaNode, Builder>
{
    default NodeType<MetaNode> getType() {
        return NodeType.META;
    }
    
    String getMetaKey();
    
    String getMetaValue();
    
    default Builder builder() {
        return LuckPermsProvider.get().getNodeBuilderRegistry().forMeta();
    }
    
    default Builder builder(final String key, final String value) {
        return builder().key(key).value(value);
    }
    
    public interface Builder extends NodeBuilder<MetaNode, Builder>
    {
        Builder key(final String p0);
        
        Builder value(final String p0);
    }
}
