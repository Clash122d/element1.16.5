// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.JsonParseException;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonReader;
import java.io.IOException;
import com.google.gson.stream.JsonWriter;
import com.earth2me.essentials.libs.kyori.adventure.text.serializer.json.JSONOptions;
import com.earth2me.essentials.libs.kyori.option.OptionState;
import com.earth2me.essentials.libs.kyori.adventure.text.format.ShadowColor;
import com.google.gson.TypeAdapter;

final class ShadowColorSerializer extends TypeAdapter<ShadowColor>
{
    private final boolean emitArray;
    
    static TypeAdapter<ShadowColor> create(final OptionState options) {
        return (TypeAdapter<ShadowColor>)new ShadowColorSerializer(options.value(JSONOptions.SHADOW_COLOR_MODE) == JSONOptions.ShadowColorEmitMode.EMIT_ARRAY).nullSafe();
    }
    
    private ShadowColorSerializer(final boolean emitArray) {
        this.emitArray = emitArray;
    }
    
    public void write(final JsonWriter out, final ShadowColor value) throws IOException {
        if (this.emitArray) {
            out.beginArray().value((double)componentAsFloat(value.red())).value((double)componentAsFloat(value.green())).value((double)componentAsFloat(value.blue())).value((double)componentAsFloat(value.alpha())).endArray();
        }
        else {
            out.value((long)value.value());
        }
    }
    
    public ShadowColor read(final JsonReader in) throws IOException {
        if (in.peek() != JsonToken.BEGIN_ARRAY) {
            return ShadowColor.shadowColor(in.nextInt());
        }
        in.beginArray();
        final double r = in.nextDouble();
        final double g = in.nextDouble();
        final double b = in.nextDouble();
        final double a = in.nextDouble();
        if (in.peek() != JsonToken.END_ARRAY) {
            throw new JsonParseException("Failed to parse shadow colour at " + in.getPath() + ": expected end of 4-element array but got " + in.peek() + " instead.");
        }
        in.endArray();
        return ShadowColor.shadowColor(componentFromFloat(r), componentFromFloat(g), componentFromFloat(b), componentFromFloat(a));
    }
    
    static float componentAsFloat(final int element) {
        return element / 255.0f;
    }
    
    static int componentFromFloat(final double element) {
        return (int)((float)element * 255.0f);
    }
}
