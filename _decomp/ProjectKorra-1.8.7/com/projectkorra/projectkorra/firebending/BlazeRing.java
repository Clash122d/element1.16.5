// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending;

import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.FireAbility;

public class BlazeRing extends FireAbility
{
    private int range;
    private long cooldown;
    private double angleIncrement;
    private Location location;
    
    public BlazeRing(final Player player) {
        super(player);
        this.range = CoreAbility.getConfig().getInt("Abilities.Fire.Blaze.Ring.Range");
        this.angleIncrement = CoreAbility.getConfig().getDouble("Abilities.Fire.Blaze.Ring.Angle");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Fire.Blaze.Ring.Cooldown");
        this.location = player.getLocation();
        if (this.bPlayer.isAvatarState()) {
            this.range = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Fire.Blaze.Ring.Range");
        }
        if (!this.bPlayer.canBend(this) || this.bPlayer.isOnCooldown("BlazeRing")) {
            return;
        }
        for (double degrees = 0.0; degrees < 360.0; degrees += this.angleIncrement) {
            final double angle = Math.toRadians(degrees);
            final Vector direction = player.getEyeLocation().getDirection().clone();
            final double x = direction.getX();
            final double z = direction.getZ();
            final double vx = x * Math.cos(angle) - z * Math.sin(angle);
            final double vz = x * Math.sin(angle) + z * Math.cos(angle);
            direction.setX(vx);
            direction.setZ(vz);
            new BlazeArc(player, this.location, direction, this.range);
        }
        this.start();
        this.bPlayer.addCooldown("BlazeRing", this.cooldown);
        this.remove();
    }
    
    @Override
    public String getName() {
        return "Blaze";
    }
    
    @Override
    public void progress() {
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    public void setLocation(final Location location) {
        this.location = location;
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
    
    public int getRange() {
        return this.range;
    }
    
    public void setRange(final int range) {
        this.range = range;
    }
    
    public double getAngleIncrement() {
        return this.angleIncrement;
    }
    
    public void setAngleIncrement(final double angleIncrement) {
        this.angleIncrement = angleIncrement;
    }
}
