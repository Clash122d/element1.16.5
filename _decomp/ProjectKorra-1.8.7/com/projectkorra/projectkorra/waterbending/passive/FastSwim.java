// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.passive;

import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.waterbending.multiabilities.WaterArms;
import com.projectkorra.projectkorra.earthbending.EarthArmor;
import com.projectkorra.projectkorra.waterbending.WaterSpoutAdm;
import com.projectkorra.projectkorra.waterbending.WaterSpout;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class FastSwim extends WaterAbility implements PassiveAbility
{
    private long cooldown;
    private double swimSpeed;
    private long duration;
    private boolean swimming;
    
    public FastSwim(final Player player) {
        super(player);
        this.swimming = false;
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        this.cooldown = ConfigManager.getConfig().getLong("Abilities.Water.Passive.FastSwim.Cooldown");
        this.swimSpeed = ConfigManager.getConfig().getDouble("Abilities.Water.Passive.FastSwim.SpeedFactor");
        this.duration = ConfigManager.getConfig().getLong("Abilities.Water.Passive.FastSwim.Duration");
    }
    
    public static double getSwimSpeed() {
        return ConfigManager.getConfig().getDouble("Abilities.Water.Passive.FastSwim.SpeedFactor");
    }
    
    @Override
    public long getProgressDelay() {
        if (this.swimming) {
            return 0L;
        }
        return 250L;
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendPassive(this) || CoreAbility.hasAbilitySuper(this.player, WaterSpout.class, WaterSpoutAdm.class) || CoreAbility.hasAbility(this.player, EarthArmor.class) || CoreAbility.hasAbility(this.player, WaterArms.class)) {
            return;
        }
        if (this.bPlayer.getBoundAbility() == null || this.bPlayer.getBoundAbility() != null) {
            if (this.player.isSneaking() && ElementalAbility.isWater(this.player.getLocation().getBlock()) && !this.bPlayer.isOnCooldown(this)) {
                if (this.duration != 0L && System.currentTimeMillis() > this.getStartTime() + this.duration) {
                    this.bPlayer.addCooldown(this);
                    this.swimming = false;
                    return;
                }
                this.swimming = true;
                this.player.setVelocity(this.player.getEyeLocation().getDirection().clone().normalize().multiply(this.swimSpeed));
            }
            if (!this.player.isSneaking()) {
                this.bPlayer.addCooldown(this);
                this.swimming = false;
            }
        }
        else {
            this.swimming = false;
        }
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public String getName() {
        return "FastSwim";
    }
    
    @Override
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    @Override
    public boolean isInstantiable() {
        return true;
    }
    
    @Override
    public boolean isProgressable() {
        return true;
    }
}
