// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.player;

import net.luckperms.api.model.PlayerSaveResult;
import net.luckperms.api.event.util.Param;
import java.util.UUID;
import net.luckperms.api.event.LuckPermsEvent;

public interface PlayerDataSaveEvent extends LuckPermsEvent
{
    @Param(0)
    UUID getUniqueId();
    
    @Param(1)
    String getUsername();
    
    @Param(2)
    PlayerSaveResult getResult();
}
