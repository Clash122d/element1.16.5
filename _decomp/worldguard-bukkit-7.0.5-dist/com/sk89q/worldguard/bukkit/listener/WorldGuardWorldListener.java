// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import com.sk89q.worldguard.config.WorldConfiguration;
import org.bukkit.World;
import org.bukkit.event.world.WorldLoadEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import com.sk89q.worldguard.config.ConfigurationManager;
import com.sk89q.worldguard.util.Entities;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.plugin.Plugin;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import java.util.logging.Logger;
import org.bukkit.event.Listener;

public class WorldGuardWorldListener implements Listener
{
    private static final Logger log;
    private WorldGuardPlugin plugin;
    
    public WorldGuardWorldListener(final WorldGuardPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void registerEvents() {
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }
    
    @EventHandler
    public void onChunkLoad(final ChunkLoadEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        if (cfg.activityHaltToggle) {
            int removed = 0;
            for (final Entity entity : event.getChunk().getEntities()) {
                if (Entities.isIntensiveEntity(BukkitAdapter.adapt(entity))) {
                    entity.remove();
                    ++removed;
                }
            }
            if (removed > 50) {
                WorldGuardWorldListener.log.info("Halt-Act: " + removed + " entities (>50) auto-removed from " + event.getChunk().toString());
            }
        }
    }
    
    @EventHandler
    public void onWorldLoad(final WorldLoadEvent event) {
        this.initWorld(event.getWorld());
    }
    
    public void initWorld(final World world) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(world));
        if (wcfg.alwaysRaining && !wcfg.disableWeather) {
            world.setStorm(true);
        }
        else if (wcfg.disableWeather && !wcfg.alwaysRaining) {
            world.setStorm(false);
        }
        if (wcfg.alwaysThundering && !wcfg.disableThunder) {
            world.setThundering(true);
        }
        else if (wcfg.disableThunder && !wcfg.alwaysThundering) {
            world.setStorm(false);
        }
    }
    
    static {
        log = Logger.getLogger(WorldGuardWorldListener.class.getCanonicalName());
    }
}
