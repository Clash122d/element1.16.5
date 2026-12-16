// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.gson;

import ru.elementcraft.commons.__libraries__.com.google.gson.stream.JsonReader;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.google.gson.stream.JsonWriter;
import net.kyori.adventure.key.Key;
import ru.elementcraft.commons.__libraries__.com.google.gson.TypeAdapter;

final class KeySerializer extends TypeAdapter<Key>
{
    static final TypeAdapter<Key> INSTANCE;
    
    private KeySerializer() {
    }
    
    @Override
    public void write(final JsonWriter out, final Key value) throws IOException {
        out.value(value.asString());
    }
    
    @Override
    public Key read(final JsonReader in) throws IOException {
        return Key.key(in.nextString());
    }
    
    static {
        INSTANCE = new KeySerializer().nullSafe();
    }
}
