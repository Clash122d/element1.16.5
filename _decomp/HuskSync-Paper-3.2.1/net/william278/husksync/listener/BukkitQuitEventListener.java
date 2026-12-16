// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.listener;

import net.william278.husksync.HuskSync;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import net.william278.husksync.user.BukkitUser;
import org.bukkit.event.player.PlayerQuitEvent;
import net.william278.husksync.libraries.annotations.NotNull;
import org.bukkit.event.Listener;

public interface BukkitQuitEventListener extends Listener
{
    boolean handleEvent(@NotNull final EventListener.ListenerType p0, @NotNull final EventListener.Priority p1);
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    default void onPlayerQuitHighest(@NotNull final PlayerQuitEvent event) {
        if (this.handleEvent(EventListener.ListenerType.QUIT_LISTENER, EventListener.Priority.HIGHEST)) {
            this.handlePlayerQuit(BukkitUser.adapt(event.getPlayer(), this.getPlugin()));
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    default void onPlayerQuit(@NotNull final PlayerQuitEvent event) {
        if (this.handleEvent(EventListener.ListenerType.QUIT_LISTENER, EventListener.Priority.NORMAL)) {
            this.handlePlayerQuit(BukkitUser.adapt(event.getPlayer(), this.getPlugin()));
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    default void onPlayerQuitLowest(@NotNull final PlayerQuitEvent event) {
        if (this.handleEvent(EventListener.ListenerType.QUIT_LISTENER, EventListener.Priority.LOWEST)) {
            this.handlePlayerQuit(BukkitUser.adapt(event.getPlayer(), this.getPlugin()));
        }
    }
    
    void handlePlayerQuit(@NotNull final BukkitUser p0);
    
    @NotNull
    HuskSync getPlugin();
}
