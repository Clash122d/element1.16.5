// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.serializer;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonSerializationContext;
import java.util.Iterator;
import com.google.gson.JsonPrimitive;
import java.util.List;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import me.lucko.helper.text.event.HoverEvent;
import me.lucko.helper.text.event.ClickEvent;
import me.lucko.helper.text.format.TextColor;
import me.lucko.helper.text.format.TextDecoration;
import me.lucko.helper.text.SelectorComponent;
import me.lucko.helper.text.ScoreComponent;
import com.google.gson.JsonParseException;
import java.util.ArrayList;
import me.lucko.helper.text.TranslatableComponent;
import me.lucko.helper.text.TextComponent;
import me.lucko.helper.text.BuildableComponent;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.Gson;
import com.google.gson.JsonSerializer;
import com.google.gson.JsonDeserializer;
import me.lucko.helper.text.Component;

public class GsonComponentSerializer implements ComponentSerializer<Component, Component, String>, JsonDeserializer<Component>, JsonSerializer<Component>
{
    private static final Gson GSON;
    
    @Override
    public Component deserialize(final String string) {
        return (Component)GsonComponentSerializer.GSON.fromJson(string, (Class)Component.class);
    }
    
    public BuildableComponent<?, ?> deserialize(final JsonElement element, final Type type, final JsonDeserializationContext context) throws JsonParseException {
        if (element.isJsonPrimitive()) {
            return TextComponent.of(element.getAsString());
        }
        if (element.isJsonObject()) {
            final JsonObject object = element.getAsJsonObject();
            BuildableComponent.Builder component;
            if (object.has("text")) {
                component = TextComponent.builder(object.get("text").getAsString());
            }
            else if (object.has("translate")) {
                final String key = object.get("translate").getAsString();
                if (!object.has("with")) {
                    component = TranslatableComponent.builder(key);
                }
                else {
                    final JsonArray with = object.getAsJsonArray("with");
                    final List<Component> args = new ArrayList<Component>(with.size());
                    for (int i = 0, size = with.size(); i < size; ++i) {
                        final JsonElement argElement = with.get(i);
                        args.add(this.deserialize(argElement, argElement.getClass(), context));
                    }
                    component = TranslatableComponent.builder(key).args(args);
                }
            }
            else if (object.has("score")) {
                final JsonObject score = object.getAsJsonObject("score");
                if (!score.has("name") && !score.has("objective")) {
                    throw new JsonParseException("A score component requires a name and objective");
                }
                if (score.has("value")) {
                    component = ScoreComponent.builder().name(score.get("name").getAsString()).objective(score.get("objective").getAsString()).value(score.get("value").getAsString());
                }
                else {
                    component = ScoreComponent.builder().name(score.get("name").getAsString()).objective(score.get("objective").getAsString());
                }
            }
            else {
                if (!object.has("selector")) {
                    throw new JsonParseException("Don't know how to turn " + element + " into a Component");
                }
                component = SelectorComponent.builder().pattern(object.get("selector").getAsString());
            }
            if (object.has("extra")) {
                final JsonArray extra = object.getAsJsonArray("extra");
                for (int j = 0, size2 = extra.size(); j < size2; ++j) {
                    final JsonElement extraElement = extra.get(j);
                    component.append(this.deserialize(extraElement, extraElement.getClass(), context));
                }
            }
            if (object.has("bold")) {
                component.decoration(TextDecoration.BOLD, object.get("bold").getAsBoolean());
            }
            if (object.has("italic")) {
                component.decoration(TextDecoration.ITALIC, object.get("italic").getAsBoolean());
            }
            if (object.has("underlined")) {
                component.decoration(TextDecoration.UNDERLINE, object.get("underlined").getAsBoolean());
            }
            if (object.has("strikethrough")) {
                component.decoration(TextDecoration.STRIKETHROUGH, object.get("strikethrough").getAsBoolean());
            }
            if (object.has("obfuscated")) {
                component.decoration(TextDecoration.OBFUSCATED, object.get("obfuscated").getAsBoolean());
            }
            if (object.has("color")) {
                component.color((TextColor)context.deserialize(object.get("color"), (Type)TextColor.class));
            }
            if (object.has("insertion")) {
                component.insertion(object.get("insertion").getAsString());
            }
            if (object.has("clickEvent")) {
                final JsonObject clickEvent = object.getAsJsonObject("clickEvent");
                if (clickEvent != null) {
                    final JsonPrimitive rawAction = clickEvent.getAsJsonPrimitive("action");
                    final ClickEvent.Action action = (rawAction == null) ? null : ((ClickEvent.Action)context.deserialize((JsonElement)rawAction, (Type)ClickEvent.Action.class));
                    final JsonPrimitive rawValue = clickEvent.getAsJsonPrimitive("value");
                    final String value = (rawValue == null) ? null : rawValue.getAsString();
                    if (action != null && value != null && action.readable()) {
                        component.clickEvent(new ClickEvent(action, value));
                    }
                }
            }
            if (object.has("hoverEvent")) {
                final JsonObject hoverEvent = object.getAsJsonObject("hoverEvent");
                if (hoverEvent != null) {
                    final JsonPrimitive rawAction = hoverEvent.getAsJsonPrimitive("action");
                    final HoverEvent.Action action2 = (rawAction == null) ? null : ((HoverEvent.Action)context.deserialize((JsonElement)rawAction, (Type)HoverEvent.Action.class));
                    if (action2 != null && action2.readable()) {
                        final JsonElement rawValue2 = hoverEvent.get("value");
                        final Component value2 = (rawValue2 == null) ? null : this.deserialize(rawValue2, rawValue2.getClass(), context);
                        if (value2 != null) {
                            component.hoverEvent(new HoverEvent(action2, value2));
                        }
                    }
                }
            }
            return component.build();
        }
        if (!element.isJsonArray()) {
            throw new JsonParseException("Don't know how to turn " + element + " into a Component");
        }
        BuildableComponent.Builder<?, ?> parent = null;
        for (final JsonElement childElement : element.getAsJsonArray()) {
            final BuildableComponent<?, ?> child = this.deserialize(childElement, childElement.getClass(), context);
            if (parent == null) {
                parent = (BuildableComponent.Builder<?, ?>)child.toBuilder();
            }
            else {
                parent.append(child);
            }
        }
        if (parent == null) {
            throw new JsonParseException("Don't know how to turn " + element + " into a Component");
        }
        return (BuildableComponent<?, ?>)parent.build();
    }
    
