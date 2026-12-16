// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeEnumModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeIntegerModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeNumberModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Ranged;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Ranged")
public class RangedUpgrade implements Upgrade<Ranged>
{
    protected UpgradeNumberModifier damageModifier;
    protected UpgradeIntegerModifier rateOfFireModifier;
    protected UpgradeEnumModifier<Ranged.Projectile> projectileModifier;
    
    public RangedUpgrade() {
        this.damageModifier = null;
        this.rateOfFireModifier = null;
        this.projectileModifier = null;
    }
    
    @Override
    public void apply(final Ranged skill) {
        skill.getDamage().addUpgrade(this.damageModifier);
        skill.getRateOfFire().addUpgrade(this.rateOfFireModifier);
        skill.getProjectile().addUpgrade(this.projectileModifier);
    }
    
    @Override
    public void invert(final Ranged skill) {
        skill.getDamage().removeUpgrade(this.damageModifier);
        skill.getRateOfFire().removeUpgrade(this.rateOfFireModifier);
        skill.getProjectile().removeUpgrade(this.projectileModifier);
    }
    
    @Override
    public String toString() {
        return "RangedUpgrade(damageModifier=" + this.getDamageModifier() + ", rateOfFireModifier=" + this.getRateOfFireModifier() + ", projectileModifier=" + this.getProjectileModifier() + ")";
    }
    
    public UpgradeNumberModifier getDamageModifier() {
        return this.damageModifier;
    }
    
    public RangedUpgrade setDamageModifier(final UpgradeNumberModifier damageModifier) {
        this.damageModifier = damageModifier;
        return this;
    }
    
    public UpgradeIntegerModifier getRateOfFireModifier() {
        return this.rateOfFireModifier;
    }
    
    public RangedUpgrade setRateOfFireModifier(final UpgradeIntegerModifier rateOfFireModifier) {
        this.rateOfFireModifier = rateOfFireModifier;
        return this;
    }
    
    public UpgradeEnumModifier<Ranged.Projectile> getProjectileModifier() {
        return this.projectileModifier;
    }
    
    public RangedUpgrade setProjectileModifier(final UpgradeEnumModifier<Ranged.Projectile> projectileModifier) {
        this.projectileModifier = projectileModifier;
        return this;
    }
}
