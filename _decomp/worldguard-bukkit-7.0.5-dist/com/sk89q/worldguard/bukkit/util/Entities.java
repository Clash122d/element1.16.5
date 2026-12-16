// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.util;

import org.bukkit.entity.SpectralArrow;
import org.bukkit.entity.Arrow;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.entity.Minecart;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Hanging;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.NPC;
import org.bukkit.entity.Ambient;
import org.bukkit.entity.Creature;
import org.bukkit.entity.Shulker;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.Flying;
import org.bukkit.entity.Slime;
import org.bukkit.entity.Monster;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Vehicle;
import org.bukkit.entity.Steerable;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.minecart.ExplosiveMinecart;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.entity.Tameable;
import javax.annotation.Nullable;
import org.bukkit.entity.Entity;

public final class Entities
{
    private Entities() {
    }
    
    public static boolean isTamed(@Nullable final Entity entity) {
        return entity instanceof Tameable && ((Tameable)entity).isTamed();
    }
    
    public static boolean isTNTBased(final Entity entity) {
        return entity instanceof TNTPrimed || entity instanceof ExplosiveMinecart;
    }
    
    public static boolean isFireball(final EntityType type) {
        return type == EntityType.FIREBALL || type == EntityType.SMALL_FIREBALL;
    }
    
    public static boolean isRiddenOnUse(final Entity entity) {
        return (entity instanceof Steerable) ? ((Steerable)entity).hasSaddle() : (entity instanceof Vehicle);
    }
    
    public static boolean isVehicle(final EntityType type) {
        return type == EntityType.BOAT || isMinecart(type);
    }
    
    public static boolean isMinecart(final EntityType type) {
        return type == EntityType.MINECART || type == EntityType.MINECART_CHEST || type == EntityType.MINECART_COMMAND || type == EntityType.MINECART_FURNACE || type == EntityType.MINECART_HOPPER || type == EntityType.MINECART_MOB_SPAWNER || type == EntityType.MINECART_TNT;
    }
    
    public static Entity getShooter(Entity entity) {
        while (entity instanceof Projectile) {
            final Projectile projectile = (Projectile)entity;
            final ProjectileSource remover = projectile.getShooter();
            if (!(remover instanceof Entity) || remover == entity) {
                return entity;
            }
            entity = (Entity)remover;
        }
        return entity;
    }
    
    public static boolean isHostile(final Entity entity) {
        return entity instanceof Monster || entity instanceof Slime || entity instanceof Flying || entity instanceof EnderDragon || entity instanceof Shulker;
    }
    
    public static boolean isNonHostile(final Entity entity) {
        return !isHostile(entity) && entity instanceof Creature;
    }
    
    public static boolean isAmbient(final Entity entity) {
        return entity instanceof Ambient;
    }
    
    public static boolean isNPC(final Entity entity) {
        return entity instanceof NPC || entity.hasMetadata("NPC");
    }
    
    public static boolean isNonPlayerCreature(final Entity entity) {
        return entity instanceof LivingEntity && !(entity instanceof Player);
    }
    
    public static boolean isConsideredBuildingIfUsed(final Entity entity) {
        return entity instanceof Hanging || entity instanceof ArmorStand || entity instanceof EnderCrystal || (entity instanceof Minecart && entity instanceof InventoryHolder);
    }
    
    public static boolean isPotionArrow(final Entity entity) {
        return entity instanceof Arrow || entity instanceof SpectralArrow;
    }
    
    public static boolean isAoECloud(final EntityType type) {
        return type == EntityType.AREA_EFFECT_CLOUD;
    }
}
