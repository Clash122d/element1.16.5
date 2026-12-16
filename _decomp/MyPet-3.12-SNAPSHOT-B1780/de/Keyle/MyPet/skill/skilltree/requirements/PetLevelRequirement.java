// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skilltree.requirements;

import java.util.Iterator;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.configuration.settings.Setting;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import de.Keyle.MyPet.api.skill.skilltree.requirements.RequirementName;
import de.Keyle.MyPet.api.skill.skilltree.requirements.Requirement;

@RequirementName("PetLevel")
public class PetLevelRequirement implements Requirement
{
    @Override
    public boolean check(final Skilltree skilltree, final MyPet pet, final Settings settings) {
        final int level = pet.getExperience().getLevel();
        if (settings.map().containsKey("min") || settings.map().containsKey("max")) {
            boolean levelInRange = true;
            if (settings.map().containsKey("min") && Util.isInt(settings.map().get("min").getValue())) {
                levelInRange = (level >= Integer.parseInt(settings.map().get("min").getValue()));
            }
            if (settings.map().containsKey("max") && Util.isInt(settings.map().get("max").getValue())) {
                levelInRange = (levelInRange && level <= Integer.parseInt(settings.map().get("max").getValue()));
            }
            return levelInRange;
        }
        for (final Setting setting : settings.all()) {
            if (Util.isInt(setting.getKey())) {
                return level >= Integer.parseInt(setting.getKey());
            }
        }
        return true;
    }
}
