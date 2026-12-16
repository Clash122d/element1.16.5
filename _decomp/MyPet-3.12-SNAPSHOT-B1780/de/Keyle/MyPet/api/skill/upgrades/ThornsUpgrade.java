// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeIntegerModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Thorns;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Thorns")
public class ThornsUpgrade implements Upgrade<Thorns>
{
    protected UpgradeIntegerModifier chanceModifier;
    protected UpgradeIntegerModifier reflectedDamageModifier;
    
    public ThornsUpgrade() {
        this.chanceModifier = null;
        this.reflectedDamageModifier = null;
    }
    
    @Override
    public void apply(final Thorns skill) {
        skill.getChance().addUpgrade(this.chanceModifier);
        skill.getReflectedDamage().addUpgrade(this.reflectedDamageModifier);
    }
    
    @Override
    public void invert(final Thorns skill) {
        skill.getChance().removeUpgrade(this.chanceModifier);
        skill.getReflectedDamage().removeUpgrade(this.reflectedDamageModifier);
    }
    
    @Override
    public String toString() {
        return "ThornsUpgrade(chanceModifier=" + this.getChanceModifier() + ", reflectedDamageModifier=" + this.getReflectedDamageModifier() + ")";
    }
    
    public UpgradeIntegerModifier getChanceModifier() {
        return this.chanceModifier;
    }
    
    public ThornsUpgrade setChanceModifier(final UpgradeIntegerModifier chanceModifier) {
        this.chanceModifier = chanceModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getReflectedDamageModifier() {
        return this.reflectedDamageModifier;
    }
    
    public ThornsUpgrade setReflectedDamageModifier(final UpgradeIntegerModifier reflectedDamageModifier) {
        this.reflectedDamageModifier = reflectedDamageModifier;
        return this;
    }
}
