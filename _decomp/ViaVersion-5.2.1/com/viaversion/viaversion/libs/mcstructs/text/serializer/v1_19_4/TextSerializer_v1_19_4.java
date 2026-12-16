// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_19_4;

import java.util.Iterator;
import com.viaversion.viaversion.libs.mcstructs.text.components.nbt.StorageNbtComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.nbt.EntityNbtComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.nbt.BlockNbtComponent;
import com.viaversion.viaversion.libs.gson.JsonParseException;
import com.viaversion.viaversion.libs.mcstructs.text.components.NbtComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.KeybindComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.SelectorComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.ScoreComponent;
import com.viaversion.viaversion.libs.gson.JsonPrimitive;
import com.viaversion.viaversion.libs.mcstructs.text.components.TranslationComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.StringComponent;
import com.viaversion.viaversion.libs.gson.JsonArray;
import java.util.Map;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.gson.JsonSerializationContext;
import java.lang.reflect.Type;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.gson.JsonSerializer;

public class TextSerializer_v1_19_4 implements JsonSerializer<ATextComponent>
{
    @Override
    public JsonElement serialize(final ATextComponent src, final Type typeOfSrc, final JsonSerializationContext context) {
        final JsonObject serializedComponent = new JsonObject();
        if (!src.getStyle().isEmpty()) {
            final JsonElement serializedStyle = context.serialize(src.getStyle());
            if (serializedStyle.isJsonObject()) {
                final JsonObject serializedStyleObject = serializedStyle.getAsJsonObject();
                for (final Map.Entry<String, JsonElement> entry : serializedStyleObject.entrySet()) {
                    serializedComponent.add(entry.getKey(), entry.getValue());
                }
            }
        }
        if (!src.getSiblings().isEmpty()) {
            final JsonArray siblings = new JsonArray();
            for (final ATextComponent sibling : src.getSiblings()) {
                siblings.add(this.serialize(sibling, (Type)sibling.getClass(), context));
            }
            serializedComponent.add("extra", siblings);
        }
        if (src instanceof StringComponent) {
            serializedComponent.addProperty("text", ((StringComponent)src).getText());
        }
        else if (src instanceof TranslationComponent) {
            final TranslationComponent translationComponent = (TranslationComponent)src;
            serializedComponent.addProperty("translate", translationComponent.getKey());
            if (translationComponent.getFallback() != null) {
                serializedComponent.addProperty("fallback", translationComponent.getFallback());
            }
            if (translationComponent.getArgs().length > 0) {
                final JsonArray with = new JsonArray();
                final Object[] args2;
                final Object[] args = args2 = translationComponent.getArgs();
                for (final Object arg : args2) {
                    if (arg instanceof ATextComponent) {
                        with.add(this.serialize((ATextComponent)arg, (Type)arg.getClass(), context));
                    }
                    else {
                        with.add(new JsonPrimitive(String.valueOf(arg)));
                    }
                }
                serializedComponent.add("with", with);
            }
        }
        else if (src instanceof ScoreComponent) {
            final ScoreComponent scoreComponent = (ScoreComponent)src;
            final JsonObject serializedScore = new JsonObject();
            serializedScore.addProperty("name", scoreComponent.getName());
            serializedScore.addProperty("objective", scoreComponent.getObjective());
            serializedComponent.add("score", serializedScore);
        }
        else if (src instanceof SelectorComponent) {
            final SelectorComponent selectorComponent = (SelectorComponent)src;
            serializedComponent.addProperty("selector", selectorComponent.getSelector());
            if (selectorComponent.getSeparator() != null) {
                serializedComponent.add("separator", this.serialize(selectorComponent.getSeparator(), typeOfSrc, context));
            }
        }
        else if (src instanceof KeybindComponent) {
            serializedComponent.addProperty("keybind", ((KeybindComponent)src).getKeybind());
        }
        else {
            if (!(src instanceof NbtComponent)) {
                throw new JsonParseException("Don't know how to serialize " + src + " as a Component");
            }
            final NbtComponent nbtComponent = (NbtComponent)src;
            serializedComponent.addProperty("nbt", nbtComponent.getComponent());
            serializedComponent.addProperty("interpret", nbtComponent.isResolve());
            if (nbtComponent.getSeparator() != null) {
                serializedComponent.add("separator", this.serialize(nbtComponent.getSeparator(), typeOfSrc, context));
            }
            if (nbtComponent instanceof BlockNbtComponent) {
                serializedComponent.addProperty("block", ((BlockNbtComponent)nbtComponent).getPos());
            }
            else if (nbtComponent instanceof EntityNbtComponent) {
                serializedComponent.addProperty("entity", ((EntityNbtComponent)nbtComponent).getSelector());
            }
            else {
                if (!(nbtComponent instanceof StorageNbtComponent)) {
                    throw new JsonParseException("Don't know how to serialize " + src + " as a Component");
                }
                serializedComponent.addProperty("storage", ((StorageNbtComponent)nbtComponent).getId().get());
            }
        }
        return serializedComponent;
    }
}
