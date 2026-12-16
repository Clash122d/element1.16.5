// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.air.AirDashConfig;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import java.util.List;
import com.projectkorra.projectkorra.util.Expireable;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirDash extends AirAbility implements Upgradeable
{
    int level;
    double range;
    double damage;
    double damageRange;
    long cooldown;
    Expireable moving;
    List<Entity> affected;
    
    public AirDash(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.range = this.getSkillConfig().getDistance(this.level);
        this.damage = this.getSkillConfig().getDamage(this.level);
        this.damageRange = 1.75;
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.affected = new ArrayList<Entity>();
        if (!this.trySetCooldown()) {
            return;
        }
        this.start();
    }
    
    @Override
    public void progress() {
        if (this.moving == null) {
            final Vector direction = this.player.getLocation().getDirection();
            direction.setY(Math.min(Math.abs(direction.getY()), 0.1) * Math.signum(direction.getY()));
            this.player.setVelocity(direction.clone().multiply(this.range));
            this.moving = new Expireable(200L, System.currentTimeMillis());
        }
        if (!this.moving.isExpired()) {
            AirAbility.playAirbendingParticles(this.player.getLocation(), 20);
            GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), this.damageRange).forEach(entity -> {
                if (entity != this.player) {
                    if (!this.affected.contains(entity)) {
                        DamageHandler.damageEntity(entity, this.damage, this);
                        this.affected.add(entity);
                    }
                }
            });
            return;
        }
        this.remove();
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
    public AirDashConfig getSkillConfig() {
        return AirDashConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.F;
    }
}
