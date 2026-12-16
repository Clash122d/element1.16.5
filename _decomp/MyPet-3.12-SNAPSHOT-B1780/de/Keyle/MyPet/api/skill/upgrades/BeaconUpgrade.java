// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeBooleanModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeIntegerModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeNumberModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Beacon;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Beacon")
public class BeaconUpgrade implements Upgrade<Beacon>
{
    protected UpgradeNumberModifier rangeModifier;
    protected UpgradeIntegerModifier durationModifier;
    protected UpgradeIntegerModifier numberOfBuffsModifier;
    protected UpgradeIntegerModifier absorptionModifier;
    protected UpgradeIntegerModifier hasteModifier;
    protected UpgradeIntegerModifier healthBoostModifier;
    protected UpgradeIntegerModifier jumpBoostModifier;
    protected UpgradeIntegerModifier resistanceModifier;
    protected UpgradeIntegerModifier speedModifier;
    protected UpgradeIntegerModifier strengthModifier;
    protected UpgradeIntegerModifier regenerationModifier;
    protected UpgradeBooleanModifier fireResistanceModifier;
    protected UpgradeBooleanModifier luckModifier;
    protected UpgradeBooleanModifier nightVisionModifier;
    protected UpgradeBooleanModifier waterBreathingModifier;
    protected UpgradeBooleanModifier invisibilityModifier;
    
    public BeaconUpgrade() {
        this.rangeModifier = null;
        this.durationModifier = null;
        this.numberOfBuffsModifier = null;
        this.absorptionModifier = null;
        this.hasteModifier = null;
        this.healthBoostModifier = null;
        this.jumpBoostModifier = null;
        this.resistanceModifier = null;
        this.speedModifier = null;
        this.strengthModifier = null;
        this.regenerationModifier = null;
        this.fireResistanceModifier = null;
        this.luckModifier = null;
        this.nightVisionModifier = null;
        this.waterBreathingModifier = null;
        this.invisibilityModifier = null;
    }
    
    @Override
    public void apply(final Beacon skill) {
        skill.getRange().addUpgrade(this.rangeModifier);
        skill.getDuration().addUpgrade(this.durationModifier);
        skill.getNumberOfBuffs().addUpgrade(this.numberOfBuffsModifier);
        skill.getBuff(Beacon.Buff.Absorption).addUpgrade(this.absorptionModifier);
        skill.getBuff(Beacon.Buff.FireResistance).addUpgrade(this.fireResistanceModifier);
        skill.getBuff(Beacon.Buff.Haste).addUpgrade(this.hasteModifier);
        skill.getBuff(Beacon.Buff.HealthBoost).addUpgrade(this.healthBoostModifier);
        skill.getBuff(Beacon.Buff.JumpBoost).addUpgrade(this.jumpBoostModifier);
        skill.getBuff(Beacon.Buff.Resistance).addUpgrade(this.resistanceModifier);
        skill.getBuff(Beacon.Buff.Speed).addUpgrade(this.speedModifier);
        skill.getBuff(Beacon.Buff.Strength).addUpgrade(this.strengthModifier);
        skill.getBuff(Beacon.Buff.Regeneration).addUpgrade(this.regenerationModifier);
        skill.getBuff(Beacon.Buff.Luck).addUpgrade(this.luckModifier);
        skill.getBuff(Beacon.Buff.NightVision).addUpgrade(this.nightVisionModifier);
        skill.getBuff(Beacon.Buff.WaterBreathing).addUpgrade(this.waterBreathingModifier);
        skill.getBuff(Beacon.Buff.Invisibility).addUpgrade(this.invisibilityModifier);
    }
    
    @Override
    public void invert(final Beacon skill) {
        skill.getRange().removeUpgrade(this.rangeModifier);
        skill.getDuration().removeUpgrade(this.durationModifier);
        skill.getNumberOfBuffs().removeUpgrade(this.numberOfBuffsModifier);
        skill.getBuff(Beacon.Buff.Absorption).removeUpgrade(this.absorptionModifier);
        skill.getBuff(Beacon.Buff.FireResistance).removeUpgrade(this.fireResistanceModifier);
        skill.getBuff(Beacon.Buff.Haste).removeUpgrade(this.hasteModifier);
        skill.getBuff(Beacon.Buff.HealthBoost).removeUpgrade(this.healthBoostModifier);
        skill.getBuff(Beacon.Buff.JumpBoost).removeUpgrade(this.jumpBoostModifier);
        skill.getBuff(Beacon.Buff.Resistance).removeUpgrade(this.resistanceModifier);
        skill.getBuff(Beacon.Buff.Speed).removeUpgrade(this.speedModifier);
        skill.getBuff(Beacon.Buff.Strength).removeUpgrade(this.strengthModifier);
        skill.getBuff(Beacon.Buff.Regeneration).removeUpgrade(this.regenerationModifier);
        skill.getBuff(Beacon.Buff.Luck).removeUpgrade(this.luckModifier);
        skill.getBuff(Beacon.Buff.NightVision).removeUpgrade(this.nightVisionModifier);
        skill.getBuff(Beacon.Buff.WaterBreathing).removeUpgrade(this.waterBreathingModifier);
        skill.getBuff(Beacon.Buff.Invisibility).removeUpgrade(this.invisibilityModifier);
    }
    
