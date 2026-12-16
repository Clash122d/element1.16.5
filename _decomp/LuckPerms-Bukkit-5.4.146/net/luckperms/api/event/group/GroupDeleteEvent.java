// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.group;

import net.luckperms.api.event.cause.DeletionCause;
import net.luckperms.api.node.Node;
import java.util.Set;
import net.luckperms.api.event.util.Param;
import net.luckperms.api.event.LuckPermsEvent;

public interface GroupDeleteEvent extends LuckPermsEvent
{
    @Param(0)
    String getGroupName();
    
    @Param(1)
    Set<Node> getExistingData();
    
    @Param(2)
    DeletionCause getCause();
}
