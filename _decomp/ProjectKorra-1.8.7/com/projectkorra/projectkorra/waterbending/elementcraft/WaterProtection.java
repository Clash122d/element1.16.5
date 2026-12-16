// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.water.WaterProtectionConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import org.bukkit.Location;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import java.util.Set;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WaterProtection extends WaterAbility implements Upgradeable
{
    int level;
    final Set<EntityDamageEvent.DamageCause> protectableCauses;
    long duration;
    long cooldown;
    long startProtecting;
    double currentBarrierY;
    long fullViewed;
    
    public WaterProtection(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.protectableCauses = Set.of(EntityDamageEvent.DamageCause.ENTITY_ATTACK, EntityDamageEvent.DamageCause.ENTITY_SWEEP_ATTACK, EntityDamageEvent.DamageCause.PROJECTILE, EntityDamageEvent.DamageCause.CUSTOM);
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.currentBarrierY = 2.0;
        if (!this.trySetCooldown()) {
            return;
        }
        this.startProtecting = System.currentTimeMillis();
        this.start();
    }
    
    public boolean tryProtect(final EntityDamageEvent event) {
        if (!this.protectableCauses.contains(event.getCause())) {
            return false;
        }
        this.remove();
        return true;
    }
    
    @Override
    public void progress() {
        final boolean isExpired = this.startProtecting + this.duration <= System.currentTimeMillis();
        if (isExpired) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.fullViewed < 500L) {
            return;
        }
        if (Bukkit.getCurrentTick() % 2 != 0) {
            return;
        }
        if (this.currentBarrierY < 0.0) {
            this.currentBarrierY = 2.0;
            this.fullViewed = System.currentTimeMillis();
            return;
        }
        final Location location = this.player.getLocation().add(0.0, this.currentBarrierY, 0.0);
        for (int degrees = 0; degrees < 360; degrees += 18) {
            Particle.REDSTONE.builder().color(Color.AQUA).location(location.clone().add(Math.cos(degrees), 0.0, Math.sin(degrees))).count(0).spawn();
        }
        this.currentBarrierY -= 0.5;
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
    
    @Override
    public SkillType getSkillType() {
        return SkillType.D;
    }
    
    @Override
    public WaterProtectionConfig getSkillConfig() {
        return WaterProtectionConfig.getInstance();
    }
}
