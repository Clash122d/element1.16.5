// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.adventure.text.serializer.gson;

import me.lucko.spark.lib.adventure.text.format.TextDecoration;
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
