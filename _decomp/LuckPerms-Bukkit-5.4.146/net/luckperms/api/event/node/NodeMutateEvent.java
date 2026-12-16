// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.node;

import net.luckperms.api.model.group.Group;
import net.luckperms.api.model.user.User;
import net.luckperms.api.node.Node;
import java.util.Set;
import net.luckperms.api.model.data.DataType;
import net.luckperms.api.event.util.Param;
import net.luckperms.api.model.PermissionHolder;
import net.luckperms.api.event.LuckPermsEvent;

public interface NodeMutateEvent extends LuckPermsEvent
{
    @Param(0)
    PermissionHolder getTarget();
    
    @Param(1)
    DataType getDataType();
    
    Set<Node> getDataBefore();
    
    @Param(2)
    Set<Node> getDataAfter();
    
    default boolean isUser() {
        return this.getTarget() instanceof User;
    }
    
    default boolean isGroup() {
        return this.getTarget() instanceof Group;
    }
}
