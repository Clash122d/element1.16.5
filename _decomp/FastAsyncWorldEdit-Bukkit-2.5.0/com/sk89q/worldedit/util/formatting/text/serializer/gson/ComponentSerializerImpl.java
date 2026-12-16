// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.serializer.gson;

import java.util.Map;
import com.google.gson.JsonSerializationContext;
import com.sk89q.worldedit.util.formatting.text.NbtComponentBuilder;
import com.sk89q.worldedit.util.formatting.text.NbtComponent;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Iterator;
import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import com.sk89q.worldedit.util.kyori.Key;
import com.sk89q.worldedit.util.formatting.text.StorageNbtComponent;
import com.sk89q.worldedit.util.formatting.text.EntityNbtComponent;
import com.sk89q.worldedit.util.formatting.text.BlockNbtComponent;
import com.sk89q.worldedit.util.formatting.text.KeybindComponent;
import com.sk89q.worldedit.util.formatting.text.SelectorComponent;
import com.sk89q.worldedit.util.formatting.text.ScoreComponent;
import java.util.List;
import java.util.ArrayList;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.BuildableComponent;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializer;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.google.gson.JsonDeserializer;

final class ComponentSerializerImpl implements JsonDeserializer<Component>, JsonSerializer<Component>
{
    static final ComponentSerializerImpl INSTANCE;
    static final String TEXT = "text";
    static final String TRANSLATE = "translate";
    static final String TRANSLATE_WITH = "with";
    static final String SCORE = "score";
    static final String SCORE_NAME = "name";
    static final String SCORE_OBJECTIVE = "objective";
    static final String SCORE_VALUE = "value";
    static final String SELECTOR = "selector";
    static final String KEYBIND = "keybind";
    static final String EXTRA = "extra";
    static final String NBT = "nbt";
    static final String NBT_INTERPRET = "interpret";
    static final String NBT_BLOCK = "block";
    static final String NBT_ENTITY = "entity";
    static final String NBT_STORAGE = "storage";
    
