// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.kyori.adventure.text.serializer.gson;

import us.ajg0702.leaderboards.libs.kyori.adventure.text.event.ClickEvent;
import com.google.gson.TypeAdapter;

final class ClickEventActionSerializer
{
    static final TypeAdapter<ClickEvent.Action> INSTANCE;
    
    private ClickEventActionSerializer() {
    }
    
    static {
        INSTANCE = IndexedSerializer.lenient("click action", ClickEvent.Action.NAMES);
    }
}
