// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.entity;

import com.sk89q.worldedit.world.entity.EntityTypes;
import com.google.common.base.Preconditions;
import com.sk89q.jnbt.CompoundTag;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.util.concurrency.LazyReference;
import com.sk89q.worldedit.world.entity.EntityType;
import com.sk89q.worldedit.world.NbtValued;

public class BaseEntity implements NbtValued
{
    private final EntityType type;
    @Nullable
    private LazyReference<CompoundBinaryTag> nbtData;
    
    @Deprecated
    public BaseEntity(final EntityType type, final CompoundTag nbtData) {
        this(type);
        this.setNbtData(nbtData);
    }
    
    public BaseEntity(final EntityType type, final LazyReference<CompoundBinaryTag> nbtData) {
        this(type);
        this.setNbtReference(nbtData);
    }
    
    public BaseEntity(final EntityType type) {
        this.type = type;
    }
    
    public BaseEntity(final BaseEntity other) {
        Preconditions.checkNotNull((Object)other);
        this.type = other.getType();
        this.setNbtReference(other.getNbtReference());
    }
    
    @Nullable
    @Override
    public LazyReference<CompoundBinaryTag> getNbtReference() {
        return this.nbtData;
    }
    
    @Override
    public void setNbtReference(@Nullable final LazyReference<CompoundBinaryTag> nbtData) {
        this.nbtData = nbtData;
    }
    
    public EntityType getType() {
        return this.type;
    }
    
    public BaseEntity(final CompoundTag tag) {
        this(EntityTypes.parse(tag.getString("Id")), tag);
    }
}