    public Component deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        return this.deserialize0(json, context);
    }
    
    private BuildableComponent<?, ?> deserialize0(final JsonElement element, final JsonDeserializationContext context) throws JsonParseException {
        if (element.isJsonPrimitive()) {
            return TextComponent.of(element.getAsString());
        }
        if (element.isJsonArray()) {
            ComponentBuilder<?, ?> parent = null;
            for (final JsonElement childElement : element.getAsJsonArray()) {
                final BuildableComponent<?, ?> child = this.deserialize0(childElement, context);
                if (parent == null) {
                    parent = (ComponentBuilder<?, ?>)child.toBuilder();
                }
                else {
                    parent.append(child);
                }
            }
            if (parent == null) {
                throw notSureHowToDeserialize(element);
            }
            return (BuildableComponent<?, ?>)parent.build();
        }
        else {
            if (!element.isJsonObject()) {
                throw notSureHowToDeserialize(element);
            }
            final JsonObject object = element.getAsJsonObject();
            ComponentBuilder<?, ?> component;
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
                        args.add(this.deserialize0(argElement, context));
                    }
                    component = TranslatableComponent.builder(key).args(args);
                }
            }
            else if (object.has("score")) {
                final JsonObject score = object.getAsJsonObject("score");
                if (!score.has("name") || !score.has("objective")) {
                    throw new JsonParseException("A score component requires a name and objective");
                }
                final ScoreComponent.Builder builder = ScoreComponent.builder().name(score.get("name").getAsString()).objective(score.get("objective").getAsString());
                if (score.has("value")) {
                    component = builder.value(score.get("value").getAsString());
                }
                else {
                    component = builder;
                }
            }
            else if (object.has("selector")) {
                component = SelectorComponent.builder().pattern(object.get("selector").getAsString());
            }
            else if (object.has("keybind")) {
                component = KeybindComponent.builder().keybind(object.get("keybind").getAsString());
            }
            else {
                if (!object.has("nbt")) {
                    throw notSureHowToDeserialize(element);
                }
                final String nbt = object.get("nbt").getAsString();
                final boolean interpret = object.has("interpret") && object.getAsJsonPrimitive("interpret").getAsBoolean();
                if (object.has("block")) {
                    final BlockNbtComponent.Pos pos = (BlockNbtComponent.Pos)context.deserialize(object.get("block"), (Type)BlockNbtComponent.Pos.class);
                    component = nbt(BlockNbtComponent.builder(), nbt, interpret).pos(pos);
                }
                else if (object.has("entity")) {
                    component = nbt(EntityNbtComponent.builder(), nbt, interpret).selector(object.get("entity").getAsString());
                }
                else {
                    if (!object.has("storage")) {
                        throw notSureHowToDeserialize(element);
                    }
                    component = nbt(StorageNbtComponent.builder(), nbt, interpret).storage(Key.of(object.get("storage").getAsString()));
                }
            }
            if (object.has("extra")) {
                final JsonArray extra = object.getAsJsonArray("extra");
                for (int j = 0, size2 = extra.size(); j < size2; ++j) {
                    final JsonElement extraElement = extra.get(j);
                    component.append(this.deserialize0(extraElement, context));
                }
            }
            final Style style = (Style)context.deserialize(element, (Type)Style.class);
            if (!style.isEmpty()) {
                component.style(style);
            }
            return (BuildableComponent<?, ?>)component.build();
        }
    }
    
    private static <C extends NbtComponent<C, B>, B extends NbtComponentBuilder<C, B>> B nbt(final B builder, final String nbt, final boolean interpret) {
        return ((NbtComponentBuilder<C, NbtComponentBuilder<NbtComponent, B>>)builder).nbtPath(nbt).interpret(interpret);
    }
    
    public JsonElement serialize(final Component src, final Type typeOfSrc, final JsonSerializationContext context) {
        final JsonObject object = new JsonObject();
        if (src instanceof TextComponent) {
            object.addProperty("text", ((TextComponent)src).content());
        }
        else if (src instanceof TranslatableComponent) {
            final TranslatableComponent tc = (TranslatableComponent)src;
            object.addProperty("translate", tc.key());
            if (!tc.args().isEmpty()) {
                final JsonArray with = new JsonArray();
                for (final Component arg : tc.args()) {
                    with.add(context.serialize((Object)arg));
                }
                object.add("with", (JsonElement)with);
            }
        }
        else if (src instanceof ScoreComponent) {
            final ScoreComponent sc = (ScoreComponent)src;
            final JsonObject score = new JsonObject();
            score.addProperty("name", sc.name());
            score.addProperty("objective", sc.objective());
            final String value = sc.value();
            if (value != null) {
                score.addProperty("value", value);
            }
            object.add("score", (JsonElement)score);
        }
        else if (src instanceof SelectorComponent) {
            object.addProperty("selector", ((SelectorComponent)src).pattern());
        }
        else if (src instanceof KeybindComponent) {
            object.addProperty("keybind", ((KeybindComponent)src).keybind());
        }
        else {
            if (!(src instanceof NbtComponent)) {
                throw notSureHowToSerialize(src);
            }
            final NbtComponent<?, ?> nc = (NbtComponent<?, ?>)src;
            object.addProperty("nbt", nc.nbtPath());
            object.addProperty("interpret", Boolean.valueOf(nc.interpret()));
            if (src instanceof BlockNbtComponent) {
                final JsonElement position = context.serialize((Object)((BlockNbtComponent)nc).pos());
                object.add("block", position);
            }
            else if (src instanceof EntityNbtComponent) {
                object.addProperty("entity", ((EntityNbtComponent)nc).selector());
            }
            else {
                if (!(src instanceof StorageNbtComponent)) {
                    throw notSureHowToSerialize(src);
                }
                object.addProperty("storage", ((StorageNbtComponent)nc).storage().asString());
            }
        }
        final List<Component> children = src.children();
        if (!children.isEmpty()) {
            final JsonArray extra = new JsonArray();
            for (final Component child : children) {
                extra.add(context.serialize((Object)child));
            }
            object.add("extra", (JsonElement)extra);
        }
        if (src.hasStyling()) {
            final JsonElement style = context.serialize((Object)src.style());
            if (style.isJsonObject()) {
                for (final Map.Entry<String, JsonElement> entry : ((JsonObject)style).entrySet()) {
                    object.add((String)entry.getKey(), (JsonElement)entry.getValue());
                }
            }
        }
        return (JsonElement)object;
    }
    
    private static JsonParseException notSureHowToDeserialize(final JsonElement element) {
        return new JsonParseException("Don't know how to turn " + element + " into a Component");
    }
    
    private static IllegalArgumentException notSureHowToSerialize(final Component component) {
        return new IllegalArgumentException("Don't know how to serialize " + component + " as a Component");
    }
    
    static {
        INSTANCE = new ComponentSerializerImpl();
    }
}
