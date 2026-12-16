// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending;

import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.avatar.AvatarState;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.FireAbility;

public class Blaze extends FireAbility
{
    private final long cooldown;
    private final double speed;
    private int arc;
    private double range;
    
    public Blaze(final Player player) {
        super(player);
        this.speed = 2.0;
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Fire.Blaze.Cooldown");
        this.arc = CoreAbility.getConfig().getInt("Abilities.Fire.Blaze.Arc");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Fire.Blaze.Range");
        if (!this.bPlayer.canBend(this) || this.bPlayer.isOnCooldown("BlazeArc")) {
            return;
        }
        this.range = this.getDayFactor(this.range);
        this.range = AvatarState.getValue(this.range, player);
        this.arc = (int)this.getDayFactor(this.arc);
        final Location location = player.getLocation();
        for (int i = -this.arc; i <= this.arc; i += (int)this.speed) {
            final double angle = Math.toRadians(i);
            final Vector direction = player.getEyeLocation().getDirection().clone();
            final double x = direction.getX();
            final double z = direction.getZ();
            final double vx = x * Math.cos(angle) - z * Math.sin(angle);
            final double vz = x * Math.sin(angle) + z * Math.cos(angle);
            direction.setX(vx);
            direction.setZ(vz);
            new BlazeArc(player, location, direction, this.range);
        }
        this.start();
        this.bPlayer.addCooldown("BlazeArc", this.cooldown);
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
}
