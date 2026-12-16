// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeBooleanModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Behavior")
public class BehaviorUpgrade implements Upgrade<Behavior>
{
    protected UpgradeBooleanModifier aggroModifier;
    protected UpgradeBooleanModifier duelModifier;
    protected UpgradeBooleanModifier farmModifier;
    protected UpgradeBooleanModifier friendlyModifier;
    protected UpgradeBooleanModifier raidModifier;
    
    public BehaviorUpgrade() {
        this.aggroModifier = null;
        this.duelModifier = null;
        this.farmModifier = null;
        this.friendlyModifier = null;
        this.raidModifier = null;
    }
    
    @Override
    public void apply(final Behavior skill) {
        skill.getAggressiveBehavior().addUpgrade(this.aggroModifier);
        skill.getDuelBehavior().addUpgrade(this.duelModifier);
        skill.getFarmBehavior().addUpgrade(this.farmModifier);
        skill.getFriendlyBehavior().addUpgrade(this.friendlyModifier);
        skill.getRaidBehavior().addUpgrade(this.raidModifier);
    }
    
    @Override
    public void invert(final Behavior skill) {
        skill.getAggressiveBehavior().removeUpgrade(this.aggroModifier);
        skill.getDuelBehavior().removeUpgrade(this.duelModifier);
        skill.getFarmBehavior().removeUpgrade(this.farmModifier);
        skill.getFriendlyBehavior().removeUpgrade(this.friendlyModifier);
        skill.getRaidBehavior().removeUpgrade(this.raidModifier);
    }
    
    @Override
    public String toString() {
        return "BehaviorUpgrade(aggroModifier=" + this.getAggroModifier() + ", duelModifier=" + this.getDuelModifier() + ", farmModifier=" + this.getFarmModifier() + ", friendlyModifier=" + this.getFriendlyModifier() + ", raidModifier=" + this.getRaidModifier() + ")";
    }
    
    public UpgradeBooleanModifier getAggroModifier() {
        return this.aggroModifier;
    }
    
    public BehaviorUpgrade setAggroModifier(final UpgradeBooleanModifier aggroModifier) {
        this.aggroModifier = aggroModifier;
        return this;
    }
    
    public UpgradeBooleanModifier getDuelModifier() {
        return this.duelModifier;
    }
    
    public BehaviorUpgrade setDuelModifier(final UpgradeBooleanModifier duelModifier) {
        this.duelModifier = duelModifier;
        return this;
    }
    
    public UpgradeBooleanModifier getFarmModifier() {
        return this.farmModifier;
    }
    
    public BehaviorUpgrade setFarmModifier(final UpgradeBooleanModifier farmModifier) {
        this.farmModifier = farmModifier;
        return this;
    }
    
    public UpgradeBooleanModifier getFriendlyModifier() {
        return this.friendlyModifier;
    }
    
    public BehaviorUpgrade setFriendlyModifier(final UpgradeBooleanModifier friendlyModifier) {
        this.friendlyModifier = friendlyModifier;
        return this;
    }
    
    public UpgradeBooleanModifier getRaidModifier() {
        return this.raidModifier;
    }
    
    public BehaviorUpgrade setRaidModifier(final UpgradeBooleanModifier raidModifier) {
        this.raidModifier = raidModifier;
        return this;
    }
}
