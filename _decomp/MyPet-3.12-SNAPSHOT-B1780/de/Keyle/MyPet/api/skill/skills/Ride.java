// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skills;

import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skilltree.Skill;

@SkillName(value = "Ride", translationNode = "Name.Skill.Ride")
public interface Ride extends Skill
{
    UpgradeComputer<Boolean> getActive();
    
    UpgradeComputer<Integer> getSpeedIncrease();
    
    UpgradeComputer<Number> getJumpHeight();
    
    UpgradeComputer<Number> getFlyLimit();
    
    UpgradeComputer<Number> getFlyRegenRate();
    
    UpgradeComputer<Boolean> getCanFly();
}
