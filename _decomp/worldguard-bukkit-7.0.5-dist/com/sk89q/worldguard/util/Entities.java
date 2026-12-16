// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util;

import com.sk89q.worldedit.entity.metadata.EntityProperties;
import com.sk89q.worldedit.entity.Entity;

public class Entities
{
    private Entities() {
    }
    
    public static boolean isIntensiveEntity(final Entity entity) {
        final EntityProperties properties = (EntityProperties)entity.getFacet((Class)EntityProperties.class);
        return properties != null && (properties.isItem() || properties.isTNT() || properties.isExperienceOrb() || properties.isFallingBlock() || (properties.isLiving() && !properties.isTamed() && !properties.isPlayerDerived() && !properties.isArmorStand()));
    }
}
