// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe.nbt;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.jnbt.StringTag;
import com.sk89q.jnbt.ListTag;
import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraft.server.v1_16_R3.NBTTagList;
import java.util.List;
import net.minecraft.server.v1_16_R3.NBTBase;
import net.minecraft.server.v1_16_R3.NBTNumber;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import java.util.Map;
import com.sk89q.jnbt.Tag;
import java.util.HashMap;
import com.sk89q.jnbt.CompoundTag;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import java.util.function.Supplier;
import com.sk89q.jnbt.LazyCompoundTag;

public class LazyCompoundTag_1_16_5 extends LazyCompoundTag
{
    private final Supplier<NBTTagCompound> nmsTag;
    private CompoundTag cachedValue;
    
    public LazyCompoundTag_1_16_5(final Supplier<NBTTagCompound> tag) {
        super(new HashMap<String, Tag>());
        this.nmsTag = tag;
    }
    
    public LazyCompoundTag_1_16_5(final NBTTagCompound tag) {
        this(() -> tag);
    }
    
    public NBTTagCompound get() {
        return this.nmsTag.get();
    }
    
    @Override
    public Map<String, Tag> getValue() {
        if (this.cachedValue == null) {
            this.cachedValue = (CompoundTag)WorldEditPlugin.getInstance().getBukkitImplAdapter().toNative(this.nmsTag.get());
        }
        return this.cachedValue.getValue();
    }
    
    @Override
    public CompoundBinaryTag asBinaryTag() {
        this.getValue();
        return this.cachedValue.asBinaryTag();
    }
    
    @Override
    public boolean containsKey(final String key) {
        return this.nmsTag.get().hasKey(key);
    }
    
    @Override
    public byte[] getByteArray(final String key) {
        return this.nmsTag.get().getByteArray(key);
    }
    
    @Override
    public byte getByte(final String key) {
        return this.nmsTag.get().getByte(key);
    }
    
    @Override
    public double getDouble(final String key) {
        return this.nmsTag.get().getDouble(key);
    }
    
    @Override
    public double asDouble(final String key) {
        final NBTBase value = this.nmsTag.get().get(key);
        if (value instanceof final NBTNumber nbtNumber) {
            return nbtNumber.asDouble();
        }
        return 0.0;
    }
    
    @Override
    public float getFloat(final String key) {
        return this.nmsTag.get().getFloat(key);
    }
    
    @Override
    public int[] getIntArray(final String key) {
        return this.nmsTag.get().getIntArray(key);
    }
    
    @Override
    public int getInt(final String key) {
        return this.nmsTag.get().getInt(key);
    }
    
    @Override
    public int asInt(final String key) {
        final NBTBase value = this.nmsTag.get().get(key);
        if (value instanceof final NBTNumber nbtNumber) {
            return nbtNumber.asInt();
        }
        return 0;
    }
    
    @Override
    public List<Tag> getList(final String key) {
        final NBTBase tag = this.nmsTag.get().get(key);
        if (tag instanceof NBTTagList) {
            final ArrayList<Tag> list = new ArrayList<Tag>();
            final NBTTagList nbtList = (NBTTagList)tag;
            for (final NBTBase elem : nbtList) {
                if (elem instanceof final NBTTagCompound nbtTagCompound) {
                    list.add(new LazyCompoundTag_1_16_5(nbtTagCompound));
                }
                else {
                    list.add(WorldEditPlugin.getInstance().getBukkitImplAdapter().toNative(elem));
                }
            }
            return list;
        }
        return Collections.emptyList();
    }
    
    @Override
    public ListTag getListTag(final String key) {
        final NBTBase tag = this.nmsTag.get().get(key);
        if (tag instanceof NBTTagList) {
            return (ListTag)WorldEditPlugin.getInstance().getBukkitImplAdapter().toNative(tag);
        }
        return new ListTag(StringTag.class, Collections.emptyList());
    }
    
    @Override
    public <T extends Tag> List<T> getList(final String key, final Class<T> listType) {
        final ListTag listTag = this.getListTag(key);
        if (listTag.getType().equals(listType)) {
            return (List<T>)listTag.getValue();
        }
        return Collections.emptyList();
    }
    
    @Override
    public long[] getLongArray(final String key) {
        return this.nmsTag.get().getLongArray(key);
    }
    
    @Override
    public long getLong(final String key) {
        return this.nmsTag.get().getLong(key);
    }
    
    @Override
    public long asLong(final String key) {
        final NBTBase value = this.nmsTag.get().get(key);
        if (value instanceof final NBTNumber nbtNumber) {
            return nbtNumber.asLong();
        }
        return 0L;
    }
    
    @Override
    public short getShort(final String key) {
        return this.nmsTag.get().getShort(key);
    }
    
    @Override
    public String getString(final String key) {
        return this.nmsTag.get().getString(key);
    }
    
    @Override
    public String toString() {
        return this.nmsTag.get().toString();
    }
}
