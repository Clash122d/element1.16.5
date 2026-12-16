// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector.listeners;

import lombok.Generated;
import ru.boomearo.menuinv.api.session.InventorySession;
import ru.boomearo.menuinv.api.PluginPage;
import ru.boomearo.menuinv.api.Menu;
import ru.elementcraft.elementabilitycollector.menu.CollectorMenuPage;
import ru.elementcraft.elementabilitycollector.menu.CollectorInventorySession;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import ru.elementcraft.elementabilitycollector.repository.entity.CollectedSlotsEntity;
import java.util.UUID;
import ru.elementcraft.elementabilitycollector.repository.WrappedCache;
import org.bukkit.entity.Player;
import java.util.concurrent.ForkJoinPool;
import org.bukkit.event.player.PlayerJoinEvent;
import ru.elementcraft.elementabilitycollector.repository.CollectorRepository;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final CollectorRepository collectorRepository;
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerJoinEvent(final PlayerJoinEvent e) {
        final Player player = e.getPlayer();
        final WrappedCache<UUID, CollectedSlotsEntity> wrapper = this.collectorRepository.getCachedCollectedSlotsEntityByUUID(player.getUniqueId());
        ForkJoinPool.commonPool().execute(() -> wrapper.setData(this.collectorRepository.getByUUID(player.getUniqueId())));
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onPlayerCommandPreprocessEvent(final PlayerCommandPreprocessEvent e) {
        final String command = e.getMessage();
        final String[] args = command.split(" ");
        if (args.length == 2 && args[0].equalsIgnoreCase("/b") && args[1].equalsIgnoreCase("bind")) {
            final Player player = e.getPlayer();
            final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(player.getUniqueId());
            final WrappedCache<UUID, CollectedSlotsEntity> wrapper = this.collectorRepository.getCachedCollectedSlotsEntityByUUID(player.getUniqueId());
            final CollectorInventorySession collectorInventorySession = new CollectorInventorySession(bendingPlayer, wrapper);
            Menu.open((PluginPage)CollectorMenuPage.MAIN, player, (InventorySession)collectorInventorySession);
            e.setCancelled(true);
        }
    }
    
    @Generated
    public PlayerListener(final CollectorRepository collectorRepository) {
        this.collectorRepository = collectorRepository;
    }
}
