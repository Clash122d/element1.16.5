// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.listeners;

import lombok.Generated;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import me.realized.duels.repository.entites.DuelEntity;
import java.util.UUID;
import me.realized.duels.repository.WrappedCache;
import org.bukkit.entity.Player;
import java.util.concurrent.ForkJoinPool;
import org.bukkit.event.player.PlayerJoinEvent;
import me.realized.duels.repository.DuelsRepository;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final DuelsRepository collectorRepository;
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerJoinEvent(final PlayerJoinEvent e) {
        final Player player = e.getPlayer();
        final WrappedCache<UUID, DuelEntity> wrapper = this.collectorRepository.getCachedDuelEntityByUUID(player.getUniqueId());
        ForkJoinPool.commonPool().execute(() -> wrapper.setData(this.collectorRepository.getByUUID(player.getUniqueId())));
    }
    
    @Generated
    public PlayerListener(final DuelsRepository collectorRepository) {
        this.collectorRepository = collectorRepository;
    }
}
