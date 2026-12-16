// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import java.util.Map;
import java.util.Iterator;
import java.util.Objects;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;

@Deprecated
public class CompoundTagBuilder
{
    private final CompoundBinaryTag.Builder builder;
    
    CompoundTagBuilder() {
        this.builder = CompoundBinaryTag.builder();
    }
    
    CompoundTagBuilder(final CompoundBinaryTag source) {
        this.builder = CompoundBinaryTag.builder();
        Preconditions.checkNotNull((Object)source);
        for (final String key : source.keySet()) {
            this.builder.put(key, Objects.requireNonNull(source.get(key)));
        }
    }
    
    public CompoundTagBuilder put(final String key, final Tag value) {
        Preconditions.checkNotNull((Object)key);
        Preconditions.checkNotNull((Object)value);
        this.builder.put(key, value.asBinaryTag());
        return this;
    }
    
    public CompoundTagBuilder putByteArray(final String key, final byte[] value) {
        this.builder.putByteArray(key, value);
        return this;
    }
    
    public CompoundTagBuilder putByte(final String key, final byte value) {
        this.builder.putByte(key, value);
        return this;
    }
    
    public CompoundTagBuilder putDouble(final String key, final double value) {
        this.builder.putDouble(key, value);
        return this;
    }
    
    public CompoundTagBuilder putFloat(final String key, final float value) {
        this.builder.putFloat(key, value);
        return this;
    }
    
    public CompoundTagBuilder putIntArray(final String key, final int[] value) {
        this.builder.putIntArray(key, value);
        return this;
    }
    
    public CompoundTagBuilder putInt(final String key, final int value) {
        this.builder.putInt(key, value);
        return this;
    }
    
    public CompoundTagBuilder putLongArray(final String key, final long[] value) {
        this.builder.putLongArray(key, value);
        return this;
    }
    
    public CompoundTagBuilder putLong(final String key, final long value) {
        this.builder.putLong(key, value);
        return this;
    }
    
    public CompoundTagBuilder putShort(final String key, final short value) {
        this.builder.putShort(key, value);
        return this;
    }
    
    public CompoundTagBuilder putString(final String key, final String value) {
        this.builder.putString(key, value);
        return this;
    }
    
    public CompoundTagBuilder remove(final String key) {
        Preconditions.checkNotNull((Object)key);
        this.builder.remove(key);
        return this;
    }
    
    public CompoundTagBuilder putAll(final Map<String, ? extends Tag> value) {
        Preconditions.checkNotNull((Object)value);
        for (final Map.Entry<String, ? extends Tag> entry : value.entrySet()) {
            this.put(entry.getKey(), (Tag)entry.getValue());
        }
        return this;
    }
    
    public CompoundTag build() {
        return new CompoundTag(this.builder.build());
    }
    
    public static CompoundTagBuilder create() {
        return new CompoundTagBuilder();
    }
}
