// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3;

import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.viaversion.libs.gson.JsonObject;
import javax.annotation.Nullable;
import com.viaversion.viaversion.libs.gson.JsonPrimitive;
import com.viaversion.viaversion.libs.gson.JsonElement;
import java.util.Iterator;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.nbt.tag.NumberArrayTag;
import com.viaversion.nbt.tag.CompoundTag;
import java.util.Collection;
import java.util.ArrayList;
import com.viaversion.nbt.tag.Tag;
import java.util.List;
import com.viaversion.nbt.tag.ListTag;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public interface CodecUtils_v1_20_3
{
    default List<Tag> unwrapMarkers(final ListTag<?> list) {
        final List<Tag> tags = new ArrayList<Tag>((Collection<? extends Tag>)list.getValue());
        if (CompoundTag.class == list.getElementType()) {
            for (int i = 0; i < tags.size(); ++i) {
                final CompoundTag compound = tags.get(i);
                if (compound.size() == 1) {
                    final Tag wrapped = compound.get("");
                    if (wrapped != null) {
                        tags.set(i, wrapped);
                    }
                }
            }
        }
        return tags;
    }
    
    default List<Number> asNumberStream(final Tag tag) {
        final List<Number> numbers = new ArrayList<Number>();
        ListTag<?> list;
        if (tag instanceof NumberArrayTag) {
            list = ((NumberArrayTag)tag).toListTag();
        }
        else {
            if (!(tag instanceof ListTag)) {
                throw new IllegalArgumentException("Expected list or array tag");
            }
            list = (ListTag)tag;
        }
        final List<Tag> unwrapped = this.unwrapMarkers(list);
        for (final Tag number : unwrapped) {
            if (!(number instanceof NumberTag)) {
                throw new IllegalArgumentException("Expected number tag");
            }
            numbers.add(((NumberTag)number).getValue());
        }
        return numbers;
    }
    
    default List<Number> asNumberStream(final JsonElement element) {
        if (!element.isJsonArray()) {
            throw new IllegalArgumentException("Expected array element");
        }
        final List<Number> numbers = new ArrayList<Number>();
        for (final JsonElement elem : element.getAsJsonArray()) {
            if (!this.isNumber(elem)) {
                throw new IllegalArgumentException("Expected number element");
            }
            final JsonPrimitive primitive = element.getAsJsonPrimitive();
            if (primitive.isNumber()) {
                numbers.add(primitive.getAsInt());
            }
            else {
                if (!primitive.isBoolean()) {
                    throw new UnsupportedOperationException("Unsupported number type: " + primitive);
                }
                numbers.add((int)(primitive.getAsBoolean() ? 1 : 0));
            }
        }
        return numbers;
    }
    
    default boolean isString(@Nullable final JsonElement element) {
        return element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isString();
    }
    
    default boolean isNumber(@Nullable final JsonElement element) {
        return element != null && element.isJsonPrimitive() && (element.getAsJsonPrimitive().isNumber() || element.getAsJsonPrimitive().isBoolean());
    }
    
    default boolean isObject(@Nullable final JsonElement element) {
        return element != null && element.isJsonObject();
    }
    
    default boolean containsString(final JsonObject obj, final String name) {
        return obj.has(name) && this.isString(obj.get(name));
    }
    
    default boolean containsArray(final JsonObject obj, final String name) {
        return obj.has(name) && obj.get(name).isJsonArray();
    }
    
    default boolean containsObject(final JsonObject obj, final String name) {
        return obj.has(name) && this.isObject(obj.get(name));
    }
    
    @Nullable
    default Boolean optionalBoolean(final CompoundTag tag, final String name) {
        if (!tag.contains(name)) {
            return null;
        }
        return this.requiredBoolean(tag, name);
    }
    
    @Nullable
    default Boolean optionalBoolean(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            return null;
        }
        return this.requiredBoolean(obj, name);
    }
    
    @Nullable
    default Integer optionalInt(final CompoundTag tag, final String name) {
        if (!tag.contains(name)) {
            return null;
        }
        return this.requiredInt(tag, name);
    }
    
    @Nullable
    default Integer optionalInt(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            return null;
        }
        return this.requiredInt(obj, name);
    }
    
    @Nullable
    default String optionalString(final CompoundTag tag, final String name) {
        if (!tag.contains(name)) {
            return null;
        }
        return this.requiredString(tag, name);
    }
    
    @Nullable
    default String optionalString(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            return null;
        }
        return this.requiredString(obj, name);
    }
    
    @Nullable
    default CompoundTag optionalCompound(final CompoundTag tag, final String name) {
        if (!tag.contains(name)) {
            return null;
        }
        return this.requiredCompound(tag, name);
    }
    
    @Nullable
    default JsonObject optionalObject(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            return null;
        }
        return this.requiredObject(obj, name);
    }
    
    default boolean requiredBoolean(final CompoundTag tag, final String name) {
        if (!(tag.get(name) instanceof ByteTag)) {
            throw new IllegalArgumentException("Expected byte tag for '" + name + "' tag");
        }
        return tag.get(name) instanceof ByteTag && ((ByteTag)tag.get(name)).asBoolean();
    }
    
    default boolean requiredBoolean(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            throw new IllegalArgumentException("Missing boolean for '" + name + "' tag");
        }
        final JsonElement element = obj.get(name);
        if (!element.isJsonPrimitive()) {
            throw new IllegalArgumentException("Expected boolean for '" + name + "' tag");
        }
        final JsonPrimitive primitive = element.getAsJsonPrimitive();
        if (primitive.isBoolean()) {
            return primitive.getAsBoolean();
        }
        if (primitive.isNumber()) {
            return primitive.getAsInt() != 0;
        }
        throw new IllegalArgumentException("Expected boolean for '" + name + "' tag");
    }
    
    default int requiredInt(final CompoundTag tag, final String name) {
        if (!(tag.get(name) instanceof IntTag)) {
            throw new IllegalArgumentException("Expected int tag for '" + name + "' tag");
        }
        return (tag.get(name) instanceof IntTag) ? ((IntTag)tag.get(name)).asInt() : 0;
    }
    
    default int requiredInt(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            throw new IllegalArgumentException("Missing int for '" + name + "' tag");
        }
        final JsonElement element = obj.get(name);
        if (!element.isJsonPrimitive()) {
            throw new IllegalArgumentException("Expected int for '" + name + "' tag");
        }
        final JsonPrimitive primitive = element.getAsJsonPrimitive();
        if (primitive.isNumber()) {
            return primitive.getAsInt();
        }
        if (primitive.isBoolean()) {
            return primitive.getAsBoolean() ? 1 : 0;
        }
        throw new IllegalArgumentException("Expected int for '" + name + "' tag");
    }
    
    default String requiredString(final CompoundTag tag, final String name) {
        if (!(tag.get(name) instanceof StringTag)) {
            throw new IllegalArgumentException("Expected string tag for '" + name + "' tag");
        }
        return (tag.get(name) instanceof StringTag) ? ((StringTag)tag.get(name)).getValue() : "";
    }
    
    default String requiredString(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            throw new IllegalArgumentException("Missing string for '" + name + "' tag");
        }
        final JsonElement element = obj.get(name);
        if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isString()) {
            throw new IllegalArgumentException("Expected string for '" + name + "' tag");
        }
        return element.getAsString();
    }
    
    default CompoundTag requiredCompound(final CompoundTag tag, final String name) {
        if (!(tag.get(name) instanceof CompoundTag)) {
            throw new IllegalArgumentException("Expected compound tag for '" + name + "' tag");
        }
        return (CompoundTag)((tag.get(name) instanceof CompoundTag) ? tag.get(name) : new CompoundTag());
    }
    
    default JsonObject requiredObject(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            throw new IllegalArgumentException("Missing object for '" + name + "' tag");
        }
        final JsonElement element = obj.get(name);
        if (!element.isJsonObject()) {
            throw new IllegalArgumentException("Expected object for '" + name + "' tag");
        }
        return element.getAsJsonObject();
    }
}
