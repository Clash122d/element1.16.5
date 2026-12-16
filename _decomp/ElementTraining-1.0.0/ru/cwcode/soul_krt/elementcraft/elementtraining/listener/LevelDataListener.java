// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerQuitEvent;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelDataService;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class LevelDataListener implements Listener
{
    private LevelDataService levelDataService;
    
    @EventHandler
    void onQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        this.levelDataService.onQuit(player);
    }
}
