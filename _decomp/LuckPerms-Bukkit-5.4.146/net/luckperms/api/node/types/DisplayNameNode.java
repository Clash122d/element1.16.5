// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node.types;

import net.luckperms.api.node.NodeBuilder;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.node.NodeType;
import net.luckperms.api.node.ScopedNode;

public interface DisplayNameNode extends ScopedNode<DisplayNameNode, Builder>
{
    default NodeType<DisplayNameNode> getType() {
        return NodeType.DISPLAY_NAME;
    }
    
    String getDisplayName();
    
    default Builder builder() {
        return LuckPermsProvider.get().getNodeBuilderRegistry().forDisplayName();
    }
    
    default Builder builder(final String displayName) {
        return builder().displayName(displayName);
    }
    
    public interface Builder extends NodeBuilder<DisplayNameNode, Builder>
    {
        Builder displayName(final String p0);
    }
}
