// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.listener;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.PlayerDeathEvent;
import net.william278.husksync.libraries.annotations.NotNull;
import org.bukkit.event.Listener;

public interface BukkitDeathEventListener extends Listener
{
    boolean handleEvent(@NotNull final EventListener.ListenerType p0, @NotNull final EventListener.Priority p1);
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    default void onPlayerDeathHighest(@NotNull final PlayerDeathEvent event) {
        if (this.handleEvent(EventListener.ListenerType.DEATH_LISTENER, EventListener.Priority.HIGHEST)) {
            this.handlePlayerDeath(event);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    default void onPlayerDeath(@NotNull final PlayerDeathEvent event) {
        if (this.handleEvent(EventListener.ListenerType.DEATH_LISTENER, EventListener.Priority.NORMAL)) {
            this.handlePlayerDeath(event);
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    default void onPlayerDeathLowest(@NotNull final PlayerDeathEvent event) {
        if (this.handleEvent(EventListener.ListenerType.DEATH_LISTENER, EventListener.Priority.LOWEST)) {
            this.handlePlayerDeath(event);
        }
    }
    
    void handlePlayerDeath(@NotNull final PlayerDeathEvent p0);
}
