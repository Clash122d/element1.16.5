// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.blocks;

import com.sk89q.jnbt.CompoundTag;
import com.sk89q.jnbt.StringTag;
import com.sk89q.jnbt.Tag;
import com.sk89q.worldedit.world.NbtValued;

public interface TileEntityBlock extends NbtValued
{
    default String getNbtId() {
        final CompoundTag nbtData = this.getNbtData();
        if (nbtData == null) {
            return "";
        }
        final Tag idTag = nbtData.getValue().get("id");
        if (idTag instanceof final StringTag stringTag) {
            return stringTag.getValue();
        }
        return "";
    }
}
