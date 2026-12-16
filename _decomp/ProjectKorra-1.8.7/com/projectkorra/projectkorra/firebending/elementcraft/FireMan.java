// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import java.util.Objects;
import lombok.Generated;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.fire.FireManConfig;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Iterator;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.Boid;
import java.util.List;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireMan extends FireAbility implements Upgradeable
{
    int level;
    private final long cooldown;
    private final int maximumTick;
    private final int amount = 20;
    private final double damagePerTick;
    private final int fireTicks;
    private final double range = 9.0;
    private final float coneAngle;
    private final List<Boid> boids;
    private int tick;
    
    public FireMan(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown();
        this.maximumTick = this.getSkillConfig().getStreamTicks(this.level);
        this.damagePerTick = this.getSkillConfig().getDps(this.level);
        this.fireTicks = this.getSkillConfig().getFireTicks(this.level);
        this.coneAngle = (float)Math.toRadians(22.5);
        this.boids = new ArrayList<Boid>();
        if (GeneralMethods.isRegionProtectedFromBuild(player, "FireMan", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        player.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_DIGGING, this.maximumTick, 1));
        this.spawnConeRays();
        this.start();
    }
    
    @Override
    public void progress() {
        final boolean isExpired = this.tick >= this.maximumTick;
        final boolean isChanged = !(this.getBendingPlayer().getBoundAbility() instanceof FireMan);
        if (isExpired || isChanged) {
            this.remove();
            this.player.removePotionEffect(PotionEffectType.SLOW_DIGGING);
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "FireMan", this.player.getLocation())) {
            this.remove();
            this.player.removePotionEffect(PotionEffectType.SLOW_DIGGING);
            return;
        }
        if (this.tick % 5 == 0) {
            FireAbility.playFirebendingSound(this.player.getLocation());
        }
        if (this.tick % 2 == 0) {
            this.spawnConeRays();
        }
        Boid b = null;
        this.boids.removeIf(b -> b.getTicksLived() > this.maximumTick);
        final Iterator<Boid> iterator = this.boids.iterator();
        while (iterator.hasNext()) {
            b = iterator.next();
            b.update();
            b.show();
        }
        if (this.tick % 10 == 0) {
            this.applyConeDamage();
        }
        ++this.tick;
    }
    
    private void spawnConeRays() {
        final Location eye = this.player.getEyeLocation();
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "FireMan", eye)) {
            return;
        }
        final Vector baseDir = eye.getDirection().clone();
        for (int i = 0; i < 20; ++i) {
            final double yawOffset = ThreadLocalRandom.current().nextDouble(-this.coneAngle, this.coneAngle);
            final double pitchOffset = ThreadLocalRandom.current().nextDouble(-this.coneAngle, this.coneAngle);
            Vector dir = baseDir.clone();
            dir = GeneralMethods.rotateXZ(dir, yawOffset);
            dir = GeneralMethods.rotateYZ(dir, pitchOffset);
            this.boids.add(new Boid(this.player, this, eye.clone(), dir, this.damagePerTick, 9.0));
        }
    }
    
    private void applyConeDamage() {
        final Location eye = this.player.getEyeLocation();
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "FireMan", eye)) {
            return;
        }
        final Vector look = eye.getDirection();
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(eye, 9.0)) {
            if (e instanceof final LivingEntity le) {
                if (e.getUniqueId().equals(this.player.getUniqueId())) {
                    continue;
                }
                if (GeneralMethods.isRegionProtectedFromBuild(this.player, "FireMan", e.getLocation())) {
                    continue;
                }
                final Vector toEntity = e.getLocation().toVector().subtract(eye.toVector());
                if (toEntity.angle(look) > this.coneAngle || GeneralMethods.isObstructed(eye, e.getLocation())) {
                    continue;
                }
                DamageHandler.damageEntity((Entity)le, this.damagePerTick, this);
                le.setFireTicks(this.fireTicks);
            }
        }
    }
    
    @Override
    public void remove() {
        if (this.player != null && this.player.isOnline()) {
            this.player.removePotionEffect(PotionEffectType.SLOW_DIGGING);
        }
        super.remove();
    }
    
    public Location getRightSide(final Location location, final double distance) {
        final Vector dir = this.player.getLocation().getDirection();
        final Vector rightTmpVec = new Vector(-dir.getZ(), 0.0, dir.getX());
        rightTmpVec.normalize();
        rightTmpVec.multiply(distance);
        return location.clone().add(rightTmpVec);
    }
    
    public Location getLeftSide(final Location location, final double distance) {
        final Vector dir = this.player.getLocation().getDirection();
        final Vector leftTmpVec = new Vector(dir.getZ(), 0.0, -dir.getX());
        leftTmpVec.normalize();
        leftTmpVec.multiply(distance);
        return location.clone().add(leftTmpVec);
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public String getName() {
        return "FireMan";
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public FireManConfig getSkillConfig() {
        return FireManConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.E;
    }
    
    @Generated
    public int getLevel() {
        return this.level;
    }
    
    @Generated
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public int getMaximumTick() {
        return this.maximumTick;
    }
    
    @Generated
    public int getAmount() {
        Objects.requireNonNull(this);
        return 20;
    }
    
    @Generated
    public double getDamagePerTick() {
        return this.damagePerTick;
    }
    
    @Generated
    public int getFireTicks() {
        return this.fireTicks;
    }
    
    @Generated
    public double getRange() {
        Objects.requireNonNull(this);
        return 9.0;
    }
    
    @Generated
    public float getConeAngle() {
        return this.coneAngle;
    }
    
    @Generated
    public List<Boid> getBoids() {
        return this.boids;
    }
    
    @Generated
    public int getTick() {
        return this.tick;
    }
    
    @Generated
    public void setLevel(final int level) {
        this.level = level;
    }
    
    @Generated
    public void setTick(final int tick) {
        this.tick = tick;
    }
}
