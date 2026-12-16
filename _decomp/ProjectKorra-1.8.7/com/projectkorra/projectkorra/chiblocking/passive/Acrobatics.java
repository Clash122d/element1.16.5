// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking.passive;

import org.bukkit.Location;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class Acrobatics extends ChiAbility implements PassiveAbility
{
    public Acrobatics(final Player player) {
        super(player);
    }
    
    public static double getFallReductionFactor() {
        return ConfigManager.getConfig().getDouble("Abilities.Chi.Passive.Acrobatics.FallReductionFactor");
    }
    
    @Override
    public void progress() {
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Override
    public long getCooldown() {
        return 0L;
    }
    
    @Override
    public String getName() {
        return "Acrobatics";
    }
    
    @Override
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    @Override
    public boolean isInstantiable() {
        return false;
    }
    
    @Override
    public boolean isProgressable() {
        return false;
    }
}
