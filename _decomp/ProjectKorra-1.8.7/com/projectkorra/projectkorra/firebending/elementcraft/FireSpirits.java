// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.elementcraft;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Arrow;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.FluidCollisionMode;
import java.util.Comparator;
import org.bukkit.entity.Monster;
import org.bukkit.entity.LivingEntity;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.fire.FireSpiritsConfig;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.Location;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import lombok.Generated;
import java.util.logging.Logger;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireSpirits extends FireAbility implements Upgradeable
{
    @Generated
    private static final Logger log;
    int level;
    private Turret turret;
    private long cooldownTime;
    private double damage;
    private int knockback;
    private long turretDuration;
    private long shootInterval;
    private double turretRange;
    
    public FireSpirits(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldownTime = this.getSkillConfig().getCooldown();
        this.damage = this.getSkillConfig().getDamagePerShot(this.level);
        this.knockback = this.getSkillConfig().getKnockback(this.level);
        this.turretDuration = 30000L;
        this.shootInterval = 1000L;
        this.turretRange = 5.0;
        if (GeneralMethods.isRegionProtectedFromBuild(player, "FireSpirits", player.getLocation())) {
            return;
        }
        final Location spawn = player.getLocation().clone();
        spawn.setY(spawn.getY() + 2.0);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "FireSpirits", spawn)) {
            return;
        }
        if (GeneralMethods.isSolid(spawn.getBlock())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.turret = new Turret(spawn, System.currentTimeMillis());
        this.start();
    }
    
    @Override
    public void progress() {
        if (this.player == null || !this.player.isOnline() || this.player.isDead() || this.turret == null) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "FireSpirits", this.turret.location)) {
            this.remove();
            return;
        }
        final long now = System.currentTimeMillis();
        if (now - this.turret.startTime >= this.turretDuration) {
            this.turret.cancel();
            this.remove();
            return;
        }
        ParticleEffect.FLAME.display(this.turret.location, 0.0f, 0.0f, 0.0f, 0.05f, 5);
    }
    
    @Override
    public void remove() {
        if (this.turret != null) {
            this.turret.cancel();
            this.turret = null;
        }
        super.remove();
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldownTime;
    }
    
    @Override
    public String getName() {
        return "FireSpirits";
    }
    
    @Override
    public Location getLocation() {
        return (this.turret != null) ? this.turret.location : ((this.player != null) ? this.player.getLocation() : null);
    }
    
    @Override
    public FireSpiritsConfig getSkillConfig() {
        return FireSpiritsConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.H;
    }
    
    static {
        log = Logger.getLogger(FireSpirits.class.getName());
    }
    
    private class Turret
    {
        final Location location;
        final long startTime;
        final int taskId;
        
        Turret(final Location loc, final long start) {
            this.location = loc;
            this.startTime = start;
            final long ticks = Math.max(1L, FireSpirits.this.shootInterval / 50L);
            this.taskId = Bukkit.getScheduler().runTaskTimer((Plugin)ProjectKorra.getPlugin(), this::shoot, 0L, ticks).getTaskId();
        }
        
        private void shoot() {
            if (GeneralMethods.isRegionProtectedFromBuild(FireSpirits.this.player, "FireSpirits", this.location)) {
                return;
            }
            final LivingEntity target = this.location.getWorld().getNearbyEntities(this.location, FireSpirits.this.turretRange, FireSpirits.this.turretRange, FireSpirits.this.turretRange).stream().filter(e -> e instanceof LivingEntity && !e.equals(FireSpirits.this.player) && e instanceof Monster).map(e -> (LivingEntity)e).min(Comparator.comparingDouble(e -> e.getLocation().distanceSquared(this.location))).orElse(null);
            if (target == null) {
                return;
            }
            if (!target.isValid()) {
                return;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(FireSpirits.this.player, "FireSpirits", target.getLocation())) {
                return;
            }
            final Vector dir = target.getLocation().toVector().subtract(this.location.toVector()).normalize();
            final RayTraceResult res = this.location.getWorld().rayTrace(this.location, dir, FireSpirits.this.turretRange, FluidCollisionMode.NEVER, true, 0.5, e -> e.equals(target));
            if (res == null || !(res.getHitEntity() instanceof LivingEntity)) {
                return;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(FireSpirits.this.player, "FireSpirits", this.location)) {
                return;
            }
            final Arrow arrow = this.location.getWorld().spawnArrow(this.location, dir, 2.0f, 0.0f);
            arrow.setShooter((ProjectileSource)FireSpirits.this.player);
            arrow.setFireTicks(100);
            arrow.setPickupStatus(AbstractArrow.PickupStatus.DISALLOWED);
            arrow.setDamage(FireSpirits.this.damage);
            if (FireSpirits.this.knockback > 0) {
                arrow.setKnockbackStrength(FireSpirits.this.knockback);
            }
            FireAbility.playFirebendingSound(this.location);
        }
        
        private void cancel() {
            Bukkit.getScheduler().cancelTask(this.taskId);
        }
    }
}
