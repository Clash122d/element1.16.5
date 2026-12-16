// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.upgrades;

import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeBooleanModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeNumberModifier;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skills.Backpack;
import de.Keyle.MyPet.api.skill.Upgrade;

@SkillName("Backpack")
public class BackpackUpgrade implements Upgrade<Backpack>
{
    protected UpgradeNumberModifier rowsModifier;
    protected UpgradeBooleanModifier dropOnDeathModifier;
    
    public BackpackUpgrade() {
        this.rowsModifier = null;
        this.dropOnDeathModifier = null;
    }
    
    @Override
    public void apply(final Backpack skill) {
        skill.getRows().addUpgrade(this.rowsModifier);
        skill.getDropOnDeath().addUpgrade(this.dropOnDeathModifier);
    }
    
    @Override
    public void invert(final Backpack skill) {
        skill.getRows().removeUpgrade(this.rowsModifier);
        skill.getDropOnDeath().removeUpgrade(this.dropOnDeathModifier);
    }
    
    @Override
    public String toString() {
        return "BackpackUpgrade(rowsModifier=" + this.getRowsModifier() + ", dropOnDeathModifier=" + this.getDropOnDeathModifier() + ")";
    }
    
    public UpgradeNumberModifier getRowsModifier() {
        return this.rowsModifier;
    }
    
    public BackpackUpgrade setRowsModifier(final UpgradeNumberModifier rowsModifier) {
        this.rowsModifier = rowsModifier;
        return this;
    }
    
    public UpgradeBooleanModifier getDropOnDeathModifier() {
        return this.dropOnDeathModifier;
    }
    
    public BackpackUpgrade setDropOnDeathModifier(final UpgradeBooleanModifier dropOnDeathModifier) {
        this.dropOnDeathModifier = dropOnDeathModifier;
        return this;
    }
}
