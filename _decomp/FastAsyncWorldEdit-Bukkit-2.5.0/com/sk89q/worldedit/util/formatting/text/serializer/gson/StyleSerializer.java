// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.serializer.gson;

import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonPrimitive;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.google.gson.JsonParseException;
import com.google.gson.JsonObject;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;
import com.google.gson.JsonSerializer;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import com.google.gson.JsonDeserializer;

public class StyleSerializer implements JsonDeserializer<Style>, JsonSerializer<Style>
{
    public static final StyleSerializer INSTANCE;
    private static final TextDecoration[] DECORATIONS;
    static final String COLOR = "color";
    static final String INSERTION = "insertion";
    static final String CLICK_EVENT = "clickEvent";
    static final String CLICK_EVENT_ACTION = "action";
    static final String CLICK_EVENT_VALUE = "value";
    static final String HOVER_EVENT = "hoverEvent";
    static final String HOVER_EVENT_ACTION = "action";
    static final String HOVER_EVENT_VALUE = "value";
    
    public Style deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = json.getAsJsonObject();
        return this.deserialize(object, context);
    }
    
    private Style deserialize(final JsonObject json, final JsonDeserializationContext context) throws JsonParseException {
        final Style.Builder style = Style.builder();
        if (json.has("color")) {
            final TextColorWrapper color = (TextColorWrapper)context.deserialize(json.get("color"), (Type)TextColorWrapper.class);
            if (color.color != null) {
                style.color(color.color);
            }
            else if (color.decoration != null) {
                style.decoration(color.decoration, true);
            }
        }
        for (int i = 0, length = StyleSerializer.DECORATIONS.length; i < length; ++i) {
            final TextDecoration decoration = StyleSerializer.DECORATIONS[i];
            final String name = TextDecoration.NAMES.name(decoration);
            if (json.has(name)) {
                style.decoration(decoration, json.get(name).getAsBoolean());
            }
        }
        if (json.has("insertion")) {
            style.insertion(json.get("insertion").getAsString());
        }
        if (json.has("clickEvent")) {
            final JsonObject clickEvent = json.getAsJsonObject("clickEvent");
            if (clickEvent != null) {
                final JsonPrimitive rawAction = clickEvent.getAsJsonPrimitive("action");
                final ClickEvent.Action action = (rawAction == null) ? null : ((ClickEvent.Action)context.deserialize((JsonElement)rawAction, (Type)ClickEvent.Action.class));
                if (action != null && action.readable()) {
                    final JsonPrimitive rawValue = clickEvent.getAsJsonPrimitive("value");
                    final String value = (rawValue == null) ? null : rawValue.getAsString();
                    if (value != null) {
                        style.clickEvent(ClickEvent.of(action, value));
                    }
                }
            }
        }
        if (json.has("hoverEvent")) {
            final JsonObject hoverEvent = json.getAsJsonObject("hoverEvent");
            if (hoverEvent != null) {
                final JsonPrimitive rawAction = hoverEvent.getAsJsonPrimitive("action");
                final HoverEvent.Action action2 = (rawAction == null) ? null : ((HoverEvent.Action)context.deserialize((JsonElement)rawAction, (Type)HoverEvent.Action.class));
                if (action2 != null && action2.readable()) {
                    final JsonElement rawValue2 = hoverEvent.get("value");
                    final Component value2 = (rawValue2 == null) ? null : ((Component)context.deserialize(rawValue2, (Type)Component.class));
                    if (value2 != null) {
                        style.hoverEvent(HoverEvent.of(action2, value2));
                    }
                }
            }
        }
        return style.build();
    }
    
    public JsonElement serialize(final Style src, final Type typeOfSrc, final JsonSerializationContext context) {
        final JsonObject json = new JsonObject();
        final TextColor color = src.color();
        if (color != null) {
            json.add("color", context.serialize((Object)color));
        }
        for (int i = 0, length = StyleSerializer.DECORATIONS.length; i < length; ++i) {
            final TextDecoration decoration = StyleSerializer.DECORATIONS[i];
            final TextDecoration.State state = src.decoration(decoration);
            if (state != TextDecoration.State.NOT_SET) {
                final String name = TextDecoration.NAMES.name(decoration);
                json.addProperty(name, Boolean.valueOf(state == TextDecoration.State.TRUE));
            }
        }
        final String insertion = src.insertion();
        if (insertion != null) {
            json.add("insertion", context.serialize((Object)insertion));
        }
        final ClickEvent clickEvent = src.clickEvent();
        if (clickEvent != null) {
            final JsonObject eventJson = new JsonObject();
            eventJson.add("action", context.serialize((Object)clickEvent.action()));
            eventJson.addProperty("value", clickEvent.value());
            json.add("clickEvent", (JsonElement)eventJson);
        }
        final HoverEvent hoverEvent = src.hoverEvent();
        if (hoverEvent != null) {
            final JsonObject eventJson2 = new JsonObject();
            eventJson2.add("action", context.serialize((Object)hoverEvent.action()));
            eventJson2.add("value", context.serialize((Object)hoverEvent.value()));
            json.add("hoverEvent", (JsonElement)eventJson2);
        }
        return (JsonElement)json;
    }
    
    static {
        INSTANCE = new StyleSerializer();
        DECORATIONS = TextDecoration.values();
    }
}
