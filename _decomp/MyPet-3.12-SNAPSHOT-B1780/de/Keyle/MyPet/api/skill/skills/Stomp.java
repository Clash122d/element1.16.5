// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skills;

import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.OnHitSkill;
import de.Keyle.MyPet.api.skill.skilltree.Skill;

@SkillName(value = "Stomp", translationNode = "Name.Skill.Stomp")
public interface Stomp extends Skill, OnHitSkill
{
    UpgradeComputer<Integer> getChance();
    
    UpgradeComputer<Number> getDamage();
}
