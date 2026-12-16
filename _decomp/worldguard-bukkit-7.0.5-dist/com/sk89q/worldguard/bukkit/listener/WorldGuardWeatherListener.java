// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.bukkit.Location;
import org.bukkit.block.Block;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.flags.StateFlag;
import org.bukkit.block.BlockFace;
import org.bukkit.Material;
import org.bukkit.event.weather.LightningStrikeEvent;
import org.bukkit.event.weather.ThunderChangeEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import com.sk89q.worldguard.config.WorldConfiguration;
import com.sk89q.worldguard.config.ConfigurationManager;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.event.weather.WeatherChangeEvent;
import org.bukkit.plugin.Plugin;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.event.Listener;

public class WorldGuardWeatherListener implements Listener
{
    private WorldGuardPlugin plugin;
    
    public WorldGuardWeatherListener(final WorldGuardPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void registerEvents() {
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onWeatherChange(final WeatherChangeEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(event.getWorld()));
        if (event.toWeatherState()) {
            if (wcfg.disableWeather) {
                event.setCancelled(true);
            }
        }
        else if (!wcfg.disableWeather && wcfg.alwaysRaining) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onThunderChange(final ThunderChangeEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(event.getWorld()));
        if (event.toThunderState()) {
            if (wcfg.disableThunder) {
                event.setCancelled(true);
            }
        }
        else if (!wcfg.disableWeather && wcfg.alwaysThundering) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onLightningStrike(final LightningStrikeEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(event.getWorld()));
        if (!wcfg.disallowedLightningBlocks.isEmpty()) {
            final Block target = event.getLightning().getLocation().getBlock();
            Material targetId = target.getType();
            if (targetId == Material.AIR) {
                targetId = target.getRelative(BlockFace.DOWN).getType();
            }
            if (wcfg.disallowedLightningBlocks.contains(BukkitAdapter.asBlockType(targetId).getId())) {
                event.setCancelled(true);
            }
        }
        final Location loc = event.getLightning().getLocation();
        if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(loc), (RegionAssociable)null, Flags.LIGHTNING))) {
            event.setCancelled(true);
        }
    }
}
