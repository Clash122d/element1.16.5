// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.elementcraft;

import org.bukkit.projectiles.ProjectileSource;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.water.SnowballShootConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class SnowballShoot extends WaterAbility implements Upgradeable
{
    Snowball snowball;
    int level;
    double velocityMultiplier;
    int damage;
    int slownessLevel;
    int slownessDuration;
    long cooldown;
    
    public SnowballShoot(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.velocityMultiplier = this.getSkillConfig().getVelocityMultiplier();
        this.damage = this.getSkillConfig().getDamage(this.level);
        this.slownessLevel = this.getSkillConfig().getSlownessLevel(this.level);
        this.slownessDuration = this.getSkillConfig().getSlownessDuration();
        this.cooldown = this.getSkillConfig().getCooldown();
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
        return true;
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
    public SkillType getSkillType() {
        return SkillType.A;
    }
    
    @Override
    public SnowballShootConfig getSkillConfig() {
        return SnowballShootConfig.getInstance();
    }
}
