// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.listeners;

import lombok.Generated;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import ru.elementcraft.elementtitles.database.StorageExecutions;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final StorageExecutions storageExecutions;
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerQuit(final PlayerQuitEvent event) {
        this.storageExecutions.invalidate(event.getPlayer().getName());
    }
    
    @Generated
    public PlayerListener(final StorageExecutions storageExecutions) {
        this.storageExecutions = storageExecutions;
    }
}
