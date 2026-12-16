// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending;

import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class SnowballStrike extends WaterAbility
{
    Snowball snowball;
    double velocityMultiplier;
    int damage;
    int slownessLevel;
    int slownessDuration;
    long cooldown;
    
    public SnowballStrike(final Player player) {
        super(player);
        final String name = this.getName();
        this.velocityMultiplier = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".VelocityMultiplier", 1.0);
        this.damage = CoreAbility.getConfig().getInt("Abilities.Water." + name + ".Damage", 9);
        this.slownessLevel = CoreAbility.getConfig().getInt("Abilities.Water." + name + ".SlownessLevel", 5);
        this.slownessDuration = CoreAbility.getConfig().getInt("Abilities.Water." + name + ".SlownessDuration", 60);
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Cooldown", 15000L);
        if (!this.trySetCooldown()) {
            return;
        }
        final Location location = player.getEyeLocation();
        this.snowball = (Snowball)location.getWorld().spawn(location.add(location.getDirection()), (Class)Snowball.class, snowBall -> {
            snowBall.setShooter((ProjectileSource)player);
            snowBall.setVelocity(location.getDirection().multiply(this.velocityMultiplier));
        });
        this.start();
    }
    
    public void shoot(final LivingEntity entity) {
        final PotionEffect slowness = new PotionEffect(PotionEffectType.SLOW, this.slownessDuration, this.slownessLevel - 1);
        entity.addPotionEffect(slowness);
        entity.damage((double)this.damage, (Entity)this.player);
    }
    
    @Override
    public void progress() {
        if (Bukkit.getCurrentTick() % 2 != 0) {
            return;
        }
        Particle.REDSTONE.builder().color(Color.AQUA).location(this.snowball.getLocation()).count(3).spawn();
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
}
