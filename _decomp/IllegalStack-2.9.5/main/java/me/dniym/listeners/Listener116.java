// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.listeners;

import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Piglin;
import main.java.me.dniym.enums.Protections;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.plugin.Plugin;
import main.java.me.dniym.IllegalStack;
import org.bukkit.event.Listener;

public class Listener116 implements Listener
{
    public Listener116(final IllegalStack plugin) {
        plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
    }
    
    @EventHandler
    public void onEntitySpawn(final EntitySpawnEvent e) {
        if (Protections.PreventPiglinDupe.isEnabled() && e.getEntity() instanceof Piglin) {
            final Piglin p = (Piglin)e.getEntity();
            p.setCanPickupItems(false);
        }
    }
    
    @EventHandler
    public void onEntityPickup(final EntityPickupItemEvent e) {
        if (Protections.PreventPiglinDupe.isEnabled() && e.getEntity() instanceof Piglin) {
            e.setCancelled(true);
            final Piglin pig = (Piglin)e.getEntity();
            pig.setCanPickupItems(false);
        }
    }
    
    @EventHandler
    public void onEntityDeath(final EntityDeathEvent e) {
        if (Protections.PreventPiglinDupe.isEnabled() && e.getEntity() instanceof Piglin) {
            e.getDrops().clear();
        }
    }
}
