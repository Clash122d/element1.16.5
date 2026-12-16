// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.listeners;

import lombok.Generated;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.EventPriority;
import java.util.List;
import org.bukkit.entity.Item;
import ru.elementcraft.elementarenaregen.ElementArenaRegen;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.event.entity.ItemSpawnEvent;
import org.bukkit.event.block.BlockPhysicsEvent;
import org.bukkit.event.EventHandler;
import ru.elementcraft.elementarenaregen.region.Zone;
import org.bukkit.entity.Entity;
import ru.elementcraft.elementarenaregen.region.Cuboid;
import ru.elementcraft.elementarenaregen.utils.PlayerUtils;
import java.util.function.Function;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import java.util.HashMap;
import java.util.UUID;
import java.util.Map;
import ru.elementcraft.elementarenaregen.managers.ZoneManager;
import ru.elementcraft.elementarenaregen.managers.ConfigManager;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final ConfigManager configManager;
    private final ZoneManager zoneManager;
    private final Map<UUID, PlayerDamageCooldown> players;
    
    public PlayerListener(final ConfigManager configManager, final ZoneManager zoneManager) {
        this.players = new HashMap<UUID, PlayerDamageCooldown>();
        this.configManager = configManager;
        this.zoneManager = zoneManager;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityDamageEvent(final EntityDamageEvent e) {
        final Entity entity = e.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player pl = (Player)entity;
        if (e.getCause() != EntityDamageEvent.DamageCause.SUFFOCATION) {
            return;
        }
        final PlayerDamageCooldown playerDamageCooldown = this.players.computeIfAbsent(pl.getUniqueId(), PlayerDamageCooldown::new);
        if (System.currentTimeMillis() - playerDamageCooldown.getTime() > this.configManager.getPlayerSuffocationMaxTime()) {
            playerDamageCooldown.setTime(System.currentTimeMillis());
            playerDamageCooldown.setCount(0);
        }
        playerDamageCooldown.incrementCount();
        if (playerDamageCooldown.getCount() >= this.configManager.getPlayerSuffocationMaxDamageCount()) {
            playerDamageCooldown.setTime(System.currentTimeMillis());
            playerDamageCooldown.setCount(0);
            final Zone zone = this.zoneManager.findZoneByLocation(pl.getLocation());
            if (zone == null) {
                return;
            }
            PlayerUtils.releasePlayer(zone, pl);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockPhysicsEvent(final BlockPhysicsEvent e) {
        final Zone zone = this.zoneManager.findZoneByLocation(e.getBlock().getLocation());
        if (zone == null) {
            return;
        }
        e.setCancelled(true);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onItemSpawnEvent(final ItemSpawnEvent e) {
        final Item item = e.getEntity();
        final Zone zone = this.zoneManager.findZoneByLocation(item.getLocation());
        if (zone == null) {
            return;
        }
        final List<MetadataValue> values = item.getMetadata("do-not-delete-on-arena");
        if (!values.isEmpty()) {
            final MetadataValue value = values.get(0);
            if (value.getOwningPlugin() == ElementArenaRegen.getInstance() && value.asString().equals("item")) {
                return;
            }
        }
        if (!this.configManager.getRemoveItems().contains(item.getItemStack().getType())) {
            return;
        }
        e.setCancelled(true);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerDropItemEvent(final PlayerDropItemEvent e) {
        final Item item = e.getItemDrop();
        final Zone zone = this.zoneManager.findZoneByLocation(item.getLocation());
        if (zone == null) {
            return;
        }
        item.setMetadata("do-not-delete-on-arena", (MetadataValue)new FixedMetadataValue((Plugin)ElementArenaRegen.getInstance(), (Object)"item"));
    }
    
    private static class PlayerDamageCooldown
    {
        private final UUID uuid;
        private int count;
        private long time;
        
        public void incrementCount() {
            ++this.count;
        }
        
        @Generated
        public UUID getUuid() {
            return this.uuid;
        }
        
        @Generated
        public int getCount() {
            return this.count;
        }
        
        @Generated
        public long getTime() {
            return this.time;
        }
        
        @Generated
        public void setCount(final int count) {
            this.count = count;
        }
        
        @Generated
        public void setTime(final long time) {
            this.time = time;
        }
        
        @Generated
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof PlayerDamageCooldown)) {
                return false;
            }
            final PlayerDamageCooldown other = (PlayerDamageCooldown)o;
            if (!other.canEqual(this)) {
                return false;
            }
            if (this.getCount() != other.getCount()) {
                return false;
            }
            if (this.getTime() != other.getTime()) {
                return false;
            }
            final Object this$uuid = this.getUuid();
            final Object other$uuid = other.getUuid();
            if (this$uuid == null) {
                if (other$uuid == null) {
                    return true;
                }
            }
            else if (this$uuid.equals(other$uuid)) {
                return true;
            }
            return false;
        }
        
        @Generated
        protected boolean canEqual(final Object other) {
            return other instanceof PlayerDamageCooldown;
        }
        
        @Generated
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * 59 + this.getCount();
            final long $time = this.getTime();
            result = result * 59 + (int)($time >>> 32 ^ $time);
            final Object $uuid = this.getUuid();
            result = result * 59 + (($uuid == null) ? 43 : $uuid.hashCode());
            return result;
        }
        
        @Generated
        @Override
        public String toString() {
            return "PlayerListener.PlayerDamageCooldown(uuid=" + String.valueOf(this.getUuid()) + ", count=" + this.getCount() + ", time=" + this.getTime();
        }
        
        @Generated
        public PlayerDamageCooldown(final UUID uuid) {
            this.count = 0;
            this.time = System.currentTimeMillis();
            this.uuid = uuid;
        }
    }
}
