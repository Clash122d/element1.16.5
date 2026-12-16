// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_21to1_21_2.storage;

import java.util.ArrayList;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import java.util.List;
import java.util.UUID;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_21_2;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;

public final class EntityTracker1_21_2 extends EntityTrackerBase
{
    private final Int2ObjectMap<BoatEntity> boats;
    
    public EntityTracker1_21_2(final UserConnection connection) {
        super(connection, EntityTypes1_21_2.PLAYER);
        this.boats = new Int2ObjectOpenHashMap<BoatEntity>();
    }
    
    public BoatEntity trackBoatEntity(final int entityId, final UUID uuid, final int data) {
        final BoatEntity entity = new BoatEntity(uuid, data);
        this.boats.put(entityId, entity);
        return entity;
    }
    
    public BoatEntity trackedBoatEntity(final int entityId) {
        return this.boats.get(entityId);
    }
    
    @Override
    public void removeEntity(final int id) {
        super.removeEntity(id);
        this.boats.remove(id);
    }
    
    public void updateBoatType(final int entityId, final EntityType type) {
        final BoatEntity entity = this.boats.get(entityId);
        this.removeEntity(entityId);
        this.boats.put(entityId, entity);
        this.addEntity(entityId, type);
    }
    
    public static class BoatEntity
    {
        private final List<EntityData> entityData;
        private final UUID uuid;
        private final int data;
        private double x;
        private double y;
        private double z;
        private float yaw;
        private float pitch;
        private int[] passengers;
        
        public BoatEntity(final UUID uuid, final int data) {
            this.entityData = new ArrayList<EntityData>();
            this.uuid = uuid;
            this.data = data;
        }
        
        public void setPosition(final double x, final double y, final double z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
        
        public void setRotation(final float yaw, final float pitch) {
            this.yaw = yaw;
            this.pitch = pitch;
        }
        
        public void setPassengers(final int[] passengers) {
            this.passengers = passengers;
        }
        
        public UUID uuid() {
            return this.uuid;
        }
        
        public int data() {
            return this.data;
        }
        
        public double x() {
            return this.x;
        }
        
        public double y() {
            return this.y;
        }
        
        public double z() {
            return this.z;
        }
        
        public float yaw() {
            return this.yaw;
        }
        
        public float pitch() {
            return this.pitch;
        }
        
        public List<EntityData> entityData() {
            return this.entityData;
        }
        
        public int[] passengers() {
            return this.passengers;
        }
    }
}
