// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.event;

import net.william278.husksync.user.User;
import net.william278.husksync.data.DataSnapshot;
import net.william278.husksync.user.OnlineUser;
import org.bukkit.Bukkit;
import net.william278.husksync.libraries.annotations.NotNull;

public interface BukkitEventDispatcher extends EventDispatcher
{
    default <T extends Event> boolean fireIsCancelled(@NotNull final T event) {
        Bukkit.getPluginManager().callEvent((org.bukkit.event.Event)event);
        if (event instanceof final Cancellable cancellable) {
            if (cancellable.isCancelled()) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    default PreSyncEvent getPreSyncEvent(@NotNull final OnlineUser user, @NotNull final DataSnapshot.Packed data) {
        return new BukkitPreSyncEvent(user, data, this.getPlugin());
    }
    
    @NotNull
    default DataSaveEvent getDataSaveEvent(@NotNull final User user, @NotNull final DataSnapshot.Packed data) {
        return new BukkitDataSaveEvent(user, data, this.getPlugin());
    }
    
    @NotNull
    default SyncCompleteEvent getSyncCompleteEvent(@NotNull final OnlineUser user) {
        return new BukkitSyncCompleteEvent(user, this.getPlugin());
    }
}
