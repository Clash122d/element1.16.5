// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.experience.modifier;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.MyPet;

public class PermissionModifier extends ExperienceModifier
{
    MyPet myPet;
    
    public PermissionModifier(final MyPet myPet) {
        this.myPet = myPet;
    }
    
    @Override
    public double modify(double experience, final double baseExperience) {
        if (Configuration.LevelSystem.Experience.Modifier.PERMISSION) {
            final Player owner = this.myPet.getOwner().getPlayer();
            if (owner != null) {
                if (owner.hasPermission("MyPet.experience.multiplier.250")) {
                    experience *= 2.5;
                }
                else if (owner.hasPermission("MyPet.experience.multiplier.225")) {
                    experience *= 2.25;
                }
                else if (owner.hasPermission("MyPet.experience.multiplier.200")) {
                    experience *= 2.0;
                }
                else if (owner.hasPermission("MyPet.experience.multiplier.175")) {
                    experience *= 1.75;
                }
                else if (owner.hasPermission("MyPet.experience.multiplier.150")) {
                    experience *= 1.5;
                }
                else if (owner.hasPermission("MyPet.experience.multiplier.125")) {
                    experience *= 1.25;
                }
            }
        }
        return experience;
    }
}
