// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skills;

import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.util.Scheduler;
import de.Keyle.MyPet.api.skill.skilltree.Skill;

@SkillName(value = "Heal", translationNode = "Name.Skill.Heal")
public interface Heal extends Skill, Scheduler
{
    UpgradeComputer<Number> getHeal();
    
    UpgradeComputer<Integer> getTimer();
}
