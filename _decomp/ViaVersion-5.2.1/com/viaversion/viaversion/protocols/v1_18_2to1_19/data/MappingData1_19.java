// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_18_2to1_19.data;

import com.viaversion.nbt.tag.NumberTag;
import java.util.Iterator;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.api.data.MappingDataLoader;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;
import com.viaversion.viaversion.api.data.MappingDataBase;

public final class MappingData1_19 extends MappingDataBase
{
    private final Int2ObjectMap<CompoundTag> defaultChatTypes;
    private CompoundTag chatRegistry;
    
    public MappingData1_19() {
        super("1.18", "1.19");
        this.defaultChatTypes = new Int2ObjectOpenHashMap<CompoundTag>();
    }
    
    @Override
    protected void loadExtras(final CompoundTag daata) {
        final ListTag<CompoundTag> chatTypes = MappingDataLoader.INSTANCE.loadNBTFromFile("chat-types-1.19.nbt").getListTag("values", CompoundTag.class);
        for (final CompoundTag chatType : chatTypes) {
            final NumberTag idTag = chatType.getNumberTag("id");
            this.defaultChatTypes.put(idTag.asInt(), chatType);
        }
        this.chatRegistry = MappingDataLoader.INSTANCE.loadNBTFromFile("chat-registry-1.19.nbt");
    }
    
    public CompoundTag chatType(final int id) {
        return this.defaultChatTypes.get(id);
    }
    
    public CompoundTag chatRegistry() {
        return this.chatRegistry.copy();
    }
}
