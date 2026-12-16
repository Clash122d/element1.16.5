// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.elementcraft;

import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.earth.EarthUnityConfig;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.Expireable;
import org.bukkit.potion.PotionEffect;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthUnity extends EarthAbility implements PassiveAbility, Upgradeable
{
    static PotionEffect HASTE;
    Expireable cooldown;
    
    public EarthUnity(final Player player) {
        super(player);
        this.cooldown = new Expireable(1000L);
    }
    
    @Override
    public void progress() {
        if (!this.cooldown.isExpiredAndReset()) {
            return;
        }
        this.player.addPotionEffect(EarthUnity.HASTE);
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
        return this.getClass().getSimpleName();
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
    
    @Override
    public EarthUnityConfig getSkillConfig() {
        return EarthUnityConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.C;
    }
    
    static {
        EarthUnity.HASTE = new PotionEffect(PotionEffectType.FAST_DIGGING, 40, 0, false, false);
    }
}
