// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeNumberModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Life;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Life")
public class LifeUpgrade implements Upgrade<Life>
{
    protected UpgradeNumberModifier lifeModifier;
    
    public LifeUpgrade() {
        this.lifeModifier = null;
    }
    
    @Override
    public void apply(final Life skill) {
        skill.getLife().addUpgrade(this.lifeModifier);
    }
    
    @Override
    public void invert(final Life skill) {
        skill.getLife().removeUpgrade(this.lifeModifier);
    }
    
    @Override
    public String toString() {
        return "LifeUpgrade(lifeModifier=" + this.getLifeModifier() + ")";
    }
    
    public UpgradeNumberModifier getLifeModifier() {
        return this.lifeModifier;
    }
    
    public LifeUpgrade setLifeModifier(final UpgradeNumberModifier lifeModifier) {
        this.lifeModifier = lifeModifier;
        return this;
    }
}
