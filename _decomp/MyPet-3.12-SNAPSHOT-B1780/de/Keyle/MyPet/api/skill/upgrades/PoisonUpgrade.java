// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeIntegerModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Poison;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Poison")
public class PoisonUpgrade implements Upgrade<Poison>
{
    protected UpgradeIntegerModifier chanceModifier;
    protected UpgradeIntegerModifier durationModifier;
    
    public PoisonUpgrade() {
        this.chanceModifier = null;
        this.durationModifier = null;
    }
    
    @Override
    public void apply(final Poison skill) {
        skill.getChance().addUpgrade(this.chanceModifier);
        skill.getDuration().addUpgrade(this.durationModifier);
    }
    
    @Override
    public void invert(final Poison skill) {
        skill.getChance().removeUpgrade(this.chanceModifier);
        skill.getDuration().removeUpgrade(this.durationModifier);
    }
    
    @Override
    public String toString() {
        return "PoisonUpgrade(chanceModifier=" + this.getChanceModifier() + ", durationModifier=" + this.getDurationModifier() + ")";
    }
    
    public UpgradeIntegerModifier getChanceModifier() {
        return this.chanceModifier;
    }
    
    public PoisonUpgrade setChanceModifier(final UpgradeIntegerModifier chanceModifier) {
        this.chanceModifier = chanceModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getDurationModifier() {
        return this.durationModifier;
    }
    
    public PoisonUpgrade setDurationModifier(final UpgradeIntegerModifier durationModifier) {
        this.durationModifier = durationModifier;
        return this;
    }
}
