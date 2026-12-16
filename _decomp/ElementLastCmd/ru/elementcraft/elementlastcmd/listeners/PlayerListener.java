// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementlastcmd.listeners;

import lombok.Generated;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import ru.elementcraft.elementlastcmd.repository.entity.LastCommandEntity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementlastcmd.ElementLastCmd;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerJoinEvent;
import ru.elementcraft.elementlastcmd.repository.LastCommandRepository;
import ru.elementcraft.elementlastcmd.managers.LastCommandManager;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final LastCommandManager lastCommandManager;
    private final LastCommandRepository lastCommandRepository;
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerJoinEvent(final PlayerJoinEvent e) {
        final Player player = e.getPlayer();
        Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)ElementLastCmd.getInstance(), () -> {
            if (!(!player.isOnline())) {
                final LastCommandEntity lastCommandEntity = this.lastCommandRepository.getLastCommandByName(player.getName());
                this.lastCommandManager.executeGroupCommands(lastCommandEntity, player);
            }
        }, 20L);
    }
    
    @Generated
    public PlayerListener(final LastCommandManager lastCommandManager, final LastCommandRepository lastCommandRepository) {
        this.lastCommandManager = lastCommandManager;
        this.lastCommandRepository = lastCommandRepository;
    }
}
