// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skilltree.requirements;

import java.util.Iterator;
import java.util.Set;
import de.Keyle.MyPet.api.util.configuration.settings.Setting;
import java.util.HashSet;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import de.Keyle.MyPet.api.skill.skilltree.requirements.RequirementName;
import de.Keyle.MyPet.api.skill.skilltree.requirements.Requirement;

@RequirementName("Skilltree")
public class SkilltreeRequirement implements Requirement
{
    @Override
    public boolean check(final Skilltree skilltree, final MyPet pet, final Settings settings) {
        if (pet.getSkilltree() == null) {
            return false;
        }
        final Set<String> neededSkilltrees = new HashSet<String>();
        for (final Setting setting : settings.all()) {
            if (!setting.getValue().isEmpty()) {
                neededSkilltrees.add(setting.getValue());
            }
        }
        return neededSkilltrees.contains(pet.getSkilltree().getName());
    }
}
