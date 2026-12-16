// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.serializer.gson;

import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.sk89q.worldedit.util.formatting.text.BlockNbtComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.util.NameMap;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import java.lang.reflect.Type;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import com.google.gson.GsonBuilder;
import com.google.gson.Gson;
import com.google.gson.JsonSerializer;
import com.google.gson.JsonDeserializer;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.serializer.ComponentSerializer;

public class GsonComponentSerializer implements ComponentSerializer<Component, Component, String>, JsonDeserializer<Component>, JsonSerializer<Component>
{
    public static final GsonComponentSerializer INSTANCE;
    static final Gson GSON;
    
    public static GsonBuilder populate(final GsonBuilder builder) {
        builder.registerTypeHierarchyAdapter((Class)Component.class, (Object)ComponentSerializerImpl.INSTANCE).registerTypeAdapter((Type)Style.class, (Object)StyleSerializer.INSTANCE).registerTypeAdapter((Type)ClickEvent.Action.class, (Object)new NameMapSerializer("click action", (NameMap<Enum>)ClickEvent.Action.NAMES)).registerTypeAdapter((Type)HoverEvent.Action.class, (Object)new NameMapSerializer("hover action", (NameMap<Enum>)HoverEvent.Action.NAMES)).registerTypeAdapter((Type)TextColorWrapper.class, (Object)new TextColorWrapper.Serializer()).registerTypeAdapter((Type)TextColor.class, (Object)new NameMapSerializer("text color", (NameMap<Enum>)TextColor.NAMES)).registerTypeAdapter((Type)TextDecoration.class, (Object)new NameMapSerializer("text decoration", (NameMap<Enum>)TextDecoration.NAMES)).registerTypeHierarchyAdapter((Class)BlockNbtComponent.Pos.class, (Object)BlockNbtComponentPosSerializer.INSTANCE);
        return builder;
    }
    
    @Override
    public Component deserialize(final String string) {
        return (Component)GsonComponentSerializer.GSON.fromJson(string, (Class)Component.class);
    }
    
    @Override
    public String serialize(final Component component) {
        return GsonComponentSerializer.GSON.toJson((Object)component);
    }
    
    @Deprecated
    public Component deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        return ComponentSerializerImpl.INSTANCE.deserialize(json, typeOfT, context);
    }
    
    @Deprecated
    public JsonElement serialize(final Component src, final Type typeOfSrc, final JsonSerializationContext context) {
        return ComponentSerializerImpl.INSTANCE.serialize(src, typeOfSrc, context);
    }
    
    static {
        INSTANCE = new GsonComponentSerializer();
        GSON = populate(new GsonBuilder()).create();
    }
}
