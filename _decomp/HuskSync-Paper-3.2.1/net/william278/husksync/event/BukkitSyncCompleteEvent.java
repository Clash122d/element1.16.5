// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.event;

import net.william278.husksync.HuskSync;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.user.OnlineUser;
import org.bukkit.event.HandlerList;

public class BukkitSyncCompleteEvent extends BukkitPlayerEvent implements SyncCompleteEvent
{
    private static final HandlerList HANDLER_LIST;
    
    protected BukkitSyncCompleteEvent(@NotNull final OnlineUser player, @NotNull final HuskSync plugin) {
        super(player);
    }
    
    @NotNull
    @Override
    public HandlerList getHandlers() {
        return BukkitSyncCompleteEvent.HANDLER_LIST;
    }
    
    public static HandlerList getHandlerList() {
        return BukkitSyncCompleteEvent.HANDLER_LIST;
    }
    
    static {
        HANDLER_LIST = new HandlerList();
    }
}
