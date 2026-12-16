// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node.types;

import net.luckperms.api.node.NodeBuilder;
import net.luckperms.api.LuckPermsProvider;
import java.util.OptionalInt;
import net.luckperms.api.node.NodeType;
import net.luckperms.api.node.ScopedNode;

public interface PermissionNode extends ScopedNode<PermissionNode, Builder>
{
    default NodeType<PermissionNode> getType() {
        return NodeType.PERMISSION;
    }
    
    String getPermission();
    
    boolean isWildcard();
    
    OptionalInt getWildcardLevel();
    
    default Builder builder() {
        return LuckPermsProvider.get().getNodeBuilderRegistry().forPermission();
    }
    
    default Builder builder(final String permission) {
        return builder().permission(permission);
    }
    
    public interface Builder extends NodeBuilder<PermissionNode, Builder>
    {
        Builder permission(final String p0);
    }
}
