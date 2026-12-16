// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.comphenix.protocol.utility.MinecraftVersion;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;

public class AdventureComponentConverter
{
    private static final GsonComponentSerializer SERIALIZER;
    
    private AdventureComponentConverter() {
    }
    
    public static Component fromWrapper(final WrappedChatComponent wrapper) {
        return AdventureComponentConverter.SERIALIZER.deserialize((Object)wrapper.getJson());
    }
    
    public static Object fromWrapperAsObject(final WrappedChatComponent wrapper) {
        return fromWrapper(wrapper);
    }
    
    public static Component fromJson(final String json) {
        return GsonComponentSerializer.gson().deserialize((Object)json);
    }
    
    public static Object fromJsonAsObject(final String json) {
        return fromJson(json);
    }
    
    public static WrappedChatComponent fromComponent(final Component component) {
        return WrappedChatComponent.fromJson((String)AdventureComponentConverter.SERIALIZER.serialize(component));
    }
    
    public static WrappedChatComponent fromComponentObject(final Object component) {
        return fromComponent((Component)component);
    }
    
    public static Style fromWrapper(final WrappedComponentStyle wrapper) {
        return (Style)AdventureComponentConverter.SERIALIZER.serializer().fromJson(wrapper.getJson(), (Class)Style.class);
    }
    
    public static WrappedComponentStyle fromStyle(final Style style) {
        return WrappedComponentStyle.fromJson(AdventureComponentConverter.SERIALIZER.serializer().toJsonTree((Object)style));
    }
    
    public static Class<?> getComponentClass() {
        return Component.class;
    }
    
    public static Component clone(final Object component) {
        return (Component)component;
    }
    
    static {
        if (MinecraftVersion.NETHER_UPDATE.atOrAbove()) {
            SERIALIZER = GsonComponentSerializer.gson();
        }
        else {
            SERIALIZER = GsonComponentSerializer.colorDownsamplingGson();
        }
    }
}
