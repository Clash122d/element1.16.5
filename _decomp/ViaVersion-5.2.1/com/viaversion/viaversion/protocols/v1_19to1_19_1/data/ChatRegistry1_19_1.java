// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_19to1_19_1.data;

import com.viaversion.viaversion.api.data.MappingDataLoader;
import com.viaversion.nbt.tag.CompoundTag;

public class ChatRegistry1_19_1
{
    private static final CompoundTag chatRegistry;
    
    public static CompoundTag chatRegistry() {
        return ChatRegistry1_19_1.chatRegistry.copy();
    }
    
    static {
        chatRegistry = MappingDataLoader.INSTANCE.loadNBTFromFile("chat-registry-1.19.1.nbt");
    }
}
