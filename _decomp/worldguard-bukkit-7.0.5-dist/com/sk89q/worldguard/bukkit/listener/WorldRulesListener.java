// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.bukkit.event.entity.EntityPotionEffectEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import com.sk89q.worldguard.config.WorldConfiguration;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.entity.EntityType;
import com.sk89q.worldguard.bukkit.event.entity.SpawnEntityEvent;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;

public class WorldRulesListener extends AbstractListener
{
    public WorldRulesListener(final WorldGuardPlugin plugin) {
        super(plugin);
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onSpawnEntity(final SpawnEntityEvent event) {
        if (event.getEffectiveType() == EntityType.EXPERIENCE_ORB) {
            final WorldConfiguration config = AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getWorld()));
            if (config.disableExpDrops) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onPotionEffect(final EntityPotionEffectEvent event) {
        if (event.getCause() == EntityPotionEffectEvent.Cause.CONDUIT) {
            final WorldConfiguration config = AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getEntity().getWorld()));
            if (config.disableConduitEffects) {
                event.setCancelled(true);
            }
        }
    }
}
