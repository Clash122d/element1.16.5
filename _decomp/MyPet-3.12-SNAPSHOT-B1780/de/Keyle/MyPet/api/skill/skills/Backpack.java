// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skills;

import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.util.inventory.CustomInventory;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.ActiveSkill;
import de.Keyle.MyPet.api.util.NBTStorage;
import de.Keyle.MyPet.api.skill.skilltree.Skill;

@SkillName(value = "Backpack", translationNode = "Name.Skill.Inventory")
public interface Backpack extends Skill, NBTStorage, ActiveSkill
{
    CustomInventory getInventory();
    
    UpgradeComputer<Boolean> getDropOnDeath();
    
    UpgradeComputer<Number> getRows();
}
