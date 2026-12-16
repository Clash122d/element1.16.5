// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node.types;

import net.luckperms.api.node.NodeBuilder;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.node.NodeType;
import net.luckperms.api.node.ScopedNode;

public interface InheritanceNode extends ScopedNode<InheritanceNode, Builder>
{
    default NodeType<InheritanceNode> getType() {
        return NodeType.INHERITANCE;
    }
    
    String getGroupName();
    
    default Builder builder() {
        return LuckPermsProvider.get().getNodeBuilderRegistry().forInheritance();
    }
    
    default Builder builder(final String group) {
        return builder().group(group);
    }
    
    default Builder builder(final Group group) {
        return builder().group(group);
    }
    
    public interface Builder extends NodeBuilder<InheritanceNode, Builder>
    {
        Builder group(final String p0);
        
        Builder group(final Group p0);
    }
}
