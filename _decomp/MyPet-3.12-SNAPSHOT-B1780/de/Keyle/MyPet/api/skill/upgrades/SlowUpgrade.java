// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeIntegerModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Slow;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Slow")
public class SlowUpgrade implements Upgrade<Slow>
{
    protected UpgradeIntegerModifier chanceModifier;
    protected UpgradeIntegerModifier durationModifier;
    
    public SlowUpgrade() {
        this.chanceModifier = null;
        this.durationModifier = null;
    }
    
    @Override
    public void apply(final Slow skill) {
        skill.getChance().addUpgrade(this.chanceModifier);
        skill.getDuration().addUpgrade(this.durationModifier);
    }
    
    @Override
    public void invert(final Slow skill) {
        skill.getChance().removeUpgrade(this.chanceModifier);
        skill.getDuration().removeUpgrade(this.durationModifier);
    }
    
    @Override
    public String toString() {
        return "SlowUpgrade(chanceModifier=" + this.getChanceModifier() + ", durationModifier=" + this.getDurationModifier() + ")";
    }
    
    public UpgradeIntegerModifier getChanceModifier() {
        return this.chanceModifier;
    }
    
    public SlowUpgrade setChanceModifier(final UpgradeIntegerModifier chanceModifier) {
        this.chanceModifier = chanceModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getDurationModifier() {
        return this.durationModifier;
    }
    
    public SlowUpgrade setDurationModifier(final UpgradeIntegerModifier durationModifier) {
        this.durationModifier = durationModifier;
        return this;
    }
}
