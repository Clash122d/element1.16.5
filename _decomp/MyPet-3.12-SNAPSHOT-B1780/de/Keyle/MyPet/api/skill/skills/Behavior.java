// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skills;

import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.util.NBTStorage;
import de.Keyle.MyPet.api.skill.ActiveSkill;
import de.Keyle.MyPet.api.util.Scheduler;
import de.Keyle.MyPet.api.skill.skilltree.Skill;

@SkillName(value = "Behavior", translationNode = "Name.Skill.Behavior")
public interface Behavior extends Skill, Scheduler, ActiveSkill, NBTStorage
{
    void setBehavior(final BehaviorMode p0);
    
    BehaviorMode getBehavior();
    
    UpgradeComputer<Boolean> getFarmBehavior();
    
    UpgradeComputer<Boolean> getRaidBehavior();
    
    UpgradeComputer<Boolean> getDuelBehavior();
    
    UpgradeComputer<Boolean> getAggressiveBehavior();
    
    UpgradeComputer<Boolean> getFriendlyBehavior();
    
    public enum BehaviorMode
    {
        Normal, 
        Friendly, 
        Aggressive, 
        Raid, 
        Farm, 
        Duel;
    }
}
