// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.fire.FireUnityConfig;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireUnity extends FireAbility implements PassiveAbility, Upgradeable
{
    public FireUnity(final Player player) {
        super(player);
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
        return false;
    }
    
    @Override
    public long getCooldown() {
        return 0L;
    }
    
    @Override
    public String getName() {
        return "FireUnity";
    }
    
    @Override
    public Location getLocation() {
        return null;
    }
    
    @Override
    public boolean isInstantiable() {
        return false;
    }
    
    @Override
    public boolean isProgressable() {
        return false;
    }
    
    @Override
    public FireUnityConfig getSkillConfig() {
        return FireUnityConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.C;
    }
}
