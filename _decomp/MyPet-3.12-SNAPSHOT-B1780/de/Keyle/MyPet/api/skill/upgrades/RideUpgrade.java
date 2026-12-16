// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeNumberModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeIntegerModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeBooleanModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Ride;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Ride")
public class RideUpgrade implements Upgrade<Ride>
{
    protected UpgradeBooleanModifier activeModifier;
    protected UpgradeIntegerModifier speedIncreaseModifier;
    protected UpgradeNumberModifier jumpHeightModifier;
    protected UpgradeNumberModifier flyLimitModifier;
    protected UpgradeNumberModifier flyRegenRateModifier;
    protected UpgradeBooleanModifier canFlyModifier;
    
    public RideUpgrade() {
        this.activeModifier = null;
        this.speedIncreaseModifier = null;
        this.jumpHeightModifier = null;
        this.flyLimitModifier = null;
        this.flyRegenRateModifier = null;
        this.canFlyModifier = null;
    }
    
    @Override
    public void apply(final Ride skill) {
        skill.getActive().addUpgrade(this.activeModifier);
        skill.getSpeedIncrease().addUpgrade(this.speedIncreaseModifier);
        skill.getJumpHeight().addUpgrade(this.jumpHeightModifier);
        skill.getFlyLimit().addUpgrade(this.flyLimitModifier);
        skill.getFlyRegenRate().addUpgrade(this.flyRegenRateModifier);
        skill.getCanFly().addUpgrade(this.canFlyModifier);
    }
    
    @Override
    public void invert(final Ride skill) {
        skill.getActive().removeUpgrade(this.activeModifier);
        skill.getSpeedIncrease().removeUpgrade(this.speedIncreaseModifier);
        skill.getJumpHeight().removeUpgrade(this.jumpHeightModifier);
        skill.getFlyLimit().removeUpgrade(this.flyLimitModifier);
        skill.getFlyRegenRate().removeUpgrade(this.flyRegenRateModifier);
        skill.getCanFly().removeUpgrade(this.canFlyModifier);
    }
    
    @Override
    public String toString() {
        return "RideUpgrade(activeModifier=" + this.getActiveModifier() + ", speedIncreaseModifier=" + this.getSpeedIncreaseModifier() + ", jumpHeightModifier=" + this.getJumpHeightModifier() + ", flyLimitModifier=" + this.getFlyLimitModifier() + ", flyRegenRateModifier=" + this.getFlyRegenRateModifier() + ", canFlyModifier=" + this.getCanFlyModifier() + ")";
    }
    
    public UpgradeBooleanModifier getActiveModifier() {
        return this.activeModifier;
    }
    
    public RideUpgrade setActiveModifier(final UpgradeBooleanModifier activeModifier) {
        this.activeModifier = activeModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getSpeedIncreaseModifier() {
        return this.speedIncreaseModifier;
    }
    
    public RideUpgrade setSpeedIncreaseModifier(final UpgradeIntegerModifier speedIncreaseModifier) {
        this.speedIncreaseModifier = speedIncreaseModifier;
        return this;
    }
    
    public UpgradeNumberModifier getJumpHeightModifier() {
        return this.jumpHeightModifier;
    }
    
    public RideUpgrade setJumpHeightModifier(final UpgradeNumberModifier jumpHeightModifier) {
        this.jumpHeightModifier = jumpHeightModifier;
        return this;
    }
    
    public UpgradeNumberModifier getFlyLimitModifier() {
        return this.flyLimitModifier;
    }
    
    public RideUpgrade setFlyLimitModifier(final UpgradeNumberModifier flyLimitModifier) {
        this.flyLimitModifier = flyLimitModifier;
        return this;
    }
    
    public UpgradeNumberModifier getFlyRegenRateModifier() {
        return this.flyRegenRateModifier;
    }
    
    public RideUpgrade setFlyRegenRateModifier(final UpgradeNumberModifier flyRegenRateModifier) {
        this.flyRegenRateModifier = flyRegenRateModifier;
        return this;
    }
    
    public UpgradeBooleanModifier getCanFlyModifier() {
        return this.canFlyModifier;
    }
    
    public RideUpgrade setCanFlyModifier(final UpgradeBooleanModifier canFlyModifier) {
        this.canFlyModifier = canFlyModifier;
        return this;
    }
}
