// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending;

import lombok.Generated;
import java.util.Set;
import org.bukkit.util.Vector;
import java.awt.Color;
import org.bukkit.Effect;
import org.bukkit.Material;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.command.Commands;
import com.projectkorra.projectkorra.avatar.AvatarState;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import java.util.Iterator;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.attribute.Attribute;
import java.util.HashMap;
import java.util.Random;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirShield extends AirAbility
{
    private final long cooldown;
    private final long duration;
    private final Random random;
    private final HashMap<Integer, Integer> angles;
    private boolean isToggledByAvatarState;
    @Attribute("Radius")
    private double maxRadius;
    @Attribute("Radius")
    private double radius;
    @Attribute("Speed")
    private double speed;
    private int streams;
    private int particles;
    private double power;
    private int redParticlesChance;
    
    public AirShield(final Player player) {
        super(player);
        final String name = this.getName();
        this.maxRadius = CoreAbility.getConfig().getDouble("Abilities.Air." + name + ".Radius");
        this.isToggledByAvatarState = CoreAbility.getConfig().getBoolean("Abilities.Avatar.AvatarState.Air." + name + ".IsAvatarStateToggle");
        this.radius = this.maxRadius;
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Air." + name + ".Cooldown");
        this.duration = CoreAbility.getConfig().getLong("Abilities.Air." + name + ".Duration");
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Air." + name + ".Speed");
        this.streams = CoreAbility.getConfig().getInt("Abilities.Air." + name + ".Streams");
        this.particles = CoreAbility.getConfig().getInt("Abilities.Air." + name + ".Particles");
        this.power = CoreAbility.getConfig().getInt("Abilities.Air." + name + ".Power");
        this.redParticlesChance = CoreAbility.getConfig().getInt("Abilities.Air." + name + ".RedParticlesChance");
        this.random = new Random();
        this.angles = new HashMap<Integer, Integer>();
        final CoreAbility ability = CoreAbility.getAbility(player, (Class<CoreAbility>)this.getClass());
        if (this.bPlayer.isAvatarState() && ability != null && this.isToggledByAvatarState) {
            ability.remove();
            return;
        }
        int angle = 0;
        for (int di = (int)(this.maxRadius * 2.0 / this.streams), i = -(int)this.maxRadius + di; i < (int)this.maxRadius; i += di) {
            this.angles.put(i, angle);
            angle += 90;
            if (angle == 360) {
                angle = 0;
            }
        }
        this.start();
    }
    
    @Deprecated
    public static boolean isWithinShield(final Location loc) {
        for (final AirShield airShield : CoreAbility.getAbilitiesSuper(AirShield.class, AirShieldAdm.class)) {
            if (!airShield.getPlayer().getWorld().equals(loc.getWorld())) {
                return false;
            }
            if (airShield.getPlayer().getLocation().distanceSquared(loc) <= airShield.getRadius() * airShield.getRadius()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void progress() {
        if (this.player.getEyeLocation().getBlock().isLiquid()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.isAvatarState() || !this.isToggledByAvatarState) {
            if (!this.player.isSneaking() || !this.bPlayer.canBend(this)) {
                this.bPlayer.addCooldown(this);
                this.remove();
                return;
            }
            if (this.duration != 0L && this.getStartTime() + this.duration <= System.currentTimeMillis()) {
                this.bPlayer.addCooldown(this);
                this.remove();
                return;
            }
        }
        else if (!this.bPlayer.canBendIgnoreBinds(this)) {
            this.remove();
            return;
        }
        this.rotateShield();
    }
    
    private void rotateShield() {
        final Location origin = this.player.getLocation();
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(origin, this.radius)) {
            if (GeneralMethods.isRegionProtectedFromBuild(this.player, "AirShield", entity.getLocation())) {
                continue;
            }
            if (origin.distanceSquared(entity.getLocation()) <= 4.0) {
                continue;
            }
            double angle = 50.0;
            angle = Math.toRadians(angle);
            final double x = entity.getLocation().getX() - origin.getX();
            final double z = entity.getLocation().getZ() - origin.getZ();
            final double mag = Math.sqrt(x * x + z * z);
            double vx = (x * Math.cos(angle) - z * Math.sin(angle)) / mag;
            double vz = (x * Math.sin(angle) + z * Math.cos(angle)) / mag;
            vx *= this.power;
            vz *= this.power;
            final Vector velocity = entity.getVelocity();
            if (this.bPlayer.isAvatarState()) {
                velocity.setX(AvatarState.getValue(vx));
                velocity.setZ(AvatarState.getValue(vz));
            }
            else {
                velocity.setX(vx);
                velocity.setZ(vz);
            }
            if (entity instanceof Player && Commands.invincible.contains(entity.getName())) {
                continue;
            }
            velocity.multiply(0.5);
            GeneralMethods.setVelocity(entity, velocity);
            entity.setFallDistance(0.0f);
        }
        for (final Block testblock : GeneralMethods.getBlocksAroundPoint(this.player.getLocation(), this.radius)) {
            if (testblock.getType() == Material.FIRE) {
                testblock.setType(Material.AIR);
                testblock.getWorld().playEffect(testblock.getLocation(), Effect.EXTINGUISH, 0);
            }
        }
        final Set<Integer> keys = this.angles.keySet();
        for (final int i : keys) {
            final double factor = this.radius / this.maxRadius;
            double angle2 = this.angles.get(i);
            angle2 = Math.toRadians(angle2);
            final double y = origin.getY() + factor * i;
            final double f = Math.sqrt(1.0 - factor * factor * (i / this.radius) * (i / this.radius));
            final double x2 = origin.getX() + this.radius * Math.cos(angle2) * f;
            final double z2 = origin.getZ() + this.radius * Math.sin(angle2) * f;
            final Location effect = new Location(origin.getWorld(), x2, y, z2);
            if (!GeneralMethods.isRegionProtectedFromBuild(this, effect)) {
                AirAbility.playAirbendingParticles(effect, this.particles);
                if (this.random.nextInt(100) < this.redParticlesChance) {
                    for (int k = 0; k < this.particles; ++k) {
                        GeneralMethods.displayColoredParticle(effect.clone(), Color.RED);
                    }
                }
                if (this.random.nextInt(4) == 0) {
                    AirAbility.playAirbendingSound(effect);
                }
            }
            this.angles.put(i, this.angles.get(i) + (int)this.speed);
        }
        if (this.radius < this.maxRadius) {
            this.radius += 0.3;
        }
        if (this.radius > this.maxRadius) {
            this.radius = this.maxRadius;
        }
    }
    
    @Override
    public String getName() {
        return "AirShield";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public double getCollisionRadius() {
        return this.getRadius();
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    public Random getRandom() {
        return this.random;
    }
    
    @Generated
    public HashMap<Integer, Integer> getAngles() {
        return this.angles;
    }
    
    @Generated
    public boolean isToggledByAvatarState() {
        return this.isToggledByAvatarState;
    }
    
    @Generated
    public double getMaxRadius() {
        return this.maxRadius;
    }
    
    @Generated
    public double getRadius() {
        return this.radius;
    }
    
    @Generated
    public double getSpeed() {
        return this.speed;
    }
    
    @Generated
    public int getStreams() {
        return this.streams;
    }
    
    @Generated
    public int getParticles() {
        return this.particles;
    }
    
    @Generated
    public double getPower() {
        return this.power;
    }
    
    @Generated
    public int getRedParticlesChance() {
        return this.redParticlesChance;
    }
    
    @Generated
    public void setToggledByAvatarState(final boolean isToggledByAvatarState) {
        this.isToggledByAvatarState = isToggledByAvatarState;
    }
    
    @Generated
    public void setMaxRadius(final double maxRadius) {
        this.maxRadius = maxRadius;
    }
    
    @Generated
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    @Generated
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
    
    @Generated
    public void setStreams(final int streams) {
        this.streams = streams;
    }
    
    @Generated
    public void setParticles(final int particles) {
        this.particles = particles;
    }
    
    @Generated
    public void setPower(final double power) {
        this.power = power;
    }
    
    @Generated
    public void setRedParticlesChance(final int redParticlesChance) {
        this.redParticlesChance = redParticlesChance;
    }
}
