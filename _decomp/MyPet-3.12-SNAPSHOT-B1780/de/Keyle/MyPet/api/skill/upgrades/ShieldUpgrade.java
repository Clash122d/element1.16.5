// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeIntegerModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Shield;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Shield")
public class ShieldUpgrade implements Upgrade<Shield>
{
    protected UpgradeIntegerModifier chanceModifier;
    protected UpgradeIntegerModifier redirectedDamageModifier;
    
    public ShieldUpgrade() {
        this.chanceModifier = null;
        this.redirectedDamageModifier = null;
    }
    
    @Override
    public void apply(final Shield skill) {
        skill.getChance().addUpgrade(this.chanceModifier);
        skill.getRedirectedDamage().addUpgrade(this.redirectedDamageModifier);
    }
    
    @Override
    public void invert(final Shield skill) {
        skill.getChance().removeUpgrade(this.chanceModifier);
        skill.getRedirectedDamage().removeUpgrade(this.redirectedDamageModifier);
    }
    
    @Override
    public String toString() {
        return "ShieldUpgrade(chanceModifier=" + this.getChanceModifier() + ", redirectedDamageModifier=" + this.getRedirectedDamageModifier() + ")";
    }
    
    public UpgradeIntegerModifier getChanceModifier() {
        return this.chanceModifier;
    }
    
    public ShieldUpgrade setChanceModifier(final UpgradeIntegerModifier chanceModifier) {
        this.chanceModifier = chanceModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getRedirectedDamageModifier() {
        return this.redirectedDamageModifier;
    }
    
    public ShieldUpgrade setRedirectedDamageModifier(final UpgradeIntegerModifier redirectedDamageModifier) {
        this.redirectedDamageModifier = redirectedDamageModifier;
        return this;
    }
}
