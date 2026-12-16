// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.hooks.types;

import de.Keyle.MyPet.api.skill.experience.MonsterExperience;
import org.bukkit.entity.Entity;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

public interface MonsterExperienceHook extends PluginHook
{
    MonsterExperience getMonsterExperience(final Entity p0);
}
