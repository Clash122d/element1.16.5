// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.utils;

import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import com.froobworld.saml.data.FrozenEntityData;
import org.bukkit.entity.LivingEntity;
import com.froobworld.saml.Saml;

public class EntityFreezer
{
    public static void freezeEntity(final Saml saml, final LivingEntity entity, final FrozenEntityData frozenEntityData) {
        entity.setAI(false);
        frozenEntityData.setAsFrozenEntityData(saml, entity);
    }
    
    public static void unfreezeEntity(final Saml saml, final LivingEntity entity) {
        entity.setAI(true);
        entity.setVelocity(new Vector());
        FrozenEntityData.stripOfFrozenEntityData(saml, entity);
    }
    
    public static boolean isFrozen(final LivingEntity entity) {
        return !entity.hasAI() && !(entity instanceof Player) && !(entity instanceof ArmorStand);
    }
    
    public static boolean isSamlFrozen(final Saml saml, final LivingEntity entity) {
        return isFrozen(entity) && FrozenEntityData.getFrozenEntityData(saml, entity).isPresent();
    }
}
