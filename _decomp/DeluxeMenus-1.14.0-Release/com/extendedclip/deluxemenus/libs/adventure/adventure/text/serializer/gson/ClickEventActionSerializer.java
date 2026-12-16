// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.gson;

import com.extendedclip.deluxemenus.libs.adventure.adventure.text.event.ClickEvent;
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
