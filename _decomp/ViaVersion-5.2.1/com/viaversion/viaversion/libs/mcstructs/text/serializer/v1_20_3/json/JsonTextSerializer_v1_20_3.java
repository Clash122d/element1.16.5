// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.json;

import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import java.util.Iterator;
import java.util.Map;
import com.viaversion.viaversion.libs.mcstructs.text.components.nbt.StorageNbtComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.nbt.BlockNbtComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.nbt.EntityNbtComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.NbtComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.SelectorComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.ScoreComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.KeybindComponent;
import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.viaversion.libs.mcstructs.text.components.TranslationComponent;
import com.viaversion.viaversion.libs.gson.JsonPrimitive;
import com.viaversion.viaversion.libs.mcstructs.text.components.StringComponent;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import java.util.function.Function;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.subtypes.IStyleSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.CodecUtils_v1_20_3;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.subtypes.ITextComponentSerializer;

public class JsonTextSerializer_v1_20_3 implements ITextComponentSerializer<JsonElement>, CodecUtils_v1_20_3
{
    private final IStyleSerializer<JsonElement> styleSerializer;
    
    public JsonTextSerializer_v1_20_3(final Function<JsonTextSerializer_v1_20_3, IStyleSerializer<JsonElement>> styleSerializer) {
        this.styleSerializer = styleSerializer.apply(this);
    }
    
    @Override
    public IStyleSerializer<JsonElement> getStyleSerializer() {
        return this.styleSerializer;
    }
    
    @Override
    public JsonElement serialize(final ATextComponent object) {
        final JsonObject out = new JsonObject();
        if (object instanceof StringComponent) {
            final StringComponent component = (StringComponent)object;
            if (component.getSiblings().isEmpty() && component.getStyle().isEmpty()) {
                return new JsonPrimitive(component.getText());
            }
            out.addProperty("text", component.getText());
        }
        else if (object instanceof TranslationComponent) {
            final TranslationComponent component2 = (TranslationComponent)object;
            out.addProperty("translate", component2.getKey());
            if (component2.getFallback() != null) {
                out.addProperty("fallback", component2.getFallback());
            }
            if (component2.getArgs().length > 0) {
                final JsonArray args = new JsonArray();
                for (final Object arg : component2.getArgs()) {
                    args.add(this.convert(arg));
                }
                out.add("with", args);
            }
        }
        else if (object instanceof KeybindComponent) {
            final KeybindComponent component3 = (KeybindComponent)object;
            out.addProperty("keybind", component3.getKeybind());
        }
        else if (object instanceof ScoreComponent) {
            final ScoreComponent component4 = (ScoreComponent)object;
            final JsonObject score = new JsonObject();
            score.addProperty("name", component4.getName());
            score.addProperty("objective", component4.getObjective());
            out.add("score", score);
        }
        else if (object instanceof SelectorComponent) {
            final SelectorComponent component5 = (SelectorComponent)object;
            out.addProperty("selector", component5.getSelector());
            if (component5.getSeparator() != null) {
                out.add("separator", this.serialize(component5.getSeparator()));
            }
        }
        else {
            if (!(object instanceof NbtComponent)) {
                throw new IllegalArgumentException("Unknown component type: " + object.getClass().getName());
            }
            final NbtComponent component6 = (NbtComponent)object;
            out.addProperty("nbt", component6.getComponent());
            if (component6.isResolve()) {
                out.addProperty("interpret", true);
            }
            if (component6 instanceof EntityNbtComponent) {
                final EntityNbtComponent entityComponent = (EntityNbtComponent)component6;
                out.addProperty("entity", entityComponent.getSelector());
            }
            else if (component6 instanceof BlockNbtComponent) {
                final BlockNbtComponent blockNbtComponent = (BlockNbtComponent)component6;
                out.addProperty("block", blockNbtComponent.getPos());
            }
            else {
                if (!(component6 instanceof StorageNbtComponent)) {
                    throw new IllegalArgumentException("Unknown Nbt component type: " + component6.getClass().getName());
                }
                final StorageNbtComponent storageNbtComponent = (StorageNbtComponent)component6;
                out.addProperty("storage", storageNbtComponent.getId().get());
            }
        }
        final JsonObject style = this.styleSerializer.serialize(object.getStyle()).getAsJsonObject();
        if (!style.isEmpty()) {
            for (final Map.Entry<String, JsonElement> entry : style.entrySet()) {
                out.add(entry.getKey(), entry.getValue());
            }
        }
        if (!object.getSiblings().isEmpty()) {
            final JsonArray siblings = new JsonArray();
            for (final ATextComponent sibling : object.getSiblings()) {
                siblings.add(this.serialize(sibling));
            }
            out.add("extra", siblings);
        }
        return out;
    }
    
    protected JsonElement convert(final Object object) {
        if (object instanceof Boolean) {
            return new JsonPrimitive((Boolean)object);
        }
        if (object instanceof Number) {
            return new JsonPrimitive((Number)object);
        }
        if (object instanceof String) {
            return new JsonPrimitive((String)object);
        }
        if (object instanceof ATextComponent) {
            return this.serialize((ATextComponent)object);
        }
        throw new IllegalArgumentException("Unknown object type: " + object.getClass().getName());
    }
    
