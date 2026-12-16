// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeBooleanModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeNumberModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Pickup;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Pickup")
public class PickupUpgrade implements Upgrade<Pickup>
{
    protected UpgradeNumberModifier rangeModifier;
    protected UpgradeBooleanModifier pickupExpModifier;
    
    public PickupUpgrade() {
        this.rangeModifier = null;
        this.pickupExpModifier = null;
    }
    
    @Override
    public void apply(final Pickup skill) {
        skill.getRange().addUpgrade(this.rangeModifier);
        skill.getExpPickup().addUpgrade(this.pickupExpModifier);
    }
    
    @Override
    public void invert(final Pickup skill) {
        skill.getRange().removeUpgrade(this.rangeModifier);
        skill.getExpPickup().removeUpgrade(this.pickupExpModifier);
    }
    
    @Override
    public String toString() {
        return "PickupUpgrade(rangeModifier=" + this.getRangeModifier() + ", pickupExpModifier=" + this.getPickupExpModifier() + ")";
    }
    
    public UpgradeNumberModifier getRangeModifier() {
        return this.rangeModifier;
    }
    
    public PickupUpgrade setRangeModifier(final UpgradeNumberModifier rangeModifier) {
        this.rangeModifier = rangeModifier;
        return this;
    }
    
    public UpgradeBooleanModifier getPickupExpModifier() {
        return this.pickupExpModifier;
    }
    
    public PickupUpgrade setPickupExpModifier(final UpgradeBooleanModifier pickupExpModifier) {
        this.pickupExpModifier = pickupExpModifier;
        return this;
    }
}
