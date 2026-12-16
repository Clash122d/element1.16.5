// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.skin;

import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.World;
import net.citizensnpcs.Settings;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.Iterator;
import java.util.Collection;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import net.citizensnpcs.api.CitizensAPI;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import java.util.UUID;
import java.util.Map;

public class SkinPacketTracker
{
    private final SkinnableEntity entity;
    private final Map<UUID, PlayerEntry> inProgress;
    private boolean isRemoved;
    private Skin skin;
    private static final Location CACHE_LOCATION;
    private static PlayerListener LISTENER;
    private static final int PACKET_DELAY_REMOVE = 2;
    private static final TabListRemover TAB_LIST_REMOVER;
    
    public SkinPacketTracker(final SkinnableEntity entity) {
        this.inProgress = new HashMap<UUID, PlayerEntry>(Math.max(128, Math.min(1024, Bukkit.getMaxPlayers() / 2)));
        Preconditions.checkNotNull((Object)entity);
        this.entity = entity;
        this.skin = Skin.get(entity);
        if (SkinPacketTracker.LISTENER == null) {
            SkinPacketTracker.LISTENER = new PlayerListener();
            Bukkit.getPluginManager().registerEvents((Listener)SkinPacketTracker.LISTENER, CitizensAPI.getPlugin());
        }
    }
    
    public Skin getSkin() {
        return this.skin;
    }
    
    void notifyRemovePacketCancelled(final UUID playerId) {
        this.inProgress.remove(playerId);
    }
    
    void notifyRemovePacketSent(final UUID playerId) {
        final PlayerEntry entry = this.inProgress.get(playerId);
        if (entry == null) {
            return;
        }
        if (entry.removeCount == 0) {
            return;
        }
        final PlayerEntry playerEntry = entry;
        --playerEntry.removeCount;
        if (entry.removeCount == 0) {
            this.inProgress.remove(playerId);
        }
        else {
            this.scheduleRemovePacket(entry);
        }
    }
    
    public void notifySkinChange(final boolean forceUpdate) {
        (this.skin = Skin.get(this.entity, forceUpdate)).applyAndRespawn(this.entity);
    }
    
    public void onRemoveNPC() {
        this.isRemoved = true;
        final Collection<? extends Player> players = Bukkit.getOnlinePlayers();
        for (final Player player : players) {
            if (player.hasMetadata("NPC")) {
                continue;
            }
            NMS.sendTabListRemove(player, this.entity.getBukkitEntity());
            SkinPacketTracker.TAB_LIST_REMOVER.sendPacket(player, this.entity);
        }
    }
    
    public void onSpawnNPC() {
        this.isRemoved = false;
        new BukkitRunnable() {
            public void run() {
                if (!SkinPacketTracker.this.entity.getNPC().isSpawned()) {
                    return;
                }
                final double viewDistance = Settings.Setting.NPC_SKIN_VIEW_DISTANCE.asDouble();
                SkinPacketTracker.this.updateNearbyViewers(viewDistance);
            }
        }.runTaskLater(CitizensAPI.getPlugin(), 15L);
    }
    
    private void scheduleRemovePacket(final PlayerEntry entry) {
        if (this.isRemoved || !CitizensAPI.hasImplementation() || !CitizensAPI.getPlugin().isEnabled() || !this.shouldRemoveFromTabList()) {
            return;
        }
        entry.removeTask = Bukkit.getScheduler().runTaskLater(CitizensAPI.getPlugin(), () -> SkinPacketTracker.TAB_LIST_REMOVER.sendPacket(entry.player, this.entity), 2L);
    }
    
    private void scheduleRemovePacket(final PlayerEntry entry, final int count) {
        entry.removeCount = count;
        this.scheduleRemovePacket(entry);
    }
    
    private boolean shouldRemoveFromTabList() {
        return this.entity.getNPC().data().get("removefromtablist", Settings.Setting.DISABLE_TABLIST.asBoolean());
    }
    
    public void updateNearbyViewers(final double radius) {
        final Player from = this.entity.getBukkitEntity();
        CitizensAPI.getLocationLookup().getNearbyPlayers(from.getLocation(SkinPacketTracker.CACHE_LOCATION), radius).forEach(player -> {
            if (player.canSee(from) && !player.hasMetadata("NPC")) {
                this.updateViewer(player);
            }
        });
    }
    
    public void updateViewer(final Player player) {
        Preconditions.checkNotNull((Object)player);
        if (this.isRemoved || player.hasMetadata("NPC")) {
            return;
        }
        PlayerEntry entry = this.inProgress.get(player.getUniqueId());
        if (entry != null) {
            entry.cancel();
        }
        else {
            entry = new PlayerEntry(player);
        }
        SkinPacketTracker.TAB_LIST_REMOVER.cancelPackets(player, this.entity);
        this.inProgress.put(player.getUniqueId(), entry);
        this.skin.apply(this.entity);
        if (NMS.sendTabListAdd(player, this.entity.getBukkitEntity())) {
            this.scheduleRemovePacket(entry, 2);
        }
    }
    
    static {
        CACHE_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
        TAB_LIST_REMOVER = new TabListRemover();
    }
    
    private class PlayerEntry
    {
        Player player;
        int removeCount;
        BukkitTask removeTask;
        
        PlayerEntry(final Player player) {
            this.player = player;
        }
        
        void cancel() {
            if (this.removeTask != null) {
                this.removeTask.cancel();
            }
            this.removeCount = 0;
        }
    }
    
    private static class PlayerListener implements Listener
    {
        @EventHandler
        private void onPlayerQuit(final PlayerQuitEvent event) {
            SkinPacketTracker.TAB_LIST_REMOVER.cancelPackets(event.getPlayer());
        }
    }
}
