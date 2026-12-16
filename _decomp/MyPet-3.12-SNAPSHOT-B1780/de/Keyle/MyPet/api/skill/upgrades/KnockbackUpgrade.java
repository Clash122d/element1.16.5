// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeIntegerModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Knockback;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Knockback")
public class KnockbackUpgrade implements Upgrade<Knockback>
{
    protected UpgradeIntegerModifier chanceModifier;
    
    public KnockbackUpgrade() {
        this.chanceModifier = null;
    }
    
    @Override
    public void apply(final Knockback skill) {
        skill.getChance().addUpgrade(this.chanceModifier);
    }
    
    @Override
    public void invert(final Knockback skill) {
        skill.getChance().removeUpgrade(this.chanceModifier);
    }
    
    @Override
    public String toString() {
        return "KnockbackUpgrade(chanceModifier=" + this.getChanceModifier() + ")";
    }
    
    public UpgradeIntegerModifier getChanceModifier() {
        return this.chanceModifier;
    }
    
    public KnockbackUpgrade setChanceModifier(final UpgradeIntegerModifier chanceModifier) {
        this.chanceModifier = chanceModifier;
        return this;
    }
}
