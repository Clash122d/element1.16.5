// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class PlayerUtils
{
    public static boolean isInteractionAllowed(final Player player, final Entity entity) {
        final PlayerInteractEntityEvent event = new PlayerInteractEntityEvent(player, entity);
        Bukkit.getPluginManager().callEvent((Event)event);
        return !event.isCancelled();
    }
    
    public static boolean isDamageAllowed(final Player player, final Entity entity) {
        final EntityDamageByEntityEvent event = new EntityDamageByEntityEvent((Entity)player, entity, EntityDamageEvent.DamageCause.CUSTOM, 1.0);
        Bukkit.getPluginManager().callEvent((Event)event);
        return !event.isCancelled();
    }
}
