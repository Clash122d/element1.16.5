// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.gson;

import net.kyori.adventure.text.event.HoverEvent;
import net.william278.husksync.libraries.gson.TypeAdapter;

final class HoverEventActionSerializer
{
    static final TypeAdapter<HoverEvent.Action<?>> INSTANCE;
    
    private HoverEventActionSerializer() {
    }
    
    static {
        INSTANCE = IndexedSerializer.lenient("hover action", HoverEvent.Action.NAMES);
    }
}
