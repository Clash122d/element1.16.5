// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.serializer.gson;

import net.skinsrestorer.shadow.google.gson.stream.JsonReader;
import java.io.IOException;
import net.skinsrestorer.shadow.google.gson.stream.JsonWriter;
import net.skinsrestorer.shadow.kyori.adventure.key.Key;
import net.skinsrestorer.shadow.google.gson.TypeAdapter;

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
