// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeBooleanModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Control;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Control")
public class ControlUpgrade implements Upgrade<Control>
{
    protected UpgradeBooleanModifier activeModifier;
    
    public ControlUpgrade() {
        this.activeModifier = null;
    }
    
    @Override
    public void apply(final Control skill) {
        skill.getActive().addUpgrade(this.activeModifier);
    }
    
    @Override
    public void invert(final Control skill) {
        skill.getActive().removeUpgrade(this.activeModifier);
    }
    
    @Override
    public String toString() {
        return "ControlUpgrade(activeModifier=" + this.getActiveModifier() + ")";
    }
    
    public UpgradeBooleanModifier getActiveModifier() {
        return this.activeModifier;
    }
    
    public ControlUpgrade setActiveModifier(final UpgradeBooleanModifier activeModifier) {
        this.activeModifier = activeModifier;
        return this;
    }
}
