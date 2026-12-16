// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.data.entity;

import com.viaversion.viaversion.util.Key;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.data.entity.StoredEntityData;
import java.util.Collections;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap;
import com.viaversion.viaversion.api.data.entity.DimensionData;
import java.util.Map;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.data.entity.TrackedEntity;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;
import com.viaversion.viaversion.api.data.entity.ClientEntityIdChangeListener;
import com.viaversion.viaversion.api.data.entity.EntityTracker;

public class EntityTrackerBase implements EntityTracker, ClientEntityIdChangeListener
{
    protected final Int2ObjectMap<TrackedEntity> entities;
    private final UserConnection connection;
    private final EntityType playerType;
    private Integer clientEntityId;
    private int currentWorldSectionHeight;
    private int currentMinY;
    private String currentWorld;
    private int biomesSent;
    private Map<String, DimensionData> dimensions;
    
    public EntityTrackerBase(final UserConnection connection, final EntityType playerType) {
        this.entities = new Int2ObjectOpenHashMap<TrackedEntity>();
        this.currentWorldSectionHeight = -1;
        this.biomesSent = -1;
        this.dimensions = Collections.emptyMap();
        this.connection = connection;
        this.playerType = playerType;
    }
    
    @Override
    public UserConnection user() {
        return this.connection;
    }
    
    @Override
    public void addEntity(final int id, final EntityType type) {
        this.entities.put(id, new TrackedEntityImpl(type));
    }
    
    @Override
    public boolean hasEntity(final int id) {
        return this.entities.containsKey(id);
    }
    
    @Override
    public TrackedEntity entity(final int entityId) {
        return this.entities.get(entityId);
    }
    
    @Override
    public EntityType entityType(final int id) {
        final TrackedEntity entity = this.entities.get(id);
        return (entity != null) ? entity.entityType() : null;
    }
    
    @Override
    public StoredEntityData entityData(final int id) {
        final TrackedEntity entity = this.entities.get(id);
        return (entity != null) ? entity.data() : null;
    }
    
    @Override
    public StoredEntityData entityDataIfPresent(final int id) {
        final TrackedEntity entity = this.entities.get(id);
        return (entity != null && entity.hasData()) ? entity.data() : null;
    }
    
    @Override
    public void removeEntity(final int id) {
        this.entities.remove(id);
    }
    
    @Override
    public void clearEntities() {
        for (final int id : this.entities.keySet().toIntArray()) {
            this.removeEntity(id);
        }
        if (this.clientEntityId != null) {
            this.entities.put((int)this.clientEntityId, new TrackedEntityImpl(this.playerType));
        }
    }
    
    @Override
    public boolean hasClientEntityId() {
        return this.clientEntityId != null;
    }
    
    @Override
    public int clientEntityId() throws IllegalStateException {
        if (this.clientEntityId == null) {
            throw new IllegalStateException("Client entity id not set");
        }
        return this.clientEntityId;
    }
    
    @Override
    public void setClientEntityId(final int clientEntityId) {
        Preconditions.checkNotNull((Object)this.playerType);
        final TrackedEntity oldEntity;
        if (this.clientEntityId != null && (oldEntity = this.entities.remove((int)this.clientEntityId)) != null) {
            this.entities.put(clientEntityId, oldEntity);
        }
        else {
            this.entities.put(clientEntityId, new TrackedEntityImpl(this.playerType));
        }
        this.clientEntityId = clientEntityId;
    }
    
    @Override
    public int currentWorldSectionHeight() {
        return this.currentWorldSectionHeight;
    }
    
    @Override
    public void setCurrentWorldSectionHeight(final int currentWorldSectionHeight) {
        this.currentWorldSectionHeight = currentWorldSectionHeight;
    }
    
    @Override
    public int currentMinY() {
        return this.currentMinY;
    }
    
    @Override
    public void setCurrentMinY(final int currentMinY) {
        this.currentMinY = currentMinY;
    }
    
    @Override
    public String currentWorld() {
        return this.currentWorld;
    }
    
    @Override
    public void setCurrentWorld(final String currentWorld) {
        this.currentWorld = currentWorld;
    }
    
    @Override
    public int biomesSent() {
        return this.biomesSent;
    }
    
    @Override
    public void setBiomesSent(final int biomesSent) {
        this.biomesSent = biomesSent;
    }
    
    @Override
    public EntityType playerType() {
        return this.playerType;
    }
    
    @Override
    public DimensionData dimensionData(final String dimension) {
        return this.dimensions.get(Key.stripMinecraftNamespace(dimension));
    }
    
    @Override
    public DimensionData dimensionData(final int dimensionId) {
        return this.dimensions.values().stream().filter(data -> data.id() == dimensionId).findFirst().orElse(null);
    }
    
    @Override
    public void setDimensions(final Map<String, DimensionData> dimensions) {
        this.dimensions = dimensions;
    }
}
