// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.player.lookup;

import net.luckperms.api.event.util.Param;
import java.util.UUID;
import net.luckperms.api.event.type.ResultEvent;
import net.luckperms.api.event.LuckPermsEvent;

public interface UniqueIdLookupEvent extends LuckPermsEvent, ResultEvent<UUID>
{
    @Param(0)
    String getUsername();
    
    default void setUniqueId(final UUID uniqueId) {
        this.result().set(uniqueId);
    }
}
