// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.chiblock.SmokeConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import java.util.Iterator;
import java.util.List;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.Particle;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.projectiles.ProjectileSource;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import org.bukkit.event.Listener;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class Smoke extends ChiAbility implements Upgradeable, Listener
{
    private final int level;
    private final double damage;
    private final double radius;
    private final int blindnessDuration;
    private final double projectileSpeed;
    private final long cooldown;
    private Snowball projectile;
    
    public Smoke(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.damage = this.getSkillConfig().getDamage(this.level);
        this.radius = this.getSkillConfig().getRadius(this.level);
        this.blindnessDuration = this.getSkillConfig().getBlindnessDuration(this.level);
        this.projectileSpeed = this.getSkillConfig().getProjectileSpeed(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "Smoke", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.launchSmokeProjectile();
        this.start();
    }
    
    private void launchSmokeProjectile() {
        final Location eyeLoc = this.player.getEyeLocation();
        (this.projectile = (Snowball)this.player.getWorld().spawn(eyeLoc, (Class)Snowball.class)).setShooter((ProjectileSource)this.player);
        final Vector direction = this.player.getLocation().getDirection();
        this.projectile.setVelocity(direction.multiply(this.projectileSpeed));
        this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_SNOWBALL_THROW, 1.0f, 0.8f);
    }
    
    @EventHandler
    public void onProjectileHit(final ProjectileHitEvent event) {
        if (!(event.getEntity() instanceof Snowball) || !event.getEntity().equals(this.projectile)) {
            return;
        }
        final Location hitLocation = event.getEntity().getLocation();
        if (GeneralMethods.isRegionProtectedFromBuild(this, hitLocation)) {
            this.remove();
            return;
        }
        if (event.getHitEntity() instanceof final LivingEntity target) {
            if (!target.equals(this.player)) {
                target.damage(this.damage, (Entity)this.player);
                this.createDirectHitEffect(target.getLocation());
            }
        }
        this.createSmokeArea(hitLocation);
        this.remove();
    }
    
    private void createDirectHitEffect(final Location location) {
        for (int i = 0; i < 15; ++i) {
            final double angle = Math.random() * 2.0 * 3.141592653589793;
            final double radius = Math.random() * 1.0;
            final Location particleLoc = location.clone().add(Math.cos(angle) * radius, Math.random() * 1.0, Math.sin(angle) * radius);
            Particle.SMOKE_LARGE.builder().location(particleLoc).count(1).spawn();
        }
        location.getWorld().playSound(location, Sound.ENTITY_GENERIC_EXPLODE, 0.8f, 1.2f);
    }
    
    private void createSmokeArea(final Location center) {
        final List<Entity> entities = GeneralMethods.getEntitiesAroundPoint(center, this.radius);
        for (final Entity entity : entities) {
            if (entity instanceof LivingEntity && !entity.equals(this.player)) {
                final LivingEntity target = (LivingEntity)entity;
                final PotionEffect blindnessEffect = new PotionEffect(PotionEffectType.BLINDNESS, this.blindnessDuration * 20, 0, false, true);
                target.addPotionEffect(blindnessEffect);
                if (!(target instanceof Player)) {
                    continue;
                }
                ((Player)target).sendMessage("§8\u0412\u044b \u043e\u0441\u043b\u0435\u043f\u043b\u0435\u043d\u044b \u0434\u044b\u043c\u043e\u043c!");
            }
        }
        this.createSmokeCloud(center);
        center.getWorld().playSound(center, Sound.ENTITY_TNT_PRIMED, 1.0f, 0.6f);
    }
    
    private void createSmokeCloud(final Location center) {
        for (int i = 0; i < 80; ++i) {
            final double angle = Math.random() * 2.0 * 3.141592653589793;
            final double pitch = Math.random() * 3.141592653589793;
            final double r = Math.random() * this.radius;
            final Location particleLoc = center.clone().add(Math.cos(angle) * Math.sin(pitch) * r, Math.cos(pitch) * r * 0.5 + 1.0, Math.sin(angle) * Math.sin(pitch) * r);
            Particle.SMOKE_LARGE.builder().location(particleLoc).count(2).offset(0.2, 0.2, 0.2).spawn();
            if (i % 3 == 0) {
                Particle.SMOKE_NORMAL.builder().location(particleLoc).count(1).spawn();
            }
            if (i % 5 == 0) {
                Particle.CLOUD.builder().location(particleLoc).count(1).spawn();
            }
        }
        for (int i = 0; i < 20; ++i) {
            final double angle = Math.random() * 2.0 * 3.141592653589793;
            final double r2 = Math.random() * this.radius;
            final Location particleLoc2 = center.clone().add(Math.cos(angle) * r2, Math.random() * 2.0 + 0.5, Math.sin(angle) * r2);
            Particle.ASH.builder().location(particleLoc2).count(1).spawn();
        }
    }
    
    public void progress() {
        if (this.projectile != null && !this.projectile.isDead() && this.projectile.getTicksLived() % 3 == 0) {
            this.createProjectileTrail(this.projectile.getLocation());
        }
    }
    
    private void createProjectileTrail(final Location location) {
        for (int i = 0; i < 2; ++i) {
            final Location particleLoc = location.clone().add((Math.random() - 0.5) * 0.3, (Math.random() - 0.5) * 0.3, (Math.random() - 0.5) * 0.3);
            Particle.SMOKE_NORMAL.builder().location(particleLoc).count(1).spawn();
        }
    }
    
    public void remove() {
        super.remove();
        if (this.projectile != null && !this.projectile.isDead()) {
            this.projectile.remove();
        }
        ProjectileHitEvent.getHandlerList().unregister((Listener)this);
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return this.getClass().getSimpleName();
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.D;
    }
    
    public SmokeConfig getSkillConfig() {
        return SmokeConfig.getInstance();
    }
}
