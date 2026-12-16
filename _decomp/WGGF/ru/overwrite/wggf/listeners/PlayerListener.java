// 
// Decompiled by Procyon v0.6.0
// 

package ru.overwrite.wggf.listeners;

import org.bukkit.Location;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockPistonExtendEvent;
import java.util.Iterator;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.ArrayList;
import ru.overwrite.wggf.objects.ProtectedRegion;
import java.util.List;
import ru.overwrite.wggf.WorldGuardGriefFixPlugin;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    WorldGuardGriefFixPlugin plugin;
    List<ProtectedRegion> protectedRegionList;
    
    public PlayerListener(final WorldGuardGriefFixPlugin plugin) {
        this.protectedRegionList = new ArrayList<ProtectedRegion>();
        this.plugin = plugin;
        this.loadProtectedRegion(plugin.getConfig());
    }
    
    public void loadProtectedRegion(final FileConfiguration configuration) {
        if (!this.protectedRegionList.isEmpty()) {
            this.protectedRegionList.clear();
        }
        for (final String regionName : configuration.getConfigurationSection("regions").getKeys(false)) {
            final int x1 = configuration.getInt("regions." + regionName + ".x1", 0);
            final int y1 = configuration.getInt("regions." + regionName + ".y1", 0);
            final int z1 = configuration.getInt("regions." + regionName + ".z1", 0);
            final int x2 = configuration.getInt("regions." + regionName + ".x2", 0);
            final int y2 = configuration.getInt("regions." + regionName + ".y2", 0);
            final int z2 = configuration.getInt("regions." + regionName + ".z2", 0);
            this.protectedRegionList.add(new ProtectedRegion(x1, y1, z1, x2, y2, z2));
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPistonExtend(final BlockPistonExtendEvent event) {
        final FileConfiguration config = this.plugin.getConfig();
        if (!this.plugin.getConfig().getBoolean("enable-pistons")) {
            return;
        }
        for (final Block block : event.getBlocks()) {
            if (!config.getStringList("excluded-blocks").contains(block.getType().toString()) && this.checkLocation(block.getLocation())) {
                event.setCancelled(false);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onBlockRetract(final BlockPistonRetractEvent event) {
        if (!this.plugin.getConfig().getBoolean("enable-pistons")) {
            return;
        }
        for (final Block block : event.getBlocks()) {
            if (this.checkLocation(block.getLocation())) {
                event.setCancelled(false);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onItemMove(final InventoryMoveItemEvent event) {
        if (this.plugin.getConfig().getBoolean("enable-minecart")) {
            event.setCancelled(false);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onWitherBlockDamage(final EntityChangeBlockEvent event) {
        if (event.getEntityType() == EntityType.WITHER) {
            event.setCancelled(false);
            for (final String blocks : this.plugin.getConfig().getStringList("excluded-blocks")) {
                if (blocks.contains(event.getBlock().getType().toString())) {
                    event.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onEntityExplode(final EntityExplodeEvent event) {
        if (this.checkLocation(event.getLocation()) && this.plugin.getConfig().getBoolean("enable-any-explotions")) {
            event.setCancelled(false);
        }
        if (this.checkLocation(event.getLocation()) && event.getEntityType() == EntityType.WITHER_SKULL && this.plugin.getConfig().getBoolean("enable-wither-skull")) {
            event.setCancelled(false);
            final Location location = event.getEntity().getLocation();
            location.getWorld().createExplosion(location, 1.0f);
        }
    }
    
    private boolean checkLocation(final Location location) {
        if (location == null) {
            return false;
        }
        for (final ProtectedRegion protectedRegion : this.protectedRegionList) {
            if (protectedRegion.contains(location.getBlockX(), location.getBlockY(), location.getBlockZ())) {
                return false;
            }
        }
        return true;
    }
}
