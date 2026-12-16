// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.chiblock.UppercutConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import org.bukkit.Location;
import java.util.Iterator;
import java.util.List;
import org.bukkit.Sound;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Color;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Particle;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class Uppercut extends ChiAbility implements Upgradeable
{
    private final int level;
    private final double damage;
    private final double knockupHeight;
    private final int slownessDuration;
    private final int slownessLevel;
    private final double range;
    private final long cooldown;
    private final Particle.DustOptions whiteDust;
    
    public Uppercut(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.damage = this.getSkillConfig().getDamage(this.level);
        this.knockupHeight = this.getSkillConfig().getKnockupHeight(this.level);
        this.slownessDuration = this.getSkillConfig().getSlownessDuration(this.level);
        this.slownessLevel = this.getSkillConfig().getSlownessLevel(this.level);
        this.range = this.getSkillConfig().getRange(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.whiteDust = new Particle.DustOptions(Color.WHITE, 1.0f);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "Uppercut", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.performUppercut();
        this.remove();
    }
    
    private void performUppercut() {
        final List<Entity> entities = GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), this.range);
        LivingEntity target = null;
        double closestDistance = Double.MAX_VALUE;
        for (final Entity entity : entities) {
            if (entity instanceof LivingEntity && !entity.equals(this.player)) {
                final double distance = entity.getLocation().distance(this.player.getLocation());
                if (distance >= closestDistance) {
                    continue;
                }
                closestDistance = distance;
                target = (LivingEntity)entity;
            }
        }
        if (target == null) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this, target.getLocation())) {
            return;
        }
        target.damage(this.damage, (Entity)this.player);
        final Vector knockupVector = new Vector(0.0, this.knockupHeight, 0.0);
        target.setVelocity(knockupVector);
        final PotionEffect slownessEffect = new PotionEffect(PotionEffectType.SLOW, this.slownessDuration * 20, this.slownessLevel - 1, false, true);
        target.addPotionEffect(slownessEffect);
        this.createUppercutEffect(target.getLocation());
        target.getWorld().playSound(target.getLocation(), Sound.ENTITY_PLAYER_ATTACK_STRONG, 1.0f, 1.2f);
        target.getWorld().playSound(target.getLocation(), Sound.ENTITY_BAT_TAKEOFF, 1.0f, 0.8f);
    }
    
    private void createUppercutEffect(final Location location) {
        final Location effectLoc = location.add(0.0, 1.0, 0.0);
        for (int i = 0; i < 20; ++i) {
            final double angle = Math.random() * 2.0 * 3.141592653589793;
            final double pitch = Math.random() * 3.141592653589793;
            final double radius = Math.random() * 1.5 + 0.5;
            final Location particleLoc = effectLoc.clone().add(Math.cos(angle) * Math.sin(pitch) * radius, Math.cos(pitch) * radius * 0.3 + 0.5, Math.sin(angle) * Math.sin(pitch) * radius);
            Particle.REDSTONE.builder().color(this.whiteDust.getColor()).location(particleLoc).count(1).spawn();
        }
        Particle.EXPLOSION_NORMAL.builder().location(effectLoc).count(5).offset(0.5, 0.5, 0.5).spawn();
        Particle.CLOUD.builder().location(effectLoc).count(10).offset(0.8, 0.3, 0.8).extra(0.1).spawn();
    }
    
    @Override
    public void progress() {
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
        return SkillType.C;
    }
    
    @Override
    public UppercutConfig getSkillConfig() {
        return UppercutConfig.getInstance();
    }
}
