// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.air.AirPushConfig;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.configuration.ConfigurationSection;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.HashSet;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import java.util.Set;
import org.bukkit.Location;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirPush extends AirAbility implements Upgradeable
{
    int level;
    private Location location;
    private long cooldown;
    private int knockback;
    private double range;
    private double currentRange;
    Set<Entity> affectedEntities;
    
    public AirPush(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.knockback = this.getSkillConfig().getKnockback(this.level);
        this.currentRange = 1.0;
        this.affectedEntities = new HashSet<Entity>();
        this.setFields();
        this.location = player.getLocation();
        if (!this.trySetCooldown()) {
            return;
        }
        this.start();
    }
    
    public void setFields() {
        final ConfigurationSection config = (ConfigurationSection)CoreAbility.getConfig();
        this.cooldown = config.getLong("Abilities.Air.AirPush.Cooldown", 20000L);
        this.range = config.getDouble("Abilities.Air.AirPush.Range", 10.0);
    }
    
    @Override
    public void progress() {
        if (this.currentRange > this.range) {
            this.remove();
            return;
        }
        for (int angle = 0; angle < 360; angle += 4) {
            final double radians = Math.toRadians(angle);
            final double sin = Math.sin(radians);
            final double cos = Math.cos(radians);
            AirAbility.playAirbendingParticles(this.location.clone().add(sin * this.currentRange, 0.0, cos * this.currentRange), 1);
        }
        GeneralMethods.getEntitiesAroundPoint(this.location, this.currentRange).forEach(entity -> {
            if (entity == this.player) {
                return;
            }
            else {
                if (this.affectedEntities.add(entity)) {
                    entity.setVelocity(entity.getLocation().subtract(this.location.clone()).toVector().setY(0).normalize().multiply(this.knockback).setY(1));
                }
                return;
            }
        });
        ++this.currentRange;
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
        return this.location;
    }
    
    @Override
    public AirPushConfig getSkillConfig() {
        return AirPushConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.E;
    }
}
