// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpluginstats.listeners;

import lombok.Generated;
import ru.elementcraft.elementpluginstats.PluginStatsType;
import java.util.concurrent.ForkJoinPool;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import ru.elementcraft.elementpluginstats.repository.StatisticsRepository;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final StatisticsRepository statisticsRepository;
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerJoinEvent(final PlayerJoinEvent e) {
        this.saveStatistics(e.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerQuitEvent(final PlayerQuitEvent e) {
        this.saveStatistics(e.getPlayer());
    }
    
    private void saveStatistics(final Player player) {
        ForkJoinPool.commonPool().execute(() -> {
            PluginStatsType.values();
            final PluginStatsType[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final PluginStatsType pluginStatsType = array[i];
                pluginStatsType.saveStatistics(this.statisticsRepository, player);
            }
        });
    }
    
    @Generated
    public PlayerListener(final StatisticsRepository statisticsRepository) {
        this.statisticsRepository = statisticsRepository;
    }
}
