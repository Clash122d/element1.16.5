// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Listeners;

import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityPickupItemEvent;
import java.util.HashSet;
import java.util.UUID;
import java.util.Set;
import org.bukkit.event.Listener;

public class EntityItemPickupListener implements Listener
{
    public static Set<UUID> cache;
    
    static {
        EntityItemPickupListener.cache = new HashSet<UUID>();
    }
    
    @EventHandler
    public void onEntityPickupItemEvent(final EntityPickupItemEvent entityPickupItemEvent) {
        if (entityPickupItemEvent.getEntity() instanceof Player) {
            return;
        }
        EntityItemPickupListener.cache.add(entityPickupItemEvent.getEntity().getUniqueId());
    }
    
    @EventHandler
    public void onEntityDeathEvent(final EntityDeathEvent entityDeathEvent) {
        if (entityDeathEvent.getEntity() instanceof Player) {
            return;
        }
        EntityItemPickupListener.cache.remove(entityDeathEvent.getEntity().getUniqueId());
    }
}
