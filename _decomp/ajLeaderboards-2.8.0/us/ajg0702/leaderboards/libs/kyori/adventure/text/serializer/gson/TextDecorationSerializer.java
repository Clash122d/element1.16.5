// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.kyori.adventure.text.serializer.gson;

import us.ajg0702.leaderboards.libs.kyori.adventure.text.format.TextDecoration;
import com.google.gson.TypeAdapter;

final class TextDecorationSerializer
{
    static final TypeAdapter<TextDecoration> INSTANCE;
    
    private TextDecorationSerializer() {
    }
    
    static {
        INSTANCE = IndexedSerializer.strict("text decoration", TextDecoration.NAMES);
    }
}
