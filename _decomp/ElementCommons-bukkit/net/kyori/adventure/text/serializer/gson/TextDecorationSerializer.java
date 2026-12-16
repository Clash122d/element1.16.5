// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.gson;

import net.kyori.adventure.text.format.TextDecoration;
import ru.elementcraft.commons.__libraries__.com.google.gson.TypeAdapter;

final class TextDecorationSerializer
{
    static final TypeAdapter<TextDecoration> INSTANCE;
    
    private TextDecorationSerializer() {
    }
    
    static {
        INSTANCE = IndexedSerializer.strict("text decoration", TextDecoration.NAMES);
    }
}
