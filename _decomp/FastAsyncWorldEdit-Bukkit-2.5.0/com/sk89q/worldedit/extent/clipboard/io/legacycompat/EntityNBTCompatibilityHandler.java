// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io.legacycompat;

import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.entity.EntityType;

public interface EntityNBTCompatibilityHandler
{
    boolean isAffectedEntity(final EntityType type, final CompoundTag entityTag);
    
    CompoundTag updateNBT(final EntityType type, final CompoundTag entityTag);
}
