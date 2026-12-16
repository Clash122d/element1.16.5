// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.airbending;

import com.jedk1.jedcore.JedCore;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.airbending.AirSpout;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.entity.Entity;
import com.jedk1.jedcore.collision.CollisionDetector;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirGlide extends AirAbility implements AddonAbility
{
    private boolean requireGround;
    private double speed;
    private double fallSpeed;
    private int particles;
    private boolean airspout;
    private long cooldown;
    private long duration;
    private long lastCooldown;
    private boolean progressing;
    private Location oldLocation;
    private int ticks;
    private int speedViolations;
    private static final double MAX_SPEED_PER_TICK = 0.3;
    private static final int MAX_SPEED_VIOLATIONS_PER_SECOND = 7;
    
    public AirGlide(final Player player) {
        super(player);
        this.ticks = 0;
        this.speedViolations = 0;
        final AirGlide ag = (AirGlide)getAbility(player, (Class)AirGlide.class);
        if (ag != null) {
            ag.remove();
            return;
        }
        if (this.bPlayer.isOnCooldown((Ability)this) || CollisionDetector.isOnGround((Entity)player)) {
            return;
        }
        this.setFields();
        this.progressing = true;
        this.oldLocation = player.getLocation();
        this.start();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.speed = config.getDouble("Abilities.Air.AirGlide.Speed");
        this.fallSpeed = config.getDouble("Abilities.Air.AirGlide.FallSpeed");
        this.particles = config.getInt("Abilities.Air.AirGlide.Particles");
        this.airspout = config.getBoolean("Abilities.Air.AirGlide.AllowAirSpout");
        this.cooldown = config.getLong("Abilities.Air.AirGlide.Cooldown");
        this.duration = config.getLong("Abilities.Air.AirGlide.Duration");
        this.requireGround = (config.getBoolean("Abilities.Air.AirGlide.RequireGround") && this.cooldown > 0L);
    }
    
    public void progress() {
        final long time = System.currentTimeMillis();
        if (this.progressing) {
            this.update(time);
            return;
        }
        if (this.player.isDead() || !this.player.isOnline()) {
            this.requireGround = false;
            this.remove();
            return;
        }
        if (CollisionDetector.isOnGround((Entity)this.player)) {
            this.requireGround = false;
            this.remove();
            return;
        }
        if (time > this.lastCooldown + this.cooldown / 2L) {
            this.bPlayer.addCooldown((Ability)this);
            this.lastCooldown = time;
        }
    }
    
    private void update(final long time) {
        if (this.duration > 0L && time >= this.getStartTime() + this.duration) {
            this.remove();
            return;
        }
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!hasAbility(this.player, (Class)AirGlide.class)) {
            this.remove();
            return;
        }
        if ((this.airspout && hasAbility(this.player, (Class)AirSpout.class)) || !this.hasAirGlide()) {
            this.remove();
            return;
        }
        final Location oldLocation = this.oldLocation;
        final Location newLocation = this.player.getLocation();
        this.oldLocation = newLocation;
        if (distanceSquared(oldLocation, newLocation) > 0.3) {
            ++this.speedViolations;
        }
        ++this.ticks;
        if (this.ticks >= 20) {
            this.ticks = 0;
            if (this.speedViolations > 7) {
                this.bPlayer.addCooldown((Ability)this);
                this.remove();
                return;
            }
            this.speedViolations = 0;
        }
        if (!this.player.isOnGround()) {
            final Location firstLocation = this.player.getEyeLocation();
            final Vector directionVector = firstLocation.getDirection().normalize();
            final double distanceFromPlayer = this.speed;
            final Vector shootFromPlayer = new Vector(directionVector.getX() * distanceFromPlayer, -this.fallSpeed, directionVector.getZ() * distanceFromPlayer);
            firstLocation.add(shootFromPlayer.getX(), shootFromPlayer.getY(), shootFromPlayer.getZ());
            this.player.setVelocity(shootFromPlayer);
            playAirbendingParticles(this.player.getLocation(), this.particles);
            return;
        }
        if (!this.isTransparent(this.player.getLocation().getBlock().getRelative(BlockFace.DOWN))) {
            this.remove();
        }
    }
    
    public void remove() {
        this.progressing = false;
        this.bPlayer.addCooldown((Ability)this);
        if (!this.requireGround) {
            super.remove();
        }
    }
    
    private boolean hasAirGlide() {
        return this.bPlayer.getAbilities().containsValue("AirGlide");
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "AirGlide";
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Air.AirGlide.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Air.AirGlide.Enabled");
    }
    
    private static double distanceSquared(final Location first, final Location second) {
        if (first.getWorld() != second.getWorld()) {
            return Double.MAX_VALUE;
        }
        return first.distanceSquared(second);
    }
}
