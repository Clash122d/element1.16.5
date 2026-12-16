// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.listener;

import org.bukkit.event.player.PlayerQuitEvent;
import org.spigotmc.event.player.PlayerSpawnLocationEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerResourcePackStatusEvent;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelRunnerService;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class LevelRunnerListener implements Listener
{
    private LevelRunnerService levelRunnerService;
    
    private LevelRunnerListener() {
    }
    
    @EventHandler
    void onPlayerResourcePackStatus(final PlayerResourcePackStatusEvent event) {
        final Player player = event.getPlayer();
        final PlayerResourcePackStatusEvent.Status status = event.getStatus();
        this.levelRunnerService.handleResourcePackStatusChange(player, status);
    }
    
    @EventHandler
    void onPlayerSpawnLocation(final PlayerSpawnLocationEvent event) {
        final Player player = event.getPlayer();
        this.levelRunnerService.handlePlayerSpawn(player, event);
    }
    
    @EventHandler
    void onQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        this.levelRunnerService.handeQuit(player);
    }
}
