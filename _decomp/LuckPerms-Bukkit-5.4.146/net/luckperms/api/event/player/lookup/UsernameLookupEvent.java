// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.player.lookup;

import net.luckperms.api.event.util.Param;
import java.util.UUID;
import net.luckperms.api.event.type.ResultEvent;
import net.luckperms.api.event.LuckPermsEvent;

public interface UsernameLookupEvent extends LuckPermsEvent, ResultEvent<String>
{
    @Param(0)
    UUID getUniqueId();
    
    default void setUsername(final String username) {
        this.result().set(username);
    }
}
