// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending;

import lombok.Generated;
import org.bukkit.util.Vector;
import java.util.Iterator;
import java.awt.Color;
import com.projectkorra.projectkorra.command.Commands;
import org.bukkit.entity.Entity;
import org.bukkit.Material;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.attribute.Attribute;
import java.util.Map;
import java.util.Random;
import com.projectkorra.projectkorra.ability.AirAbility;

public class Tornado extends AirAbility
{
    private final long cooldown;
    private final long duration;
    private final Random random;
    private final Map<Integer, Integer> angles;
    private int numberOfStreams;
    private int particleCount;
    @Attribute("Speed")
    private double speed;
    @Attribute("Height")
    private double maxHeight;
    @Attribute("Power")
    private double playerPushFactor;
    @Attribute("Radius")
    private double radius;
    @Attribute("Range")
    private double range;
    private double npcPushFactor;
    private double currentHeight;
    private double currentRadius;
    private int redParticlesChance;
    private Location origin;
    
    public Tornado(final Player player) {
        super(player);
        final String name = this.getName();
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Air." + name + ".Cooldown");
        this.duration = CoreAbility.getConfig().getLong("Abilities.Air." + name + ".Duration");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Air." + name + ".Range");
        (this.origin = player.getTargetBlock((Set)null, (int)this.range).getLocation()).setY(this.origin.getY() - 0.1 * this.currentHeight);
        this.maxHeight = CoreAbility.getConfig().getDouble("Abilities.Air." + name + ".Height");
        this.playerPushFactor = CoreAbility.getConfig().getDouble("Abilities.Air." + name + ".PlayerPushFactor");
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Air." + name + ".Radius");
        this.npcPushFactor = CoreAbility.getConfig().getDouble("Abilities.Air." + name + ".NpcPushFactor");
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Air." + name + ".Speed");
        this.redParticlesChance = CoreAbility.getConfig().getInt("Abilities.Air." + name + ".RedParticlesChance");
        this.particleCount = CoreAbility.getConfig().getInt("Abilities.Air." + name + ".ParticleCount");
        this.numberOfStreams = (int)(0.3 * this.maxHeight);
        this.currentHeight = 2.0;
        this.currentRadius = this.currentHeight / this.maxHeight * this.radius;
        this.random = new Random();
        this.angles = new ConcurrentHashMap<Integer, Integer>();
        int angle = 0;
        for (int i = 0; i <= this.maxHeight; i += (int)this.maxHeight / this.numberOfStreams) {
            this.angles.put(i, angle);
            angle += 90;
            if (angle == 360) {
                angle = 0;
            }
        }
        ProjectKorra.flightHandler.createInstance(player, this.getName());
        player.setAllowFlight(true);
        this.start();
    }
    
