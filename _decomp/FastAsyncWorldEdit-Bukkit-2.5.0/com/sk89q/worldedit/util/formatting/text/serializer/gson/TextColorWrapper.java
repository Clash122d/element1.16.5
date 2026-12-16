// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.serializer.gson;

import com.google.gson.JsonDeserializer;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;

class TextColorWrapper
{
    final TextColor color;
    final TextDecoration decoration;
    final boolean reset;
    
    TextColorWrapper(final TextColor color, final TextDecoration decoration, final boolean reset) {
        this.color = color;
        this.decoration = decoration;
        this.reset = reset;
    }
    
    private static TextColor deserializeColor(final JsonElement json, final JsonDeserializationContext context) {
        try {
            return (TextColor)context.deserialize(json, (Type)TextColor.class);
        }
        catch (final JsonParseException e) {
            return null;
        }
    }
    
    private static TextDecoration deserializeDecoration(final JsonElement json, final JsonDeserializationContext context) {
        try {
            return (TextDecoration)context.deserialize(json, (Type)TextDecoration.class);
        }
        catch (final JsonParseException e) {
            return null;
        }
    }
    
    static class Serializer implements JsonDeserializer<TextColorWrapper>
    {
        public TextColorWrapper deserialize(final JsonElement json, final Type type, final JsonDeserializationContext context) throws JsonParseException {
            final TextColor color = deserializeColor(json, context);
            final TextDecoration decoration = (color == null) ? deserializeDecoration(json, context) : null;
            final boolean reset = decoration == null && json.isJsonPrimitive() && json.getAsString().equals("reset");
            if (color == null && decoration == null && !reset) {
                throw new JsonParseException("Don't know how to parse " + json);
            }
            return new TextColorWrapper(color, decoration, reset);
        }
    }
}
