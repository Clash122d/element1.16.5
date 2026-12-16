// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skills;

import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.ActiveSkill;
import de.Keyle.MyPet.api.util.NBTStorage;
import de.Keyle.MyPet.api.util.Scheduler;
import de.Keyle.MyPet.api.skill.skilltree.Skill;

@SkillName(value = "Pickup", translationNode = "Name.Skill.Pickup")
public interface Pickup extends Skill, Scheduler, NBTStorage, ActiveSkill
{
    UpgradeComputer<Number> getRange();
    
    UpgradeComputer<Boolean> getExpPickup();
}
