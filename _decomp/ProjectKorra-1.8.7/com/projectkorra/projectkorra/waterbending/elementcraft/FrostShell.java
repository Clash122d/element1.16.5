// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.water.FrostShellConfig;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.entity.Projectile;
import java.util.Iterator;
import java.util.Collection;
import com.destroystokyo.paper.ParticleBuilder;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.plugin.Plugin;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.Particle;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.persistence.PersistentDataType;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.NamespacedKey;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class FrostShell extends WaterAbility implements Upgradeable
{
    int level;
    public static NamespacedKey frostShellMoveKey;
    int sphereRadius;
    int explosionRadius;
    long duration;
    double damage;
    int slownessAmplifier;
    int slownessDuration;
    int sphereParticles;
    int explosionParticles;
    long cooldown;
    long startProtecting;
    
    public FrostShell(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.damage = this.getSkillConfig().getDamage(this.level);
        this.cooldown = this.getSkillConfig().getCooldown();
        final ConfigurationSection config = (ConfigurationSection)CoreAbility.getConfig();
        this.sphereRadius = config.getInt("Abilities.Water.FrostShell.SphereRadius", 4);
        this.explosionRadius = config.getInt("Abilities.Water.FrostShell.ExplosionRadius", 9);
        this.slownessAmplifier = config.getInt("Abilities.Water.FrostShell.SlownessAmplifier", 2);
        this.slownessDuration = config.getInt("Abilities.Water.FrostShell.SlownessDuration", 100);
        this.sphereParticles = config.getInt("Abilities.Water.FrostShell.SphereParticles", 100);
        this.explosionParticles = config.getInt("Abilities.Water.FrostShell.ExplosionParticles", 500);
        if (!this.isPlayerCanBend()) {
            final FrostShell frostShell = CoreAbility.getAbility(player, FrostShell.class);
            if (frostShell == null) {
                return;
            }
            frostShell.explode();
        }
        else {
            if (!this.trySetCooldown()) {
                return;
            }
            this.startProtecting = System.currentTimeMillis();
            player.teleport(player.getLocation().toCenterLocation().add(0.0, -0.5, 0.0));
            player.getPersistentDataContainer().set(FrostShell.frostShellMoveKey, PersistentDataType.LONG, (Object)(System.currentTimeMillis() + this.duration));
            this.start();
        }
    }
    
    public void explode() {
        this.player.getPersistentDataContainer().remove(FrostShell.frostShellMoveKey);
        this.remove();
        final PotionEffect potionEffect = new PotionEffect(PotionEffectType.SLOW, this.slownessDuration, this.slownessAmplifier);
        final ParticleBuilder particle = Particle.REDSTONE.builder().color(200, 255, 255).count(0);
        this.getLocation().getWorld().playSound(this.player.getLocation(), Sound.BLOCK_BEACON_DEACTIVATE, 1.0f, 1.0f);
        final Collection<LivingEntity> enemies = this.getLocation().getNearbyLivingEntities((double)this.explosionRadius);
        enemies.remove(this.player);
        for (double step = this.sphereRadius; step <= this.explosionRadius; step += 0.4) {
            final double radius = step;
            final long delay = (long)((radius - this.sphereRadius) / 0.4);
            Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)ProjectKorra.plugin, () -> {
                for (int i = 0; i < this.explosionParticles + 3.14 * radius; ++i) {
                    final int rad = ThreadLocalRandom.current().nextInt(360);
                    final int vertical = ThreadLocalRandom.current().nextInt(180);
                    final double mul = Math.cos(vertical);
                    particle.location(this.getLocation().toCenterLocation().add(Math.cos(rad) * mul * radius, Math.sin(vertical) * radius + 1.0, Math.sin(rad) * mul * radius)).offset(Math.cos(rad) * mul * radius, Math.sin(vertical) * 5.0 * radius + 1.0, Math.sin(rad) * mul * radius).spawn();
                }
                return;
            }, delay);
        }
        Bukkit.getScheduler().runTaskLater((Plugin)ProjectKorra.plugin, () -> {
            enemies.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final LivingEntity enemy = iterator.next();
                enemy.damage(this.damage, (Entity)this.player);
                enemy.addPotionEffect(potionEffect);
            }
        }, (long)(this.explosionRadius - this.sphereRadius));
    }
    
    @Override
    public void progress() {
        final boolean isExpired = this.startProtecting + this.duration <= System.currentTimeMillis();
        if (isExpired) {
            this.player.getPersistentDataContainer().remove(FrostShell.frostShellMoveKey);
            this.remove();
            return;
        }
        for (final Entity entity : this.getLocation().getNearbyEntities((double)this.sphereRadius, (double)this.sphereRadius, (double)this.sphereRadius)) {
            if (!(entity instanceof Player) && !(entity instanceof Projectile)) {
                continue;
            }
            if (entity.getUniqueId().equals(this.player.getUniqueId())) {
                continue;
            }
            if (entity instanceof final Projectile projectile) {
                final ProjectileSource shooter = projectile.getShooter();
                if (shooter instanceof final Player projectilePlayer) {
                    if (projectilePlayer.getUniqueId().equals(this.player.getUniqueId())) {
                        continue;
                    }
                }
            }
            final Vector vector = entity.getLocation().subtract(this.player.getEyeLocation()).toVector().normalize().multiply(3);
            entity.setVelocity(vector);
        }
        for (int i = 0; i < this.sphereParticles + 3.14 * this.sphereRadius; ++i) {
            final int rad = ThreadLocalRandom.current().nextInt(360);
            final int vertical = ThreadLocalRandom.current().nextInt(180);
            final double mul = Math.cos(vertical);
            Particle.REDSTONE.builder().color(200, 255, 255).count(0).location(this.getLocation().toCenterLocation().add(Math.cos(rad) * mul * this.sphereRadius, Math.sin(vertical) * this.sphereRadius + 1.0, Math.sin(rad) * mul * this.sphereRadius)).offset(Math.cos(rad) * mul * this.sphereRadius, Math.sin(vertical) * 5.0 * this.sphereRadius + 1.0, Math.sin(rad) * mul * this.sphereRadius).spawn();
        }
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return this.damage > 0.0;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public String getName() {
        return this.getClass().getSimpleName();
    }
    
    @Override
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    @Override
    public FrostShellConfig getSkillConfig() {
        return FrostShellConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.U;
    }
    
    static {
        FrostShell.frostShellMoveKey = new NamespacedKey((Plugin)ProjectKorra.plugin, "frost-shell-move");
    }
}
