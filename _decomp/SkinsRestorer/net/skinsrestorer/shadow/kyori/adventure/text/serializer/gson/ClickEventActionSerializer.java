// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.serializer.gson;

import net.skinsrestorer.shadow.kyori.adventure.text.event.ClickEvent;
import net.skinsrestorer.shadow.google.gson.TypeAdapter;

final class ClickEventActionSerializer
{
    static final TypeAdapter<ClickEvent.Action> INSTANCE;
    
    private ClickEventActionSerializer() {
    }
    
    static {
        INSTANCE = IndexedSerializer.lenient("click action", ClickEvent.Action.NAMES);
    }
}