    @Override
    public void progress() {
        if (this.player.getEyeLocation().getBlock().isLiquid() || !this.player.isSneaking() || !this.bPlayer.canBend(this)) {
            this.bPlayer.addCooldown(this);
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this, this.origin)) {
            this.remove();
            return;
        }
        if (this.duration != 0L && this.getStartTime() + this.duration <= System.currentTimeMillis()) {
            this.bPlayer.addCooldown(this);
            this.remove();
            return;
        }
        this.rotateTornado();
    }
    
    @Override
    public void remove() {
        super.remove();
        ProjectKorra.flightHandler.removeInstance(this.player, this.getName());
    }
    
    private void rotateTornado() {
        this.origin = this.player.getTargetBlock((Set)null, (int)this.range).getLocation();
        final double timefactor = this.currentHeight / this.maxHeight;
        this.currentRadius = timefactor * this.radius;
        if (this.origin.getBlock().getType() != Material.AIR && this.origin.getBlock().getType() != Material.BARRIER) {
            this.origin.setY(this.origin.getY() - 0.1 * this.currentHeight);
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.origin, this.currentHeight)) {
                if (GeneralMethods.isRegionProtectedFromBuild(this, entity.getLocation())) {
                    continue;
                }
                final double y = entity.getLocation().getY();
                if (y <= this.origin.getY() || y >= this.origin.getY() + this.currentHeight) {
                    continue;
                }
                final double factor = (y - this.origin.getY()) / this.currentHeight;
                final Location testloc = new Location(this.origin.getWorld(), this.origin.getX(), y, this.origin.getZ());
                if (!testloc.getWorld().equals(entity.getWorld()) || testloc.distance(entity.getLocation()) >= this.currentRadius * factor) {
                    continue;
                }
                double angle = 100.0;
                double vy = 0.7 * this.npcPushFactor;
                angle = Math.toRadians(angle);
                final double x = entity.getLocation().getX() - this.origin.getX();
                final double z = entity.getLocation().getZ() - this.origin.getZ();
                final double mag = Math.sqrt(x * x + z * z);
                double vx = (x * Math.cos(angle) - z * Math.sin(angle)) / mag;
                double vz = (x * Math.sin(angle) + z * Math.cos(angle)) / mag;
                if (entity instanceof Player) {
                    vy = 0.05 * this.playerPushFactor;
                }
                if (entity.getEntityId() == this.player.getEntityId()) {
                    final Vector direction = this.player.getEyeLocation().getDirection().clone().normalize();
                    vx = direction.getX();
                    vz = direction.getZ();
                    final Location playerloc = this.player.getLocation();
                    final double py = playerloc.getY();
                    final double oy = this.origin.getY();
                    final double dy = py - oy;
                    if (dy >= this.currentHeight * 0.95) {
                        vy = 0.0;
                    }
                    else if (dy >= this.currentHeight * 0.85) {
                        vy = 6.0 * (0.95 - dy / this.currentHeight);
                    }
                    else {
                        vy = 0.6;
                    }
                }
                if (entity instanceof Player && Commands.invincible.contains(entity.getName())) {
                    continue;
                }
                final Vector velocity = entity.getVelocity();
                velocity.setX(vx);
                velocity.setZ(vz);
                velocity.setY(vy);
                velocity.multiply(timefactor);
                GeneralMethods.setVelocity(entity, velocity);
                entity.setFallDistance(0.0f);
                AirAbility.breakBreathbendingHold(entity);
                if (!(entity instanceof Player)) {
                    continue;
                }
                ProjectKorra.flightHandler.createInstance((Player)entity, 50L, this.getName());
            }
            for (final int i : this.angles.keySet()) {
                double angle2 = this.angles.get(i);
                angle2 = Math.toRadians(angle2);
                final double y2 = this.origin.getY() + timefactor * i;
                final double factor2 = i / this.currentHeight;
                final double x2 = this.origin.getX() + timefactor * factor2 * this.currentRadius * Math.cos(angle2);
                final double z2 = this.origin.getZ() + timefactor * factor2 * this.currentRadius * Math.sin(angle2);
                final Location effect = new Location(this.origin.getWorld(), x2, y2, z2);
                if (!GeneralMethods.isRegionProtectedFromBuild(this, effect)) {
                    AirAbility.playAirbendingParticles(effect, this.particleCount);
                    if (this.random.nextInt(100) < this.redParticlesChance) {
                        for (int k = 0; k < this.particleCount; ++k) {
                            GeneralMethods.displayColoredParticle(effect.clone(), Color.RED, 0.3f, 0.3f, 0.3f);
                        }
                    }
                    if (this.random.nextInt(20) == 0) {
                        AirAbility.playAirbendingSound(effect);
                    }
                }
                this.angles.put(i, this.angles.get(i) + 25 * (int)this.speed);
            }
        }
        this.currentHeight = ((this.currentHeight > this.maxHeight) ? this.maxHeight : (this.currentHeight + 1.0));
    }
    
    @Override
    public String getName() {
        return "Tornado";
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
    public Map<Integer, Integer> getAngles() {
        return this.angles;
    }
    
    @Generated
    public int getNumberOfStreams() {
        return this.numberOfStreams;
    }
    
    @Generated
    public int getParticleCount() {
        return this.particleCount;
    }
    
    @Generated
    public double getSpeed() {
        return this.speed;
    }
    
    @Generated
    public double getMaxHeight() {
        return this.maxHeight;
    }
    
    @Generated
    public double getPlayerPushFactor() {
        return this.playerPushFactor;
    }
    
    @Generated
    public double getRadius() {
        return this.radius;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public double getNpcPushFactor() {
        return this.npcPushFactor;
    }
    
    @Generated
    public double getCurrentHeight() {
        return this.currentHeight;
    }
    
    @Generated
    public double getCurrentRadius() {
        return this.currentRadius;
    }
    
    @Generated
    public int getRedParticlesChance() {
        return this.redParticlesChance;
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public void setNumberOfStreams(final int numberOfStreams) {
        this.numberOfStreams = numberOfStreams;
    }
    
    @Generated
    public void setParticleCount(final int particleCount) {
        this.particleCount = particleCount;
    }
    
    @Generated
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
    
    @Generated
    public void setMaxHeight(final double maxHeight) {
        this.maxHeight = maxHeight;
    }
    
    @Generated
    public void setPlayerPushFactor(final double playerPushFactor) {
        this.playerPushFactor = playerPushFactor;
    }
    
    @Generated
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    @Generated
    public void setRange(final double range) {
        this.range = range;
    }
    
    @Generated
    public void setNpcPushFactor(final double npcPushFactor) {
        this.npcPushFactor = npcPushFactor;
    }
    
    @Generated
    public void setCurrentHeight(final double currentHeight) {
        this.currentHeight = currentHeight;
    }
    
    @Generated
    public void setCurrentRadius(final double currentRadius) {
        this.currentRadius = currentRadius;
    }
    
    @Generated
    public void setRedParticlesChance(final int redParticlesChance) {
        this.redParticlesChance = redParticlesChance;
    }
    
    @Generated
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
}
