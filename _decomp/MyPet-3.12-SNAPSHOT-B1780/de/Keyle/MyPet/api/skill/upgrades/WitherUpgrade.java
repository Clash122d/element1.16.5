// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeIntegerModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Wither;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Wither")
public class WitherUpgrade implements Upgrade<Wither>
{
    protected UpgradeIntegerModifier chanceModifier;
    protected UpgradeIntegerModifier durationModifier;
    
    public WitherUpgrade() {
        this.chanceModifier = null;
        this.durationModifier = null;
    }
    
    @Override
    public void apply(final Wither skill) {
        skill.getChance().addUpgrade(this.chanceModifier);
        skill.getDuration().addUpgrade(this.durationModifier);
    }
    
    @Override
    public void invert(final Wither skill) {
        skill.getChance().removeUpgrade(this.chanceModifier);
        skill.getDuration().removeUpgrade(this.durationModifier);
    }
    
    @Override
    public String toString() {
        return "WitherUpgrade(chanceModifier=" + this.getChanceModifier() + ", durationModifier=" + this.getDurationModifier() + ")";
    }
    
    public UpgradeIntegerModifier getChanceModifier() {
        return this.chanceModifier;
    }
    
    public WitherUpgrade setChanceModifier(final UpgradeIntegerModifier chanceModifier) {
        this.chanceModifier = chanceModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getDurationModifier() {
        return this.durationModifier;
    }
    
    public WitherUpgrade setDurationModifier(final UpgradeIntegerModifier durationModifier) {
        this.durationModifier = durationModifier;
        return this;
    }
}
