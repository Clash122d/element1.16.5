// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skilltree.requirements;

import java.util.Iterator;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.api.util.configuration.settings.Setting;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import de.Keyle.MyPet.api.skill.skilltree.requirements.RequirementName;
import de.Keyle.MyPet.api.skill.skilltree.requirements.Requirement;

@RequirementName("Permission")
public class PermissionRequirement implements Requirement
{
    @Override
    public boolean check(final Skilltree skilltree, final MyPet pet, final Settings settings) {
        final Player player = pet.getOwner().getPlayer();
        String permission = "MyPet.skilltree." + skilltree.getName();
        for (final Setting setting : settings.all()) {
            if (setting.getValue() != null && !setting.getValue().isEmpty()) {
                permission = "MyPet.skilltree." + setting.getValue();
            }
        }
        return Permissions.has(player, permission);
    }
}
