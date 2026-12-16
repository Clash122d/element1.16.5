// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.event;

import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.user.OnlineUser;
import net.william278.husksync.data.DataSnapshot;
import net.william278.husksync.HuskSync;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public class BukkitPreSyncEvent extends BukkitPlayerEvent implements PreSyncEvent, Cancellable
{
    private static final HandlerList HANDLER_LIST;
    private final HuskSync plugin;
    private final DataSnapshot.Packed data;
    private boolean cancelled;
    
    protected BukkitPreSyncEvent(@NotNull final OnlineUser player, @NotNull final DataSnapshot.Packed data, @NotNull final HuskSync plugin) {
        super(player);
        this.cancelled = false;
        this.data = data;
        this.plugin = plugin;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    @NotNull
    @Override
    public DataSnapshot.Packed getData() {
        return this.data;
    }
    
    @NotNull
    @Override
    public HuskSync getPlugin() {
        return this.plugin;
    }
    
    @NotNull
    @Override
    public HandlerList getHandlers() {
        return BukkitPreSyncEvent.HANDLER_LIST;
    }
    
    public static HandlerList getHandlerList() {
        return BukkitPreSyncEvent.HANDLER_LIST;
    }
    
    static {
        HANDLER_LIST = new HandlerList();
    }
}
