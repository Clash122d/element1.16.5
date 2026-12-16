// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.utils;

import org.bukkit.entity.WaterMob;
import org.bukkit.entity.Raider;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Flying;
import org.bukkit.entity.Fish;
import org.bukkit.entity.Animals;
import org.bukkit.entity.Ambient;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.entity.LivingEntity;

public class EntityUtils
{
    public static Set<String> getTypeIdentifiers(final LivingEntity entity) {
        final Set<String> identifiers = new HashSet<String>();
        identifiers.add(entity.getType().name());
        if (entity instanceof Ambient) {
            identifiers.add("ambient");
        }
        if (entity instanceof Animals) {
            identifiers.add("animal");
        }
        if (CompatibilityUtils.FISH_EXIST && entity instanceof Fish) {
            identifiers.add("fish");
        }
        if (entity instanceof Flying) {
            identifiers.add("flying");
        }
        if (entity instanceof Monster) {
            identifiers.add("monster");
        }
        if (CompatibilityUtils.RAIDERS_EXIST && entity instanceof Raider) {
            identifiers.add("raider");
        }
        if (entity instanceof WaterMob) {
            identifiers.add("watermob");
        }
        return identifiers;
    }
}
