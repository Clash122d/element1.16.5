// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.util;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageEvent;
import com.sk89q.worldguard.bukkit.event.BulkEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.Cancellable;
import org.bukkit.Bukkit;
import com.google.common.base.Preconditions;
import org.bukkit.event.Event;

public final class Events
{
    private Events() {
    }
    
    public static void fire(final Event event) {
        Preconditions.checkNotNull((Object)event);
        Bukkit.getServer().getPluginManager().callEvent(event);
    }
    
    public static <T extends Event & Cancellable> boolean fireAndTestCancel(final T eventToFire) {
        Bukkit.getServer().getPluginManager().callEvent((Event)eventToFire);
        return eventToFire.isCancelled();
    }
    
    public static <T extends Event & Cancellable> boolean fireToCancel(final Cancellable original, final T eventToFire) {
        Bukkit.getServer().getPluginManager().callEvent((Event)eventToFire);
        if (eventToFire.isCancelled()) {
            original.setCancelled(true);
            return true;
        }
        return false;
    }
    
    public static <T extends Event & Cancellable> boolean fireItemEventToCancel(final PlayerInteractEvent original, final T eventToFire) {
        Bukkit.getServer().getPluginManager().callEvent((Event)eventToFire);
        if (eventToFire.isCancelled()) {
            original.setUseItemInHand(Event.Result.DENY);
            return true;
        }
        return false;
    }
    
    public static <T extends Event & Cancellable & BulkEvent> boolean fireBulkEventToCancel(final Cancellable original, final T eventToFire) {
        Bukkit.getServer().getPluginManager().callEvent((Event)eventToFire);
        if (eventToFire.getExplicitResult() == Event.Result.DENY) {
            original.setCancelled(true);
            return true;
        }
        return false;
    }
    
    public static boolean isFireCause(final EntityDamageEvent.DamageCause cause) {
        return cause == EntityDamageEvent.DamageCause.FIRE || cause == EntityDamageEvent.DamageCause.FIRE_TICK;
    }
    
    public static boolean isExplosionCause(final EntityDamageEvent.DamageCause cause) {
        return cause == EntityDamageEvent.DamageCause.BLOCK_EXPLOSION || cause == EntityDamageEvent.DamageCause.ENTITY_EXPLOSION;
    }
    
    public static void restoreStatistic(final Entity entity, final EntityDamageEvent.DamageCause cause) {
        if (cause == EntityDamageEvent.DamageCause.DROWNING && entity instanceof LivingEntity) {
            final LivingEntity living = (LivingEntity)entity;
            living.setRemainingAir(living.getMaximumAir());
        }
        if (isFireCause(cause)) {
            entity.setFireTicks(0);
        }
        if (cause == EntityDamageEvent.DamageCause.LAVA) {
            entity.setFireTicks(0);
        }
    }
}
