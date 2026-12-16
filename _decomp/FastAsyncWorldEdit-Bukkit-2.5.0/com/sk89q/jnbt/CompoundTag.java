// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import java.util.HashMap;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.jnbt.NumberTag;
import com.sk89q.worldedit.math.Vector3;
import java.util.UUID;
import java.util.Collections;
import java.util.List;
import com.sk89q.worldedit.util.nbt.NumberBinaryTag;
import java.util.Iterator;
import com.google.common.collect.ImmutableMap;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.google.common.collect.Maps;
import com.sk89q.worldedit.util.nbt.BinaryTagLike;
import java.util.Map;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;

@Deprecated
public class CompoundTag extends Tag
{
    private final CompoundBinaryTag innerTag;
    
    public CompoundTag(final Map<String, Tag> value) {
        this(CompoundBinaryTag.builder().put(Maps.transformValues((Map)value, BinaryTagLike::asBinaryTag)).build());
    }
    
    public CompoundTag(final CompoundBinaryTag adventureTag) {
        this.innerTag = adventureTag;
    }
    
    public boolean containsKey(final String key) {
        return this.innerTag.keySet().contains(key);
    }
    
    @Override
    public Map<String, Tag> getValue() {
        final ImmutableMap.Builder<String, Tag> map = (ImmutableMap.Builder<String, Tag>)ImmutableMap.builder();
        for (final String key : this.innerTag.keySet()) {
            map.put((Object)key, (Object)AdventureNBTConverter.fromAdventure(this.innerTag.get(key)));
        }
        return (Map<String, Tag>)map.build();
    }
    
    public CompoundTag setValue(final Map<String, Tag> value) {
        return new CompoundTag(value);
    }
    
    public CompoundTagBuilder createBuilder() {
        return new CompoundTagBuilder(this.innerTag);
    }
    
    public byte[] getByteArray(final String key) {
        return this.innerTag.getByteArray(key);
    }
    
    public byte getByte(final String key) {
        return this.innerTag.getByte(key);
    }
    
    public double getDouble(final String key) {
        return this.innerTag.getDouble(key);
    }
    
    public double asDouble(final String key) {
        final BinaryTag tag = this.innerTag.get(key);
        if (tag instanceof final NumberBinaryTag numberBinaryTag) {
            return numberBinaryTag.doubleValue();
        }
        return 0.0;
    }
    
    public float getFloat(final String key) {
        return this.innerTag.getFloat(key);
    }
    
    public int[] getIntArray(final String key) {
        return this.innerTag.getIntArray(key);
    }
    
    public int getInt(final String key) {
        return this.innerTag.getInt(key);
    }
    
    public int asInt(final String key) {
        final BinaryTag tag = this.innerTag.get(key);
        if (tag instanceof final NumberBinaryTag numberBinaryTag) {
            return numberBinaryTag.intValue();
        }
        return 0;
    }
    
    public List<Tag> getList(final String key) {
        return this.getListTag(key).getValue();
    }
    
    public ListTag getListTag(final String key) {
        return new ListTag(this.innerTag.getList(key));
    }
    
    public <T extends Tag> List<T> getList(final String key, final Class<T> listType) {
        final ListTag listTag = this.getListTag(key);
        if (listTag.getType().equals(listType)) {
            return (List<T>)listTag.getValue();
        }
        return Collections.emptyList();
    }
    
    public long[] getLongArray(final String key) {
        return this.innerTag.getLongArray(key);
    }
    
    public long getLong(final String key) {
        return this.innerTag.getLong(key);
    }
    
    public long asLong(final String key) {
        final BinaryTag tag = this.innerTag.get(key);
        if (tag instanceof final NumberBinaryTag numberBinaryTag) {
            return numberBinaryTag.longValue();
        }
        return 0L;
    }
    
    public short getShort(final String key) {
        return this.innerTag.getShort(key);
    }
    
    public String getString(final String key) {
        return this.innerTag.getString(key);
    }
    
    @Override
    public CompoundBinaryTag asBinaryTag() {
        return this.innerTag;
    }
    
    public UUID getUUID() {
        UUID uuid;
        if (this.containsKey("UUID")) {
            final int[] arr = this.getIntArray("UUID");
            uuid = new UUID((long)arr[0] << 32 | ((long)arr[1] & 0xFFFFFFFFL), (long)arr[2] << 32 | ((long)arr[3] & 0xFFFFFFFFL));
        }
        else if (this.containsKey("UUIDMost")) {
            uuid = new UUID(this.getLong("UUIDMost"), this.getLong("UUIDLeast"));
        }
        else if (this.containsKey("WorldUUIDMost")) {
            uuid = new UUID(this.getLong("WorldUUIDMost"), this.getLong("WorldUUIDLeast"));
        }
        else {
            if (!this.containsKey("PersistentIDMSB")) {
                return null;
            }
            uuid = new UUID(this.getLong("PersistentIDMSB"), this.getLong("PersistentIDLSB"));
        }
        return uuid;
    }
    
    public Vector3 getEntityPosition() {
        final List<Tag> posTags = this.getList("Pos");
        final double x = posTags.get(0).getValue().doubleValue();
        final double y = posTags.get(1).getValue().doubleValue();
        final double z = posTags.get(2).getValue().doubleValue();
        return Vector3.at(x, y, z);
    }
    
    public Location getEntityLocation(final Extent extent) {
        final List<Tag> rotTag = this.getList("Rotation");
        final float yaw = rotTag.get(0).getValue().floatValue();
        final float pitch = rotTag.get(1).getValue().floatValue();
        return new Location(extent, this.getEntityPosition(), yaw, pitch);
    }
    
    @Override
    public int getTypeCode() {
        return 10;
    }
    
    @Override
    public Map<String, Object> toRaw() {
        final HashMap<String, Object> raw = new HashMap<String, Object>();
        if (this.getValue().isEmpty()) {
            return raw;
        }
        for (final Map.Entry<String, Tag> entry : this.getValue().entrySet()) {
            raw.put(entry.getKey(), entry.getValue().toRaw());
        }
        return raw;
    }
}
