// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter.entitydata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import java.util.List;
import com.viaversion.viaversion.api.data.entity.TrackedEntity;
import com.viaversion.viaversion.api.connection.UserConnection;

public class EntityDataHandlerEventImpl implements EntityDataHandlerEvent
{
    private final UserConnection connection;
    private final TrackedEntity trackedEntity;
    private final int entityId;
    private final List<EntityData> dataList;
    private final EntityData data;
    private List<EntityData> extraData;
    private boolean cancel;
    
    public EntityDataHandlerEventImpl(final UserConnection connection, final TrackedEntity trackedEntity, final int entityId, final EntityData data, final List<EntityData> dataList) {
        this.connection = connection;
        this.trackedEntity = trackedEntity;
        this.entityId = entityId;
        this.data = data;
        this.dataList = dataList;
    }
    
    @Override
    public UserConnection user() {
        return this.connection;
    }
    
    @Override
    public int entityId() {
        return this.entityId;
    }
    
    @Override
    public TrackedEntity trackedEntity() {
        return this.trackedEntity;
    }
    
    @Override
    public EntityData data() {
        return this.data;
    }
    
    @Override
    public void cancel() {
        this.cancel = true;
    }
    
    @Override
    public boolean cancelled() {
        return this.cancel;
    }
    
    @Override
    public EntityData dataAtIndex(final int index) {
        for (final EntityData data : this.dataList) {
            if (index == data.id()) {
                return data;
            }
        }
        return null;
    }
    
    @Override
    public List<EntityData> dataList() {
        return Collections.unmodifiableList((List<? extends EntityData>)this.dataList);
    }
    
    @Override
    public List<EntityData> extraData() {
        return this.extraData;
    }
    
    @Override
    public void createExtraData(final EntityData entityData) {
        if (this.extraData == null) {
            this.extraData = new ArrayList<EntityData>();
        }
        this.extraData.add(entityData);
    }
}
