// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.event;

import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.user.User;
import net.william278.husksync.data.DataSnapshot;
import net.william278.husksync.HuskSync;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public class BukkitDataSaveEvent extends BukkitEvent implements DataSaveEvent, org.bukkit.event.Cancellable
{
    private static final HandlerList HANDLER_LIST;
    private final HuskSync plugin;
    private final DataSnapshot.Packed snapshot;
    private final User user;
    private boolean cancelled;
    
    protected BukkitDataSaveEvent(@NotNull final User user, @NotNull final DataSnapshot.Packed snapshot, @NotNull final HuskSync plugin) {
        this.cancelled = false;
        this.user = user;
        this.snapshot = snapshot;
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
    public User getUser() {
        return this.user;
    }
    
    @NotNull
    @Override
    public DataSnapshot.Packed getData() {
        return this.snapshot;
    }
    
    @NotNull
    @Override
    public HuskSync getPlugin() {
        return this.plugin;
    }
    
    @NotNull
    @Override
    public HandlerList getHandlers() {
        return BukkitDataSaveEvent.HANDLER_LIST;
    }
    
    public static HandlerList getHandlerList() {
        return BukkitDataSaveEvent.HANDLER_LIST;
    }
    
    static {
        HANDLER_LIST = new HandlerList();
    }
}
