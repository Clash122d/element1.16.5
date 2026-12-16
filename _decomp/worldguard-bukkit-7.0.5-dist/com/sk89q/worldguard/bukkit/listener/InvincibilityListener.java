// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.entity.EntityCombustEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldguard.bukkit.BukkitWorldConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;

public class InvincibilityListener extends AbstractListener
{
    public InvincibilityListener(final WorldGuardPlugin plugin) {
        super(plugin);
    }
    
    private boolean isInvincible(final LocalPlayer player) {
        return WorldGuard.getInstance().getPlatform().getSessionManager().get(player).isInvincible(player);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityDamage(final EntityDamageEvent event) {
        final Entity victim = event.getEntity();
        if (victim instanceof Player) {
            final Player player = (Player)victim;
            final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
            final BukkitWorldConfiguration worldConfig = (BukkitWorldConfiguration)WorldGuard.getInstance().getPlatform().getGlobalStateManager().get((World)localPlayer.getExtent());
            if (this.isInvincible(localPlayer)) {
                player.setFireTicks(0);
                event.setCancelled(true);
                if (event instanceof EntityDamageByEntityEvent) {
                    final EntityDamageByEntityEvent byEntityEvent = (EntityDamageByEntityEvent)event;
                    Entity attacker = byEntityEvent.getDamager();
                    if (attacker instanceof Projectile && ((Projectile)attacker).getShooter() instanceof Entity) {
                        attacker = (Entity)((Projectile)attacker).getShooter();
                    }
                    if (worldConfig.regionInvinciblityRemovesMobs && attacker instanceof LivingEntity && !(attacker instanceof Player) && (!(attacker instanceof Tameable) || !((Tameable)attacker).isTamed())) {
                        attacker.remove();
                    }
                }
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityCombust(final EntityCombustEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof Player) {
            final Player player = (Player)entity;
            final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
            if (this.isInvincible(localPlayer)) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onFoodLevelChange(final FoodLevelChangeEvent event) {
        if (event.getEntity() instanceof Player) {
            final Player player = (Player)event.getEntity();
            final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
            if (event.getFoodLevel() < player.getFoodLevel() && this.isInvincible(localPlayer)) {
                event.setCancelled(true);
            }
        }
    }
}
