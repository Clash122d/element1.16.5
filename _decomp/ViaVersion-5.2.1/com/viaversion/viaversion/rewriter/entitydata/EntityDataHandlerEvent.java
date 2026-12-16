// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter.entitydata;

import java.util.List;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.data.entity.TrackedEntity;
import com.viaversion.viaversion.api.connection.UserConnection;

public interface EntityDataHandlerEvent
{
    UserConnection user();
    
    int entityId();
    
    TrackedEntity trackedEntity();
    
    default EntityType entityType() {
        return (this.trackedEntity() != null) ? this.trackedEntity().entityType() : null;
    }
    
    default int index() {
        return this.data().id();
    }
    
    default void setIndex(final int index) {
        this.data().setId(index);
    }
    
    EntityData data();
    
    void cancel();
    
    boolean cancelled();
    
    EntityData dataAtIndex(final int p0);
    
    List<EntityData> dataList();
    
    List<EntityData> extraData();
    
    default boolean hasExtraData() {
        return this.extraData() != null;
    }
    
    void createExtraData(final EntityData p0);
}
