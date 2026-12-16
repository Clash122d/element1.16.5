// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skills;

import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.skilltree.Skill;

@SkillName(value = "Ranged", translationNode = "Name.Skill.Ranged")
public interface Ranged extends Skill
{
    UpgradeComputer<Integer> getRateOfFire();
    
    UpgradeComputer<Number> getDamage();
    
    UpgradeComputer<Projectile> getProjectile();
    
    public enum Projectile
    {
        Arrow, 
        Snowball, 
        LargeFireball, 
        SmallFireball, 
        WitherSkull, 
        Egg, 
        DragonFireball, 
        Trident, 
        EnderPearl, 
        LlamaSpit;
    }
}
