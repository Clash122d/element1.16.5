// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.serializer.gson;

import java.io.IOException;
import net.skinsrestorer.shadow.google.gson.JsonParseException;
import net.skinsrestorer.shadow.google.gson.stream.JsonToken;
import net.skinsrestorer.shadow.google.gson.stream.JsonReader;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.google.gson.JsonElement;

final class GsonHacks
{
    private GsonHacks() {
    }
    
    static boolean isNullOrEmpty(@Nullable final JsonElement element) {
        return element == null || element.isJsonNull() || (element.isJsonArray() && element.getAsJsonArray().size() == 0) || (element.isJsonObject() && element.getAsJsonObject().entrySet().isEmpty());
    }
    
    static boolean readBoolean(final JsonReader in) throws IOException {
        final JsonToken peek = in.peek();
        if (peek == JsonToken.BOOLEAN) {
            return in.nextBoolean();
        }
        if (peek == JsonToken.STRING || peek == JsonToken.NUMBER) {
            return Boolean.parseBoolean(in.nextString());
        }
        throw new JsonParseException("Token of type " + peek + " cannot be interpreted as a boolean");
    }
    
    static String readString(final JsonReader in) throws IOException {
        final JsonToken peek = in.peek();
        if (peek == JsonToken.STRING || peek == JsonToken.NUMBER) {
            return in.nextString();
        }
        if (peek == JsonToken.BOOLEAN) {
            return String.valueOf(in.nextBoolean());
        }
        throw new JsonParseException("Token of type " + peek + " cannot be interpreted as a string");
    }
}
