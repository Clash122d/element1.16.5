// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeBooleanModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Sprint;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Sprint")
public class SprintUpgrade implements Upgrade<Sprint>
{
    protected UpgradeBooleanModifier activeModifier;
    
    public SprintUpgrade() {
        this.activeModifier = null;
    }
    
    @Override
    public void apply(final Sprint skill) {
        skill.getActive().addUpgrade(this.activeModifier);
    }
    
    @Override
    public void invert(final Sprint skill) {
        skill.getActive().removeUpgrade(this.activeModifier);
    }
    
    @Override
    public String toString() {
        return "SprintUpgrade(activeModifier=" + this.getActiveModifier() + ")";
    }
    
    public UpgradeBooleanModifier getActiveModifier() {
        return this.activeModifier;
    }
    
    public SprintUpgrade setActiveModifier(final UpgradeBooleanModifier activeModifier) {
        this.activeModifier = activeModifier;
        return this;
    }
}
