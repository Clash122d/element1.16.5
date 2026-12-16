// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skills;

import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.OnHitSkill;
import de.Keyle.MyPet.api.skill.skilltree.Skill;

@SkillName(value = "Lightning", translationNode = "Name.Skill.Lightning")
public interface Lightning extends Skill, OnHitSkill
{
    UpgradeComputer<Integer> getChance();
    
    UpgradeComputer<Number> getDamage();
}
