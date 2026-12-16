// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity;

import de.Keyle.MyPet.api.exceptions.MyPetTypeNotFoundException;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.EntityType;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_19_R1_2")
public class MyPetInfo extends de.Keyle.MyPet.api.entity.MyPetInfo
{
    @Override
    public boolean isLeashableEntityType(final EntityType bukkitType) {
        if (bukkitType == EntityType.ENDER_DRAGON) {
            return MyPetApi.getPluginHookManager().isHookActive("ProtocolLib");
        }
        try {
            final MyPetType type = MyPetType.byEntityTypeName(bukkitType.name());
            return type != null;
        }
        catch (final MyPetTypeNotFoundException e) {
            return false;
        }
    }
}
