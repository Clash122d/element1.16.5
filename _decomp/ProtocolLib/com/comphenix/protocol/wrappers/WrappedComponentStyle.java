// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.comphenix.protocol.utility.MinecraftVersion;
import java.util.function.Function;
import com.google.gson.JsonParseException;
import com.comphenix.protocol.wrappers.codecs.WrappedDynamicOps;
import com.google.gson.JsonElement;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.google.gson.Gson;
import com.comphenix.protocol.wrappers.codecs.WrappedCodec;

public class WrappedComponentStyle extends AbstractWrapper
{
    private static final WrappedCodec CODEC;
    private static final Gson GSON;
    
    public WrappedComponentStyle(final Object handle) {
        super(MinecraftReflection.getComponentStyleClass());
        this.setHandle(handle);
    }
    
    public JsonElement getJson() {
        if (WrappedComponentStyle.CODEC != null) {
            return (JsonElement)WrappedComponentStyle.CODEC.encode(this.handle, WrappedDynamicOps.json(false)).getOrThrow((Function<String, Throwable>)JsonParseException::new);
        }
        return WrappedComponentStyle.GSON.toJsonTree(this.handle);
    }
    
    public static WrappedComponentStyle fromJson(final JsonElement json) {
        Object handle;
        if (WrappedComponentStyle.CODEC != null) {
            handle = WrappedComponentStyle.CODEC.parse(json, WrappedDynamicOps.json(false)).getOrThrow((Function<String, Throwable>)JsonParseException::new);
        }
        else {
            handle = WrappedComponentStyle.GSON.fromJson(json, (Class)MinecraftReflection.getComponentStyleClass());
        }
        return new WrappedComponentStyle(handle);
    }
    
    static {
        if (MinecraftVersion.v1_20_4.atOrAbove()) {
            final FuzzyReflection fuzzySerializer = FuzzyReflection.fromClass(MinecraftReflection.getStyleSerializerClass(), true);
            final Object codec = Accessors.getFieldAccessor(fuzzySerializer.getFieldByType("CODEC", MinecraftReflection.getCodecClass())).get(null);
            CODEC = WrappedCodec.fromHandle(codec);
            GSON = null;
        }
        else {
            final FuzzyReflection fuzzySerializer = FuzzyReflection.fromClass(MinecraftReflection.getChatSerializerClass(), true);
            CODEC = null;
            GSON = (Gson)Accessors.getFieldAccessor(fuzzySerializer.getFieldByType("gson", Gson.class)).get(null);
        }
    }
}
