// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.group;

import net.luckperms.api.cacheddata.CachedDataManager;
import net.luckperms.api.event.util.Param;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.event.LuckPermsEvent;

public interface GroupDataRecalculateEvent extends LuckPermsEvent
{
    @Param(0)
    Group getGroup();
    
    @Param(1)
    CachedDataManager getData();
}
