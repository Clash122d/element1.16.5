// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_17_R1_2.nbt;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.jnbt.StringTag;
import com.sk89q.jnbt.ListTag;
import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagList;
import java.util.List;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTNumber;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import java.util.Map;
import com.sk89q.jnbt.Tag;
import java.util.HashMap;
import com.sk89q.jnbt.CompoundTag;
import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Supplier;
import com.sk89q.jnbt.LazyCompoundTag;

public class PaperweightLazyCompoundTag extends LazyCompoundTag
{
    private final Supplier<NBTTagCompound> compoundTagSupplier;
    private CompoundTag compoundTag;
    
    public PaperweightLazyCompoundTag(final Supplier<NBTTagCompound> compoundTagSupplier) {
        super(new HashMap<String, Tag>());
        this.compoundTagSupplier = compoundTagSupplier;
    }
    
    public PaperweightLazyCompoundTag(final NBTTagCompound compoundTag) {
        this(() -> compoundTag);
    }
    
    public NBTTagCompound get() {
        return this.compoundTagSupplier.get();
    }
    
    @Override
    public Map<String, Tag> getValue() {
        if (this.compoundTag == null) {
            this.compoundTag = (CompoundTag)WorldEditPlugin.getInstance().getBukkitImplAdapter().toNative(this.compoundTagSupplier.get());
        }
        return this.compoundTag.getValue();
    }
    
    @Override
    public CompoundBinaryTag asBinaryTag() {
        this.getValue();
        return this.compoundTag.asBinaryTag();
    }
    
    @Override
    public boolean containsKey(final String key) {
        return this.compoundTagSupplier.get().hasKey(key);
    }
    
    @Override
    public byte[] getByteArray(final String key) {
        return this.compoundTagSupplier.get().getByteArray(key);
    }
    
    @Override
    public byte getByte(final String key) {
        return this.compoundTagSupplier.get().getByte(key);
    }
    
    @Override
    public double getDouble(final String key) {
        return this.compoundTagSupplier.get().getDouble(key);
    }
    
    @Override
    public double asDouble(final String key) {
        final NBTBase tag = this.compoundTagSupplier.get().get(key);
        if (tag instanceof final NBTNumber numTag) {
            return numTag.asDouble();
        }
        return 0.0;
    }
    
    @Override
    public float getFloat(final String key) {
        return this.compoundTagSupplier.get().getFloat(key);
    }
    
    @Override
    public int[] getIntArray(final String key) {
        return this.compoundTagSupplier.get().getIntArray(key);
    }
    
    @Override
    public int getInt(final String key) {
        return this.compoundTagSupplier.get().getInt(key);
    }
    
    @Override
    public int asInt(final String key) {
        final NBTBase tag = this.compoundTagSupplier.get().get(key);
        if (tag instanceof final NBTNumber numTag) {
            return numTag.asInt();
        }
        return 0;
    }
    
    @Override
    public List<Tag> getList(final String key) {
        final NBTBase tag = this.compoundTagSupplier.get().get(key);
        if (tag instanceof final NBTTagList nbtList) {
            final ArrayList<Tag> list = new ArrayList<Tag>();
            for (final NBTBase elem : nbtList) {
                if (elem instanceof final NBTTagCompound compoundTag) {
                    list.add(new PaperweightLazyCompoundTag(compoundTag));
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
        final NBTBase tag = this.compoundTagSupplier.get().get(key);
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
        return this.compoundTagSupplier.get().getLongArray(key);
    }
    
    @Override
    public long getLong(final String key) {
        return this.compoundTagSupplier.get().getLong(key);
    }
    
    @Override
    public long asLong(final String key) {
        final NBTBase tag = this.compoundTagSupplier.get().get(key);
        if (tag instanceof final NBTNumber numTag) {
            return numTag.asLong();
        }
        return 0L;
    }
    
    @Override
    public short getShort(final String key) {
        return this.compoundTagSupplier.get().getShort(key);
    }
    
    @Override
    public String getString(final String key) {
        return this.compoundTagSupplier.get().getString(key);
    }
    
    @Override
    public String toString() {
        return this.compoundTagSupplier.get().toString();
    }
}
