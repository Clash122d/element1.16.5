// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.listener;

import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.nms.common.PacketListener;
import org.bukkit.event.player.PlayerJoinEvent;
import me.filoghost.holographicdisplays.core.tick.TickingTask;
import me.filoghost.holographicdisplays.nms.common.NMSManager;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final NMSManager nmsManager;
    private final LineClickListener lineClickListener;
    private final TickingTask tickingTask;
    
    public PlayerListener(final NMSManager nmsManager, final LineClickListener lineClickListener, final TickingTask tickingTask) {
        this.nmsManager = nmsManager;
        this.lineClickListener = lineClickListener;
        this.tickingTask = tickingTask;
    }
    
    @EventHandler
    public void onPlayerJoin(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        this.tickingTask.onPlayerJoin(player);
        this.nmsManager.injectPacketListener(player, this.lineClickListener);
    }
    
    @EventHandler
    public void onPlayerQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        this.tickingTask.onPlayerQuit(player);
        this.nmsManager.uninjectPacketListener(player);
    }
    
    @EventHandler
    public void onPlayerRespawn(final PlayerRespawnEvent event) {
        final Player player = event.getPlayer();
        this.tickingTask.onPlayerRespawn(player);
    }
}
