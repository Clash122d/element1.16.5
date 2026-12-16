// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.blocks;

import java.io.IOException;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.util.nbt.TagStringIO;
import java.util.Objects;
import com.sk89q.jnbt.CompoundTag;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.util.concurrency.LazyReference;
import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.world.NbtValued;

public class BaseItem implements NbtValued
{
    private ItemType itemType;
    @Nullable
    private LazyReference<CompoundBinaryTag> nbtData;
    
    public BaseItem(final ItemType itemType) {
        Preconditions.checkNotNull((Object)itemType);
        this.itemType = itemType;
    }
    
    public ItemType getType() {
        return this.itemType;
    }
    
    public void setType(final ItemType itemType) {
        this.itemType = itemType;
    }
    
    @Deprecated
    public BaseItem(final ItemType itemType, @Nullable final CompoundTag nbtData) {
        LazyReference<CompoundBinaryTag> from;
        if (nbtData == null) {
            from = null;
        }
        else {
            Objects.requireNonNull(nbtData);
            from = LazyReference.from(nbtData::asBinaryTag);
        }
        this(itemType, from);
    }
    
    public BaseItem(final ItemType itemType, @Nullable final LazyReference<CompoundBinaryTag> tag) {
        Preconditions.checkNotNull((Object)itemType);
        this.itemType = itemType;
        this.nbtData = tag;
    }
    
    @Deprecated
    @Nullable
    public Object getNativeItem() {
        return null;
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
    
    @Override
    public String toString() {
        String nbtString = "";
        final LazyReference<CompoundBinaryTag> nbtData = this.nbtData;
        if (nbtData != null) {
            try {
                nbtString = TagStringIO.get().asString(nbtData.getValue());
            }
            catch (final IOException e) {
                WorldEdit.logger.error("Failed to serialize NBT of Item", (Throwable)e);
            }
        }
        return this.getType().getId() + nbtString;
    }
}
