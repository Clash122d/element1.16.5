// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeNumberModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeIntegerModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Lightning;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Lightning")
public class LightningUpgrade implements Upgrade<Lightning>
{
    protected UpgradeIntegerModifier chanceModifier;
    protected UpgradeNumberModifier damageModifier;
    
    public LightningUpgrade() {
        this.chanceModifier = null;
        this.damageModifier = null;
    }
    
    @Override
    public void apply(final Lightning skill) {
        skill.getChance().addUpgrade(this.chanceModifier);
        skill.getDamage().addUpgrade(this.damageModifier);
    }
    
    @Override
    public void invert(final Lightning skill) {
        skill.getChance().removeUpgrade(this.chanceModifier);
        skill.getDamage().removeUpgrade(this.damageModifier);
    }
    
    @Override
    public String toString() {
        return "LightningUpgrade(chanceModifier=" + this.getChanceModifier() + ", damageModifier=" + this.getDamageModifier() + ")";
    }
    
    public UpgradeIntegerModifier getChanceModifier() {
        return this.chanceModifier;
    }
    
    public LightningUpgrade setChanceModifier(final UpgradeIntegerModifier chanceModifier) {
        this.chanceModifier = chanceModifier;
        return this;
    }
    
    public UpgradeNumberModifier getDamageModifier() {
        return this.damageModifier;
    }
    
    public LightningUpgrade setDamageModifier(final UpgradeNumberModifier damageModifier) {
        this.damageModifier = damageModifier;
        return this;
    }
}
