// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeNumberModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Damage;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Damage")
public class DamageUpgrade implements Upgrade<Damage>
{
    protected UpgradeNumberModifier damageModifier;
    
    public DamageUpgrade() {
        this.damageModifier = null;
    }
    
    @Override
    public void apply(final Damage skill) {
        skill.getDamage().addUpgrade(this.damageModifier);
    }
    
    @Override
    public void invert(final Damage skill) {
        skill.getDamage().removeUpgrade(this.damageModifier);
    }
    
    @Override
    public String toString() {
        return "DamageUpgrade(damageModifier=" + this.getDamageModifier() + ")";
    }
    
    public UpgradeNumberModifier getDamageModifier() {
        return this.damageModifier;
    }
    
    public DamageUpgrade setDamageModifier(final UpgradeNumberModifier damageModifier) {
        this.damageModifier = damageModifier;
        return this;
    }
}
