// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skills;

import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skilltree.Skill;

@SkillName(value = "Control", translationNode = "Name.Skill.Control")
public interface Control extends Skill
{
    UpgradeComputer<Boolean> getActive();
}