    @Override
    public String toString() {
        return "BeaconUpgrade(rangeModifier=" + this.getRangeModifier() + ", durationModifier=" + this.getDurationModifier() + ", numberOfBuffsModifier=" + this.getNumberOfBuffsModifier() + ", absorptionModifier=" + this.getAbsorptionModifier() + ", hasteModifier=" + this.getHasteModifier() + ", healthBoostModifier=" + this.getHealthBoostModifier() + ", jumpBoostModifier=" + this.getJumpBoostModifier() + ", resistanceModifier=" + this.getResistanceModifier() + ", speedModifier=" + this.getSpeedModifier() + ", strengthModifier=" + this.getStrengthModifier() + ", regenerationModifier=" + this.getRegenerationModifier() + ", fireResistanceModifier=" + this.getFireResistanceModifier() + ", luckModifier=" + this.getLuckModifier() + ", nightVisionModifier=" + this.getNightVisionModifier() + ", waterBreathingModifier=" + this.getWaterBreathingModifier() + ", invisibilityModifier=" + this.getInvisibilityModifier() + ")";
    }
    
    public UpgradeNumberModifier getRangeModifier() {
        return this.rangeModifier;
    }
    
    public BeaconUpgrade setRangeModifier(final UpgradeNumberModifier rangeModifier) {
        this.rangeModifier = rangeModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getDurationModifier() {
        return this.durationModifier;
    }
    
    public BeaconUpgrade setDurationModifier(final UpgradeIntegerModifier durationModifier) {
        this.durationModifier = durationModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getNumberOfBuffsModifier() {
        return this.numberOfBuffsModifier;
    }
    
    public BeaconUpgrade setNumberOfBuffsModifier(final UpgradeIntegerModifier numberOfBuffsModifier) {
        this.numberOfBuffsModifier = numberOfBuffsModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getAbsorptionModifier() {
        return this.absorptionModifier;
    }
    
    public BeaconUpgrade setAbsorptionModifier(final UpgradeIntegerModifier absorptionModifier) {
        this.absorptionModifier = absorptionModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getHasteModifier() {
        return this.hasteModifier;
    }
    
    public BeaconUpgrade setHasteModifier(final UpgradeIntegerModifier hasteModifier) {
        this.hasteModifier = hasteModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getHealthBoostModifier() {
        return this.healthBoostModifier;
    }
    
    public BeaconUpgrade setHealthBoostModifier(final UpgradeIntegerModifier healthBoostModifier) {
        this.healthBoostModifier = healthBoostModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getJumpBoostModifier() {
        return this.jumpBoostModifier;
    }
    
    public BeaconUpgrade setJumpBoostModifier(final UpgradeIntegerModifier jumpBoostModifier) {
        this.jumpBoostModifier = jumpBoostModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getResistanceModifier() {
        return this.resistanceModifier;
    }
    
    public BeaconUpgrade setResistanceModifier(final UpgradeIntegerModifier resistanceModifier) {
        this.resistanceModifier = resistanceModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getSpeedModifier() {
        return this.speedModifier;
    }
    
    public BeaconUpgrade setSpeedModifier(final UpgradeIntegerModifier speedModifier) {
        this.speedModifier = speedModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getStrengthModifier() {
        return this.strengthModifier;
    }
    
    public BeaconUpgrade setStrengthModifier(final UpgradeIntegerModifier strengthModifier) {
        this.strengthModifier = strengthModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getRegenerationModifier() {
        return this.regenerationModifier;
    }
    
    public BeaconUpgrade setRegenerationModifier(final UpgradeIntegerModifier regenerationModifier) {
        this.regenerationModifier = regenerationModifier;
        return this;
    }
    
    public UpgradeBooleanModifier getFireResistanceModifier() {
        return this.fireResistanceModifier;
    }
    
    public BeaconUpgrade setFireResistanceModifier(final UpgradeBooleanModifier fireResistanceModifier) {
        this.fireResistanceModifier = fireResistanceModifier;
        return this;
    }
    
    public UpgradeBooleanModifier getLuckModifier() {
        return this.luckModifier;
    }
    
    public BeaconUpgrade setLuckModifier(final UpgradeBooleanModifier luckModifier) {
        this.luckModifier = luckModifier;
        return this;
    }
    
    public UpgradeBooleanModifier getNightVisionModifier() {
        return this.nightVisionModifier;
    }
    
    public BeaconUpgrade setNightVisionModifier(final UpgradeBooleanModifier nightVisionModifier) {
        this.nightVisionModifier = nightVisionModifier;
        return this;
    }
    
    public UpgradeBooleanModifier getWaterBreathingModifier() {
        return this.waterBreathingModifier;
    }
    
    public BeaconUpgrade setWaterBreathingModifier(final UpgradeBooleanModifier waterBreathingModifier) {
        this.waterBreathingModifier = waterBreathingModifier;
        return this;
    }
    
    public UpgradeBooleanModifier getInvisibilityModifier() {
        return this.invisibilityModifier;
    }
    
    public BeaconUpgrade setInvisibilityModifier(final UpgradeBooleanModifier invisibilityModifier) {
        this.invisibilityModifier = invisibilityModifier;
        return this;
    }
}
