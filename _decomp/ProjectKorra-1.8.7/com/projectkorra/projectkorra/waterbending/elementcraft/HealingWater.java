// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.water.HealingWaterConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.destroystokyo.paper.ParticleBuilder;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Entity;
import org.bukkit.configuration.ConfigurationSection;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class HealingWater extends WaterAbility implements Upgradeable
{
    int level;
    Player healingTarget;
    int distance;
    long duration;
    double totalHealAmount;
    double health;
    long cooldown;
    long startHealing;
    long healInterval;
    int totalTicks;
    double healPerTick;
    int currentTick;
    boolean selfHealing;
    
    public HealingWater(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.totalHealAmount = this.getSkillConfig().getHealAmount(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.healInterval = 500L;
        this.currentTick = 0;
        this.selfHealing = this.getSkillConfig().isSelfHeal(this.level);
        final ConfigurationSection config = (ConfigurationSection)CoreAbility.getConfig();
        this.distance = config.getInt("Abilities.Water.HealingWater.Distance", 9);
        this.health = config.getDouble("Abilities.Water.HealingWater.Health", 3.0);
        final Entity targetEntity = player.getTargetEntity(this.distance);
        if (targetEntity instanceof final Player target) {
            this.healingTarget = target;
        }
        else {
            if (!this.selfHealing) {
                return;
            }
            this.healingTarget = player;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.totalTicks = (int)(this.duration / this.healInterval);
        this.healPerTick = this.totalHealAmount / this.totalTicks;
        if (this.totalTicks <= 0) {
            this.totalTicks = 1;
            this.healPerTick = this.totalHealAmount;
        }
        this.startHealing = System.currentTimeMillis();
        this.healTick();
        this.start();
    }
    
    private void healTick() {
        if (!this.healingTarget.isValid()) {
            this.remove();
            return;
        }
        final double currentHealth = this.healingTarget.getHealth();
        final double maxHealth = this.healingTarget.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue();
        final double newHealth = Math.min(currentHealth + this.healPerTick, maxHealth);
        this.healingTarget.setHealth(newHealth);
        final Location particleLocation = this.healingTarget.getLocation().add(0.0, 1.0, 0.0);
        final ParticleBuilder particle = Particle.HEART.builder().location(particleLocation);
        particle.offset(0.3, 0.3, 0.3).count(2).spawn();
        Particle.FALLING_WATER.builder().location(particleLocation).offset(0.5, 0.2, 0.5).count(5).spawn();
        ++this.currentTick;
    }
    
    @Override
    public void progress() {
        final long currentTime = System.currentTimeMillis();
        final boolean isExpired = currentTime >= this.startHealing + this.duration;
        if (isExpired || this.currentTick >= this.totalTicks) {
            this.remove();
            return;
        }
        if (!this.healingTarget.isValid()) {
            this.remove();
            return;
        }
        final long elapsedTime = currentTime - this.startHealing;
        final int expectedTick = (int)(elapsedTime / this.healInterval) + 1;
        if (expectedTick > this.currentTick && this.currentTick < this.totalTicks) {
            this.healTick();
        }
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
        return this.healingTarget.getLocation();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.H;
    }
    
    @Override
    public HealingWaterConfig getSkillConfig() {
        return HealingWaterConfig.getInstance();
    }
}
