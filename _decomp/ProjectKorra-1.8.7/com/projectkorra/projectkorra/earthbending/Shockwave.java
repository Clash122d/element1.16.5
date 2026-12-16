// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending;

import org.bukkit.Location;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Effect;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class Shockwave extends EarthAbility
{
    private boolean charged;
    private long chargeTime;
    private long cooldown;
    private double angle;
    private double threshold;
    private double range;
    
    public Shockwave(final Player player, final boolean fall) {
        super(player);
        this.angle = Math.toRadians(CoreAbility.getConfig().getDouble("Abilities.Earth.Shockwave.Angle"));
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Earth.Shockwave.Cooldown");
        this.chargeTime = CoreAbility.getConfig().getLong("Abilities.Earth.Shockwave.ChargeTime");
        this.threshold = CoreAbility.getConfig().getDouble("Abilities.Earth.Shockwave.FallThreshold");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Earth.Shockwave.Range");
        if (this.bPlayer.isAvatarState()) {
            this.range = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Earth.Shockwave.Range");
            this.cooldown = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Earth.Shockwave.Cooldown");
            this.chargeTime = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Earth.Shockwave.ChargeTime");
        }
        if (!this.bPlayer.canBend(this) || CoreAbility.hasAbility(player, Shockwave.class)) {
            return;
        }
        if (fall) {
            this.fallShockwave();
            return;
        }
        this.start();
    }
    
    public static void progressAll() {
        Ripple.progressAllCleanup();
    }
    
    public static void coneShockwave(final Player player) {
        final Shockwave shockWave = CoreAbility.getAbility(player, Shockwave.class);
        if (shockWave != null && shockWave.charged) {
            for (double dtheta = 360.0 / (6.283185307179586 * shockWave.range) - 1.0, theta = 0.0; theta < 360.0; theta += dtheta) {
                final double rtheta = Math.toRadians(theta);
                final Vector vector = new Vector(Math.cos(rtheta), 0.0, Math.sin(rtheta));
                if (vector.angle(player.getEyeLocation().getDirection()) < shockWave.angle) {
                    new Ripple(player, vector.normalize());
                }
            }
            shockWave.bPlayer.addCooldown(shockWave);
            shockWave.remove();
        }
    }
    
    public void fallShockwave() {
        if (!this.bPlayer.canBendIgnoreCooldowns(this)) {
            return;
        }
        if (this.player.getFallDistance() < this.threshold || !this.isEarthbendable(this.player.getLocation().clone().subtract(0.0, 1.0, 0.0).getBlock())) {
            return;
        }
        if (this.bPlayer.isOnCooldown("Shockwave")) {
            return;
        }
        this.areaShockwave();
        this.bPlayer.addCooldown(this);
        this.remove();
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
        if (this.player.isSneaking()) {
            if (this.charged) {
                final Location location = this.player.getEyeLocation();
                location.getWorld().playEffect(location, Effect.SMOKE, GeneralMethods.getIntCardinalDirection(this.player.getEyeLocation().getDirection()), 3);
            }
            return;
        }
        if (this.charged) {
            this.areaShockwave();
            this.remove();
            return;
        }
        this.remove();
    }
    
    public void areaShockwave() {
        for (double dtheta = 360.0 / (6.283185307179586 * this.range) - 1.0, theta = 0.0; theta < 360.0; theta += dtheta) {
            final double rtheta = Math.toRadians(theta);
            final Vector vector = new Vector(Math.cos(rtheta), 0.0, Math.sin(rtheta));
            new Ripple(this.player, vector.normalize());
        }
        this.bPlayer.addCooldown(this);
    }
    
    @Override
    public String getName() {
        return "Shockwave";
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
    
    public long getChargeTime() {
        return this.chargeTime;
    }
    
    public void setChargeTime(final long chargeTime) {
        this.chargeTime = chargeTime;
    }
    
    public double getAngle() {
        return this.angle;
    }
    
    public void setAngle(final double angle) {
        this.angle = angle;
    }
    
    public double getThreshold() {
        return this.threshold;
    }
    
    public void setThreshold(final double threshold) {
        this.threshold = threshold;
    }
    
    public double getRange() {
        return this.range;
    }
    
    public void setRange(final double range) {
        this.range = range;
    }
}
