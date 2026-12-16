// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.listener;

import net.william278.husksync.HuskSync;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import net.william278.husksync.user.BukkitUser;
import org.bukkit.event.player.PlayerJoinEvent;
import net.william278.husksync.libraries.annotations.NotNull;
import org.bukkit.event.Listener;

public interface BukkitJoinEventListener extends Listener
{
    boolean handleEvent(@NotNull final EventListener.ListenerType p0, @NotNull final EventListener.Priority p1);
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    default void onPlayerJoinHighest(@NotNull final PlayerJoinEvent event) {
        if (this.handleEvent(EventListener.ListenerType.JOIN_LISTENER, EventListener.Priority.HIGHEST)) {
            this.handlePlayerJoin(BukkitUser.adapt(event.getPlayer(), this.getPlugin()));
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    default void onPlayerJoin(@NotNull final PlayerJoinEvent event) {
        if (this.handleEvent(EventListener.ListenerType.JOIN_LISTENER, EventListener.Priority.NORMAL)) {
            this.handlePlayerJoin(BukkitUser.adapt(event.getPlayer(), this.getPlugin()));
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    default void onPlayerJoinLowest(@NotNull final PlayerJoinEvent event) {
        if (this.handleEvent(EventListener.ListenerType.JOIN_LISTENER, EventListener.Priority.LOWEST)) {
            this.handlePlayerJoin(BukkitUser.adapt(event.getPlayer(), this.getPlugin()));
        }
    }
    
    void handlePlayerJoin(@NotNull final BukkitUser p0);
    
    @NotNull
    HuskSync getPlugin();
}
