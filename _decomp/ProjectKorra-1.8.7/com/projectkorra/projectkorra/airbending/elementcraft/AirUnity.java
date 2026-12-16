// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending.elementcraft;

import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.air.AirUnityConfig;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.Expireable;
import org.bukkit.potion.PotionEffect;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirUnity extends AirAbility implements PassiveAbility, Upgradeable
{
    static PotionEffect SPEED;
    static PotionEffect JUMP;
    Expireable cooldown;
    
    public AirUnity(final Player player) {
        super(player);
        this.cooldown = new Expireable(1000L);
    }
    
    @Override
    public void progress() {
        if (!this.cooldown.isExpiredAndReset()) {
            return;
        }
        this.player.addPotionEffect(AirUnity.SPEED);
        ProjectKorra.getSkillUpgradeService().ifHasLevel(this.player, this, 4, () -> this.player.addPotionEffect(AirUnity.JUMP));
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
    public AirUnityConfig getSkillConfig() {
        return AirUnityConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.C;
    }
    
    static {
        AirUnity.SPEED = new PotionEffect(PotionEffectType.SPEED, 40, 0, false, false);
        AirUnity.JUMP = new PotionEffect(PotionEffectType.JUMP, 40, 0, false, false);
    }
}
