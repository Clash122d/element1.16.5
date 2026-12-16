// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending;

import org.bukkit.Effect;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.block.Block;
import java.util.List;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireBurst extends FireAbility
{
    private final ArrayList<FireBlast> blasts;
    private boolean charged;
    private int damage;
    private long chargeTime;
    private long range;
    private long cooldown;
    private double angleTheta;
    private double anglePhi;
    private double particlesPercentage;
    
    public FireBurst(final Player player) {
        super(player);
        this.charged = false;
        this.damage = CoreAbility.getConfig().getInt("Abilities.Fire.FireBurst.Damage");
        this.chargeTime = CoreAbility.getConfig().getLong("Abilities.Fire.FireBurst.ChargeTime");
        this.range = CoreAbility.getConfig().getLong("Abilities.Fire.FireBurst.Range");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Fire.FireBurst.Cooldown");
        this.angleTheta = CoreAbility.getConfig().getDouble("Abilities.Fire.FireBurst.AngleTheta");
        this.anglePhi = CoreAbility.getConfig().getDouble("Abilities.Fire.FireBurst.AnglePhi");
        this.particlesPercentage = CoreAbility.getConfig().getDouble("Abilities.Fire.FireBurst.ParticlesPercentage");
        this.blasts = new ArrayList<FireBlast>();
        if (!this.bPlayer.canBend(this) || CoreAbility.hasAbility(player, FireBurst.class)) {
            return;
        }
        if (ElementalAbility.isDay(player.getWorld())) {
            this.chargeTime /= (long)getDayFactor();
        }
        if (this.bPlayer.isAvatarState() || ElementalAbility.isSozinsComet(player.getWorld())) {
            this.chargeTime = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Fire.FireBurst.Damage");
            this.damage = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Fire.FireBurst.Damage");
            this.cooldown = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Fire.FireBurst.Cooldown");
        }
        this.start();
    }
    
    public static void coneBurst(final Player player) {
        final FireBurst burst = CoreAbility.getAbility(player, FireBurst.class);
        if (burst != null) {
            burst.coneBurst();
        }
    }
    
    private void coneBurst() {
        if (this.charged) {
            final Location location = this.player.getEyeLocation();
            final List<Block> safeBlocks = GeneralMethods.getBlocksAroundPoint(this.player.getLocation(), 2.0);
            final Vector vector = location.getDirection();
            final double angle = Math.toRadians(30.0);
            final double r = 1.0;
            for (double theta = 0.0; theta <= 180.0; theta += this.angleTheta) {
                for (double dphi = this.anglePhi / Math.sin(Math.toRadians(theta)), phi = 0.0; phi < 360.0; phi += dphi) {
                    final double rphi = Math.toRadians(phi);
                    final double rtheta = Math.toRadians(theta);
                    final double x = 1.0 * Math.cos(rphi) * Math.sin(rtheta);
                    final double y = 1.0 * Math.sin(rphi) * Math.sin(rtheta);
                    final double z = 1.0 * Math.cos(rtheta);
                    final Vector direction = new Vector(x, z, y);
                    if (direction.angle(vector) <= angle) {
                        final FireBlast fblast = new FireBlast(location, direction.normalize(), this.player, this.damage, safeBlocks);
                        fblast.setRange((double)this.range);
                    }
                }
            }
            this.bPlayer.addCooldown(this);
        }
        this.remove();
    }
    
    public void handleSmoothParticles() {
        for (int i = 0; i < this.blasts.size(); ++i) {
            final FireBlast fblast = this.blasts.get(i);
            final int toggleTime = (int)(i % (100.0 / this.particlesPercentage));
            new BukkitRunnable() {
                public void run() {
                    fblast.setShowParticles(true);
                }
            }.runTaskLater((Plugin)ProjectKorra.plugin, (long)toggleTime);
        }
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreCooldowns(this)) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.getStartTime() + this.chargeTime && !this.charged) {
            this.charged = true;
        }
        if (!this.player.isSneaking()) {
            if (this.charged) {
                this.sphereBurst();
            }
            else {
                this.remove();
            }
        }
        else if (this.charged) {
            final Location location = this.player.getEyeLocation();
            location.getWorld().playEffect(location, Effect.MOBSPAWNER_FLAMES, 4, 3);
        }
    }
    
    private void sphereBurst() {
        if (this.charged) {
            final Location location = this.player.getEyeLocation();
            final List<Block> safeblocks = GeneralMethods.getBlocksAroundPoint(this.player.getLocation(), 2.0);
            final double r = 1.0;
            for (double theta = 0.0; theta <= 180.0; theta += this.angleTheta) {
                for (double dphi = this.anglePhi / Math.sin(Math.toRadians(theta)), phi = 0.0; phi < 360.0; phi += dphi) {
                    final double rphi = Math.toRadians(phi);
                    final double rtheta = Math.toRadians(theta);
                    final double x = 1.0 * Math.cos(rphi) * Math.sin(rtheta);
                    final double y = 1.0 * Math.sin(rphi) * Math.sin(rtheta);
                    final double z = 1.0 * Math.cos(rtheta);
                    final Vector direction = new Vector(x, z, y);
                    final FireBlast fblast = new FireBlast(location, direction.normalize(), this.player, this.damage, safeblocks);
                    fblast.setRange((double)this.range);
                    fblast.setShowParticles(false);
                    this.blasts.add(fblast);
                }
            }
            this.bPlayer.addCooldown(this);
        }
        this.remove();
        this.handleSmoothParticles();
    }
    
    @Override
    public String getName() {
        return "FireBurst";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isCharged() {
        return this.charged;
    }
    
    public void setCharged(final boolean charged) {
        this.charged = charged;
    }
    
    public int getDamage() {
        return this.damage;
    }
    
    public void setDamage(final int damage) {
        this.damage = damage;
    }
    
    public long getChargeTime() {
        return this.chargeTime;
    }
    
    public void setChargeTime(final long chargeTime) {
        this.chargeTime = chargeTime;
    }
    
    public long getRange() {
        return this.range;
    }
    
    public void setRange(final long range) {
        this.range = range;
    }
    
    public double getAngleTheta() {
        return this.angleTheta;
    }
    
    public void setAngleTheta(final double angleTheta) {
        this.angleTheta = angleTheta;
    }
    
    public double getAnglePhi() {
        return this.anglePhi;
    }
    
    public void setAnglePhi(final double anglePhi) {
        this.anglePhi = anglePhi;
    }
    
    public double getParticlesPercentage() {
        return this.particlesPercentage;
    }
    
    public void setParticlesPercentage(final double particlesPercentage) {
        this.particlesPercentage = particlesPercentage;
    }
    
    public ArrayList<FireBlast> getBlasts() {
        return this.blasts;
    }
}