    @Override
    public String serialize(final Component component) {
        return GsonComponentSerializer.GSON.toJson((Object)component);
    }
    
    public JsonElement serialize(final Component component, final Type type, final JsonSerializationContext context) {
        final JsonObject object = new JsonObject();
        if (component instanceof TextComponent) {
            object.addProperty("text", ((TextComponent)component).content());
        }
        else if (component instanceof TranslatableComponent) {
            final TranslatableComponent tc = (TranslatableComponent)component;
            object.addProperty("translate", tc.key());
            if (!tc.args().isEmpty()) {
                final JsonArray with = new JsonArray();
                for (final Component arg : tc.args()) {
                    with.add(this.serialize(arg, arg.getClass(), context));
                }
                object.add("with", (JsonElement)with);
            }
        }
        else if (component instanceof ScoreComponent) {
            final ScoreComponent sc = (ScoreComponent)component;
            final JsonObject score = new JsonObject();
            score.addProperty("name", sc.name());
            score.addProperty("objective", sc.objective());
            if (sc.value() != null) {
                score.addProperty("value", sc.value());
            }
            object.add("score", (JsonElement)score);
        }
        else {
            if (!(component instanceof SelectorComponent)) {
                throw new IllegalArgumentException("Don't know how to serialize " + component + " as a Component");
            }
            object.addProperty("selector", ((SelectorComponent)component).pattern());
        }
        if (!component.children().isEmpty()) {
            final JsonArray extra = new JsonArray();
            for (final Component child : component.children()) {
                extra.add(this.serialize(child, child.getClass(), context));
            }
            object.add("extra", (JsonElement)extra);
        }
        if (component.hasStyling()) {
            for (final TextDecoration decoration : TextDecoration.values()) {
                final TextDecoration.State flag = component.decoration(decoration);
                if (flag != TextDecoration.State.NOT_SET) {
                    object.addProperty(decoration.toString(), Boolean.valueOf(flag == TextDecoration.State.TRUE));
                }
            }
            if (component.color() != null) {
                object.add("color", context.serialize((Object)component.color()));
            }
            if (component.insertion() != null) {
                object.add("insertion", context.serialize((Object)component.insertion()));
            }
            final ClickEvent clickEvent = component.clickEvent();
            if (clickEvent != null) {
                final JsonObject clickEventO = new JsonObject();
                clickEventO.add("action", context.serialize((Object)clickEvent.action()));
                clickEventO.addProperty("value", clickEvent.value());
                object.add("clickEvent", (JsonElement)clickEventO);
            }
            final HoverEvent hoverEvent = component.hoverEvent();
            if (hoverEvent != null) {
                final JsonObject hoverEventO = new JsonObject();
                hoverEventO.add("action", context.serialize((Object)hoverEvent.action()));
                hoverEventO.add("value", this.serialize(hoverEvent.value(), type, context));
                object.add("hoverEvent", (JsonElement)hoverEventO);
            }
        }
        return (JsonElement)object;
    }
    
    static {
        GSON = new GsonBuilder().registerTypeHierarchyAdapter((Class)Component.class, (Object)new GsonComponentSerializer()).create();
    }
}