    @Override
    public ATextComponent deserialize(final JsonElement object) {
        if (this.isString(object)) {
            return new StringComponent(object.getAsString());
        }
        if (object.isJsonArray()) {
            if (object.getAsJsonArray().isEmpty()) {
                throw new IllegalArgumentException("Empty json array");
            }
            final JsonArray array = object.getAsJsonArray();
            final ATextComponent[] components = new ATextComponent[array.size()];
            for (int i = 0; i < array.size(); ++i) {
                components[i] = this.deserialize(array.get(i));
            }
            if (components.length == 1) {
                return components[0];
            }
            final ATextComponent parent = components[0];
            for (int j = 1; j < components.length; ++j) {
                parent.append(components[j]);
            }
            return parent;
        }
        else {
            if (!object.isJsonObject()) {
                throw new IllegalArgumentException("Unknown component type: " + object.getClass().getSimpleName());
            }
            ATextComponent component = null;
            final JsonObject obj = object.getAsJsonObject();
            final String type = this.optionalString(obj, "type");
            if (this.containsString(obj, "text") && (type == null || type.equals("text"))) {
                component = new StringComponent(obj.get("text").getAsString());
            }
            else if (this.containsString(obj, "translate") && (type == null || type.equals("translatable"))) {
                final String key = obj.get("translate").getAsString();
                final String fallback = this.optionalString(obj, "fallback");
                if (obj.has("with")) {
                    if (!this.containsArray(obj, "with")) {
                        throw new IllegalArgumentException("Expected json array for 'with' tag");
                    }
                    final JsonArray with = obj.getAsJsonArray("with");
                    final Object[] args = new Object[with.size()];
                    for (int k = 0; k < with.size(); ++k) {
                        final JsonElement arg = with.get(k);
                        if (this.isNumber(arg)) {
                            if (arg.getAsJsonPrimitive().isNumber()) {
                                args[k] = arg.getAsInt();
                            }
                            else {
                                args[k] = (arg.getAsBoolean() ? 1 : 0);
                            }
                        }
                        else if (this.isString(arg)) {
                            args[k] = arg.getAsString();
                        }
                        else {
                            args[k] = this.deserialize(arg);
                        }
                    }
                    component = new TranslationComponent(key, args).setFallback(fallback);
                }
                else {
                    component = new TranslationComponent(key, new Object[0]).setFallback(fallback);
                }
            }
            else if (this.containsString(obj, "keybind") && (type == null || type.equals("keybind"))) {
                component = new KeybindComponent(obj.get("keybind").getAsString());
            }
            else if (this.containsObject(obj, "score") && this.containsString(obj.getAsJsonObject("score"), "name") && this.containsString(obj.getAsJsonObject("score"), "objective") && (type == null || type.equals("score"))) {
                final JsonObject score = obj.getAsJsonObject("score");
                final String name = score.get("name").getAsString();
                final String objective = score.get("objective").getAsString();
                component = new ScoreComponent(name, objective);
            }
            else if (this.containsString(obj, "selector") && (type == null || type.equals("selector"))) {
                final String selector = obj.get("selector").getAsString();
                ATextComponent separator = null;
                if (obj.has("separator")) {
                    separator = this.deserialize(obj.get("separator"));
                }
                component = new SelectorComponent(selector, separator);
            }
            else {
                if (!this.containsString(obj, "nbt") || (type != null && !type.equals("nbt"))) {
                    throw new IllegalArgumentException("Unknown component type: " + obj.getClass().getSimpleName());
                }
                final String nbt = obj.get("nbt").getAsString();
                final boolean interpret = Boolean.TRUE.equals(this.optionalBoolean(obj, "interpret"));
                ATextComponent separator2 = null;
                if (obj.has("separator")) {
                    try {
                        separator2 = this.deserialize(obj.get("separator"));
                    }
                    catch (final Throwable t) {}
                }
                final String source = this.optionalString(obj, "source");
                boolean typeFound = false;
                Label_0978: {
                    if (this.containsString(obj, "entity") && (source == null || source.equals("entity"))) {
                        component = new EntityNbtComponent(nbt, interpret, separator2, obj.get("entity").getAsString());
                        typeFound = true;
                    }
                    else if (this.containsString(obj, "block") && (source == null || source.equals("block"))) {
                        component = new BlockNbtComponent(nbt, interpret, separator2, obj.get("block").getAsString());
                        typeFound = true;
                    }
                    else if (this.containsString(obj, "storage")) {
                        if (source != null) {
                            if (!source.equals("storage")) {
                                break Label_0978;
                            }
                        }
                        try {
                            component = new StorageNbtComponent(nbt, interpret, separator2, Identifier.of(obj.get("storage").getAsString()));
                            typeFound = true;
                        }
                        catch (final Throwable t2) {}
                    }
                }
                if (!typeFound) {
                    throw new IllegalArgumentException("Unknown Nbt component type: " + obj.getClass().getSimpleName());
                }
            }
            final Style style = this.styleSerializer.deserialize(obj);
            if (!style.isEmpty()) {
                component.setStyle(style);
            }
            if (obj.has("extra")) {
                if (!obj.has("extra") || !obj.get("extra").isJsonArray()) {
                    throw new IllegalArgumentException("Expected json array for 'extra' tag");
                }
                final JsonArray extraList = obj.getAsJsonArray("extra");
                if (extraList.isEmpty()) {
                    throw new IllegalArgumentException("Empty extra json array");
                }
                final ATextComponent[] extra = new ATextComponent[extraList.size()];
                for (int l = 0; l < extraList.size(); ++l) {
                    extra[l] = this.deserialize(extraList.get(l));
                }
                component.append(extra);
            }
            return component;
        }
    }
}
