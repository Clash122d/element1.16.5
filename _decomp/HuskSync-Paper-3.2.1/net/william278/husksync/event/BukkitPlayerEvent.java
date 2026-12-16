// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.event;

import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.user.OnlineUser;
import org.bukkit.event.HandlerList;

public abstract class BukkitPlayerEvent extends BukkitEvent implements PlayerEvent
{
    private static final HandlerList HANDLER_LIST;
    protected final OnlineUser player;
    
    protected BukkitPlayerEvent(@NotNull final OnlineUser player) {
        this.player = player;
    }
    
    @NotNull
    @Override
    public OnlineUser getUser() {
        return this.player;
    }
    
    @NotNull
    @Override
    public HandlerList getHandlers() {
        return BukkitPlayerEvent.HANDLER_LIST;
    }
    
    public static HandlerList getHandlerList() {
        return BukkitPlayerEvent.HANDLER_LIST;
    }
    
    static {
        HANDLER_LIST = new HandlerList();
    }
}
