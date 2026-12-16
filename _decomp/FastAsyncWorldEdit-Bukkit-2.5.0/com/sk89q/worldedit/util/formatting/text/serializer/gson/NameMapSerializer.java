// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.serializer.gson;

import com.google.gson.JsonPrimitive;
import java.util.Objects;
import com.google.gson.JsonSerializationContext;
import java.util.Optional;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.sk89q.worldedit.util.formatting.text.util.NameMap;
import com.google.gson.JsonSerializer;
import com.google.gson.JsonDeserializer;

public class NameMapSerializer<E extends Enum<E>> implements JsonDeserializer<E>, JsonSerializer<E>
{
    private final String name;
    private final NameMap<E> map;
    
    public NameMapSerializer(final String name, final NameMap<E> map) {
        this.name = name;
        this.map = map;
    }
    
    public E deserialize(final JsonElement json, final Type type, final JsonDeserializationContext context) throws JsonParseException {
        final String string = json.getAsString();
        final Optional<E> value = this.map.value(string);
        if (value.isPresent()) {
            return value.get();
        }
        throw new JsonParseException("invalid " + this.name + ":  " + string);
    }
    
    public JsonElement serialize(final E src, final Type typeOfT, final JsonSerializationContext context) {
        final Enum hack = Objects.requireNonNull(src);
        return (JsonElement)new JsonPrimitive(this.map.name((E)hack));
    }
}
