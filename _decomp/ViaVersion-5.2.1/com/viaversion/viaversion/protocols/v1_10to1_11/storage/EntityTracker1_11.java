// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_10to1_11.storage;

import com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_11;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.libs.fastutil.ints.IntSet;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;

public class EntityTracker1_11 extends EntityTrackerBase
{
    private final IntSet holograms;
    
    public EntityTracker1_11(final UserConnection user) {
        super(user, EntityTypes1_11.EntityType.PLAYER);
        this.holograms = new IntOpenHashSet();
    }
    
    @Override
    public void removeEntity(final int entityId) {
        super.removeEntity(entityId);
        this.removeHologram(entityId);
    }
    
    public boolean addHologram(final int entId) {
        return this.holograms.add(entId);
    }
    
    public boolean isHologram(final int entId) {
        return this.holograms.contains(entId);
    }
    
    public void removeHologram(final int entId) {
        this.holograms.remove(entId);
    }
}
