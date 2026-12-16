// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.gson;

import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonReader;
import java.io.IOException;
import com.google.gson.stream.JsonWriter;
import java.util.UUID;
import com.google.gson.TypeAdapter;

final class UUIDSerializer extends TypeAdapter<UUID>
{
    static final TypeAdapter<UUID> INSTANCE;
    
    private UUIDSerializer() {
    }
    
    public void write(final JsonWriter out, final UUID value) throws IOException {
        out.value(value.toString());
    }
    
    public UUID read(final JsonReader in) throws IOException {
        if (in.peek() == JsonToken.BEGIN_ARRAY) {
            in.beginArray();
            final int msb0 = in.nextInt();
            final int msb2 = in.nextInt();
            final int lsb0 = in.nextInt();
            final int lsb2 = in.nextInt();
            in.endArray();
            return new UUID((long)msb0 << 32 | ((long)msb2 & 0xFFFFFFFFL), (long)lsb0 << 32 | ((long)lsb2 & 0xFFFFFFFFL));
        }
        return UUID.fromString(in.nextString());
    }
    
    static {
        INSTANCE = new UUIDSerializer().nullSafe();
    }
}
