// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code;

import xuan.cat.fartherviewdistance.api.branch.packet.PacketKeepAliveEvent;
import xuan.cat.fartherviewdistance.api.branch.packet.PacketEvent;
import xuan.cat.fartherviewdistance.api.branch.packet.PacketMapChunkEvent;
import xuan.cat.fartherviewdistance.api.branch.packet.PacketViewDistanceEvent;
import xuan.cat.fartherviewdistance.code.data.PlayerChunkView;
import xuan.cat.fartherviewdistance.api.branch.packet.PacketUnloadChunkEvent;
import org.bukkit.event.world.WorldUnloadEvent;
import org.bukkit.event.world.WorldInitEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import xuan.cat.fartherviewdistance.api.branch.BranchMinecraft;
import xuan.cat.fartherviewdistance.api.branch.BranchPacket;
import org.bukkit.event.Listener;

public final class ChunkEvent implements Listener
{
    private final ChunkServer chunkServer;
    private final BranchPacket branchPacket;
    private final BranchMinecraft branchMinecraft;
    
    public ChunkEvent(final ChunkServer chunkServer, final BranchPacket branchPacket, final BranchMinecraft branchMinecraft) {
        this.chunkServer = chunkServer;
        this.branchPacket = branchPacket;
        this.branchMinecraft = branchMinecraft;
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void event(final PlayerJoinEvent event) {
        this.branchMinecraft.injectPlayer(event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void event(final PlayerTeleportEvent event) {
        this.chunkServer.unloadView(event.getPlayer(), event.getFrom(), event.getTo());
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void event(final PlayerMoveEvent event) {
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void event(final PlayerRespawnEvent event) {
        this.chunkServer.respawnView(event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void on(final PlayerJoinEvent event) {
        this.chunkServer.initView(event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void on(final PlayerQuitEvent event) {
        this.chunkServer.clearView(event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void on(final WorldInitEvent event) {
        this.chunkServer.initWorld(event.getWorld());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void on(final WorldUnloadEvent event) {
        this.chunkServer.clearWorld(event.getWorld());
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void on(final PacketUnloadChunkEvent event) {
        final PlayerChunkView view = this.chunkServer.getView(event.getPlayer());
        if (view.viewAPI.isChunkSend(event.getChunkX(), event.getChunkZ())) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void on(final PacketViewDistanceEvent event) {
        final PlayerChunkView view = this.chunkServer.getView(event.getPlayer());
        final int viewDistance = event.getViewDistance();
        if (view != null && view.getMap().extendDistance != viewDistance && viewDistance != 0) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void on(final PacketMapChunkEvent event) {
        this.chunkServer.packetEvent(event.getPlayer(), event);
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void on(final PacketKeepAliveEvent event) {
        final long id = event.getId();
        final PlayerChunkView view = this.chunkServer.getView(event.getPlayer());
        if (view != null) {
            synchronized (view.networkSpeed) {
                if (view.networkSpeed.pingID != null && view.networkSpeed.pingID == id) {
                    view.networkSpeed.lastPing = Math.max(1, (int)(System.currentTimeMillis() - view.networkSpeed.pingTimestamp));
                    view.networkSpeed.pingID = null;
                    event.setCancelled(true);
                }
                else if (view.networkSpeed.speedID != null && view.networkSpeed.speedID == id) {
                    view.networkSpeed.add(Math.max(1, (int)(System.currentTimeMillis() - view.networkSpeed.speedTimestamp) - view.networkSpeed.lastPing), view.networkSpeed.speedConsume);
                    view.networkSpeed.speedConsume = 0;
                    view.networkSpeed.speedID = null;
                    event.setCancelled(true);
                }
            }
        }
    }
}
