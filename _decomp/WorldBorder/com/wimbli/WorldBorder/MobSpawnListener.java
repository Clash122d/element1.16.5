// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder;

import org.bukkit.event.HandlerList;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.World;
import org.bukkit.Location;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.Listener;

public class MobSpawnListener implements Listener
{
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onCreatureSpawn(final CreatureSpawnEvent event) {
        final Location loc = event.getEntity().getLocation();
        if (loc == null) {
            return;
        }
        final World world = loc.getWorld();
        if (world == null) {
            return;
        }
        final BorderData border = Config.Border(world.getName());
        if (border == null) {
            return;
        }
        if (!border.insideBorder(loc.getX(), loc.getZ(), Config.ShapeRound())) {
            event.setCancelled(true);
        }
    }
    
    public void unregister() {
        HandlerList.unregisterAll((Listener)this);
    }
}
