// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.experience.modifier;

import de.Keyle.MyPet.api.Configuration;

public class GlobalModifier extends ExperienceModifier
{
    @Override
    public double modify(final double experience, final double baseExperience) {
        return experience * Configuration.LevelSystem.Experience.Modifier.GLOBAL;
    }
}
