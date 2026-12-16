// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending;

import lombok.Generated;
import java.util.Iterator;
import java.util.List;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import java.util.ArrayList;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirBurst extends AirAbility
{
    private boolean isCharged;
    private boolean isFallBurst;
    private int sneakParticles;
    private float playerFallDistance;
    @Attribute("ChargeTime")
    private long chargeTime;
    private long cooldown;
    private double fallThreshold;
    @Attribute("Power")
    private double pushFactor;
    @Attribute("Damage")
    private double damage;
    private double blastAngleTheta;
    private double blastAnglePhi;
    private double particlePercentage;
    private ArrayList<AirBlast> blasts;
    private ArrayList<Entity> affectedEntities;
    
    public AirBurst(final Player player, final boolean isFallBurst) {
        super(player);
        if (this.bPlayer.isOnCooldown(this)) {
            this.remove();
            return;
        }
        if (CoreAbility.hasAbility(player, AirBurst.class) && !CoreAbility.getAbility(player, AirBurst.class).isCharged()) {
            return;
        }
        this.isFallBurst = isFallBurst;
        this.isCharged = false;
        this.playerFallDistance = player.getFallDistance();
        this.chargeTime = CoreAbility.getConfig().getLong("Abilities.Air.AirBurst.ChargeTime");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Air.AirBurst.Cooldown");
        this.fallThreshold = CoreAbility.getConfig().getDouble("Abilities.Air.AirBurst.FallThreshold");
        this.pushFactor = CoreAbility.getConfig().getDouble("Abilities.Air.AirBurst.PushFactor");
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Air.AirBurst.Damage");
        this.blastAnglePhi = CoreAbility.getConfig().getDouble("Abilities.Air.AirBurst.AnglePhi");
        this.blastAngleTheta = CoreAbility.getConfig().getDouble("Abilities.Air.AirBurst.AngleTheta");
        this.sneakParticles = CoreAbility.getConfig().getInt("Abilities.Air.AirBurst.SneakParticles");
        this.particlePercentage = CoreAbility.getConfig().getDouble("Abilities.Air.AirBurst.ParticlePercentage");
        this.blasts = new ArrayList<AirBlast>();
        this.affectedEntities = new ArrayList<Entity>();
        if (this.bPlayer.isAvatarState()) {
            this.chargeTime = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Air.AirBurst.ChargeTime");
            this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.AirBurst.Damage");
        }
        this.start();
    }
    
    public static void coneBurst(final Player player) {
        if (CoreAbility.hasAbility(player, AirBurst.class)) {
            final AirBurst airBurst = CoreAbility.getAbility(player, AirBurst.class);
            airBurst.startConeBurst();
            airBurst.remove();
        }
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBend(this)) {
            this.remove();
            return;
        }
        if (this.isFallBurst) {
            if (this.playerFallDistance >= this.fallThreshold) {
                this.fallBurst();
                this.bPlayer.addCooldown(this);
            }
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.getStartTime() + this.chargeTime && !this.isCharged) {
            this.isCharged = true;
        }
        if (this.player.isSneaking()) {
            if (this.isCharged) {
                final Location location = this.player.getEyeLocation();
                AirAbility.playAirbendingParticles(location, this.sneakParticles);
            }
            return;
        }
        if (this.isCharged) {
            this.bPlayer.addCooldown(this);
            this.sphereBurst();
            this.remove();
            return;
        }
        this.remove();
    }
    
    private void fallBurst() {
        if (this.bPlayer.isOnCooldown("AirBurst")) {
            return;
        }
        final Location location = this.player.getLocation();
        final double r = 1.0;
        for (double theta = 75.0; theta < 105.0; theta += this.blastAngleTheta) {
            for (double dphi = this.blastAnglePhi / Math.sin(Math.toRadians(theta)), phi = 0.0; phi < 360.0; phi += dphi) {
                final double rphi = Math.toRadians(phi);
                final double rtheta = Math.toRadians(theta);
                final double x = 1.0 * Math.cos(rphi) * Math.sin(rtheta);
                final double y = 1.0 * Math.sin(rphi) * Math.sin(rtheta);
                final double z = 1.0 * Math.cos(rtheta);
                final Vector direction = new Vector(x, z, y);
                final AirBlast blast = new AirBlast(this.player, location, direction.normalize(), this.pushFactor, this);
                blast.setDamage(this.damage);
            }
        }
    }
    
    private void startConeBurst() {
        if (this.isCharged) {
            final Location location = this.player.getEyeLocation();
            final Vector vector = location.getDirection();
            final double angle = Math.toRadians(30.0);
            final double r = 1.0;
            for (double theta = 0.0; theta <= 180.0; theta += this.blastAngleTheta) {
                for (double dphi = this.blastAnglePhi / Math.sin(Math.toRadians(theta)), phi = 0.0; phi < 360.0; phi += dphi) {
                    final double rphi = Math.toRadians(phi);
                    final double rtheta = Math.toRadians(theta);
                    final double x = 1.0 * Math.cos(rphi) * Math.sin(rtheta);
                    final double y = 1.0 * Math.sin(rphi) * Math.sin(rtheta);
                    final double z = 1.0 * Math.cos(rtheta);
                    final Vector direction = new Vector(x, z, y);
                    if (direction.angle(vector) <= angle) {
                        final AirBlast blast = new AirBlast(this.player, location, direction.normalize(), this.pushFactor, this);
                        blast.setDamage(this.damage);
                    }
                }
            }
        }
    }
    
    public void handleSmoothParticles() {
        for (int i = 0; i < this.blasts.size(); ++i) {
            final AirBlast blast = this.blasts.get(i);
            int toggleTime = 0;
            if (i % 4 != 0) {
                toggleTime = (int)(i % (100.0 / this.particlePercentage)) + 3;
            }
            new BukkitRunnable() {
                public void run() {
                    blast.setShowParticles(true);
                }
            }.runTaskLater((Plugin)ProjectKorra.plugin, (long)toggleTime);
        }
    }
    
    private void sphereBurst() {
        if (this.isCharged) {
            final Location location = this.player.getEyeLocation();
            final double r = 1.0;
            for (double theta = 0.0; theta <= 180.0; theta += this.blastAngleTheta) {
                for (double dphi = this.blastAnglePhi / Math.sin(Math.toRadians(theta)), phi = 0.0; phi < 360.0; phi += dphi) {
                    final double rphi = Math.toRadians(phi);
                    final double rtheta = Math.toRadians(theta);
                    final double x = 1.0 * Math.cos(rphi) * Math.sin(rtheta);
                    final double y = 1.0 * Math.sin(rphi) * Math.sin(rtheta);
                    final double z = 1.0 * Math.cos(rtheta);
                    final Vector direction = new Vector(x, z, y);
                    final AirBlast blast = new AirBlast(this.player, location, direction.normalize(), this.pushFactor, this);
                    blast.setDamage(this.damage);
                    blast.setShowParticles(false);
                    this.blasts.add(blast);
                }
            }
        }
        this.handleSmoothParticles();
    }
    
    @Override
    public String getName() {
        return "AirBurst";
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
    public List<Location> getLocations() {
        final ArrayList<Location> locations = new ArrayList<Location>();
        for (final AirBlast blast : this.blasts) {
            locations.add(blast.getLocation());
        }
        return locations;
    }
    
    public void addAffectedEntity(final Entity entity) {
        this.affectedEntities.add(entity);
    }
    
    public boolean isAffectedEntity(final Entity entity) {
        return this.affectedEntities.contains(entity);
    }
    
    @Generated
    public void setCharged(final boolean isCharged) {
        this.isCharged = isCharged;
    }
    
    @Generated
    public boolean isCharged() {
        return this.isCharged;
    }
    
    @Generated
    public void setFallBurst(final boolean isFallBurst) {
        this.isFallBurst = isFallBurst;
    }
    
    @Generated
    public boolean isFallBurst() {
        return this.isFallBurst;
    }
    
    @Generated
    public void setChargeTime(final long chargeTime) {
        this.chargeTime = chargeTime;
    }
    
    @Generated
    public long getChargeTime() {
        return this.chargeTime;
    }
    
    @Generated
    public void setFallThreshold(final double fallThreshold) {
        this.fallThreshold = fallThreshold;
    }
    
    @Generated
    public double getFallThreshold() {
        return this.fallThreshold;
    }
    
    @Generated
    public void setPushFactor(final double pushFactor) {
        this.pushFactor = pushFactor;
    }
    
    @Generated
    public double getPushFactor() {
        return this.pushFactor;
    }
    
    @Generated
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public void setBlastAngleTheta(final double blastAngleTheta) {
        this.blastAngleTheta = blastAngleTheta;
    }
    
    @Generated
    public double getBlastAngleTheta() {
        return this.blastAngleTheta;
    }
    
    @Generated
    public void setBlastAnglePhi(final double blastAnglePhi) {
        this.blastAnglePhi = blastAnglePhi;
    }
    
    @Generated
    public double getBlastAnglePhi() {
        return this.blastAnglePhi;
    }
    
    @Generated
    public ArrayList<AirBlast> getBlasts() {
        return this.blasts;
    }
    
    @Generated
    public ArrayList<Entity> getAffectedEntities() {
        return this.affectedEntities;
    }
}
