// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skills;

import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.OnHitSkill;
import de.Keyle.MyPet.api.skill.skilltree.Skill;

@SkillName(value = "Wither", translationNode = "Name.Skill.Wither")
public interface Wither extends Skill, OnHitSkill
{
    UpgradeComputer<Integer> getDuration();
    
    UpgradeComputer<Integer> getChance();
}
