// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skills;

import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.OnDamageByEntitySkill;
import de.Keyle.MyPet.api.skill.skilltree.Skill;

@SkillName(value = "Thorns", translationNode = "Name.Skill.Thorns")
public interface Thorns extends Skill, OnDamageByEntitySkill
{
    UpgradeComputer<Integer> getReflectedDamage();
    
    UpgradeComputer<Integer> getChance();
}
