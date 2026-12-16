// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text.serializer.gson;

import com.google.gson.stream.JsonReader;
import java.io.IOException;
import com.google.gson.stream.JsonWriter;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.key.Key;
import com.google.gson.TypeAdapter;

final class KeySerializer extends TypeAdapter<Key>
{
    static final TypeAdapter<Key> INSTANCE;
    
    private KeySerializer() {
    }
    
    public void write(final JsonWriter out, final Key value) throws IOException {
        out.value(value.asString());
    }
    
    public Key read(final JsonReader in) throws IOException {
        return Key.key(in.nextString());
    }
    
    static {
        INSTANCE = new KeySerializer().nullSafe();
    }
}
