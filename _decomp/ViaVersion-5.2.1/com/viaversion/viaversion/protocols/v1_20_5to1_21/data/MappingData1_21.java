// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_5to1_21.data;

import java.util.Iterator;
import com.viaversion.nbt.tag.Tag;
import java.util.Map;
import com.viaversion.viaversion.api.minecraft.RegistryEntry;
import com.viaversion.viaversion.api.data.MappingDataLoader;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.api.data.MappingDataBase;

public final class MappingData1_21 extends MappingDataBase
{
    private ListTag<CompoundTag> enchantments;
    private CompoundTag jukeboxSongs;
    
    public MappingData1_21() {
        super("1.20.5", "1.21");
    }
    
    @Override
    protected void loadExtras(final CompoundTag data) {
        final CompoundTag extraMappings = MappingDataLoader.INSTANCE.loadNBT("enchantments-1.21.nbt");
        this.enchantments = extraMappings.getListTag("entries", CompoundTag.class);
        this.jukeboxSongs = MappingDataLoader.INSTANCE.loadNBT("jukebox-songs-1.21.nbt");
    }
    
    public CompoundTag enchantment(final int id) {
        return this.enchantments.get(id).copy();
    }
    
    public RegistryEntry[] jukeboxSongs() {
        final RegistryEntry[] entries = new RegistryEntry[this.jukeboxSongs.size()];
        int i = 0;
        for (final Map.Entry<String, Tag> entry : this.jukeboxSongs.entrySet()) {
            final CompoundTag tag = entry.getValue();
            entries[i++] = new RegistryEntry(entry.getKey(), tag.copy());
        }
        return entries;
    }
}
