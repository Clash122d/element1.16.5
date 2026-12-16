// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeIntegerModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeNumberModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Heal;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Heal")
public class HealUpgrade implements Upgrade<Heal>
{
    protected UpgradeNumberModifier healModifier;
    protected UpgradeIntegerModifier timerModifier;
    
    public HealUpgrade() {
        this.healModifier = null;
        this.timerModifier = null;
    }
    
    @Override
    public void apply(final Heal skill) {
        skill.getHeal().addUpgrade(this.healModifier);
        skill.getTimer().addUpgrade(this.timerModifier);
    }
    
    @Override
    public void invert(final Heal skill) {
        skill.getHeal().removeUpgrade(this.healModifier);
        skill.getTimer().removeUpgrade(this.timerModifier);
    }
    
    @Override
    public String toString() {
        return "HealUpgrade(healModifier=" + this.getHealModifier() + ", timerModifier=" + this.getTimerModifier() + ")";
    }
    
    public UpgradeNumberModifier getHealModifier() {
        return this.healModifier;
    }
    
    public HealUpgrade setHealModifier(final UpgradeNumberModifier healModifier) {
        this.healModifier = healModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getTimerModifier() {
        return this.timerModifier;
    }
    
    public HealUpgrade setTimerModifier(final UpgradeIntegerModifier timerModifier) {
        this.timerModifier = timerModifier;
        return this;
    }
}
