// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.utils;

import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.viaversion.libs.gson.JsonPrimitive;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.gson.JsonObject;
import javax.annotation.Nullable;
import com.viaversion.viaversion.libs.gson.JsonElement;
import javax.annotation.ParametersAreNonnullByDefault;

@Deprecated
@ParametersAreNonnullByDefault
public class CodecUtils
{
    public static boolean isString(@Nullable final JsonElement element) {
        return element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isString();
    }
    
    public static boolean isNumber(@Nullable final JsonElement element) {
        return element != null && element.isJsonPrimitive() && (element.getAsJsonPrimitive().isNumber() || element.getAsJsonPrimitive().isBoolean());
    }
    
    public static boolean isObject(@Nullable final JsonElement element) {
        return element != null && element.isJsonObject();
    }
    
    public static boolean containsString(final JsonObject obj, final String name) {
        return obj.has(name) && isString(obj.get(name));
    }
    
    public static boolean containsArray(final JsonObject obj, final String name) {
        return obj.has(name) && obj.get(name).isJsonArray();
    }
    
    public static boolean containsObject(final JsonObject obj, final String name) {
        return obj.has(name) && isObject(obj.get(name));
    }
    
    @Nullable
    public static Boolean optionalBoolean(final CompoundTag tag, final String name) {
        if (!tag.contains(name)) {
            return null;
        }
        return requiredBoolean(tag, name);
    }
    
    @Nullable
    public static Boolean optionalBoolean(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            return null;
        }
        return requiredBoolean(obj, name);
    }
    
    @Nullable
    public static Integer optionalInt(final CompoundTag tag, final String name) {
        if (!tag.contains(name)) {
            return null;
        }
        return requiredInt(tag, name);
    }
    
    @Nullable
    public static Integer optionalInt(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            return null;
        }
        return requiredInt(obj, name);
    }
    
    @Nullable
    public static String optionalString(final CompoundTag tag, final String name) {
        if (!tag.contains(name)) {
            return null;
        }
        return requiredString(tag, name);
    }
    
    @Nullable
    public static String optionalString(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            return null;
        }
        return requiredString(obj, name);
    }
    
    @Nullable
    public static CompoundTag optionalCompound(final CompoundTag tag, final String name) {
        if (!tag.contains(name)) {
            return null;
        }
        return requiredCompound(tag, name);
    }
    
    @Nullable
    public static JsonObject optionalObject(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            return null;
        }
        return requiredObject(obj, name);
    }
    
    public static boolean requiredBoolean(final CompoundTag tag, final String name) {
        if (!(tag.get(name) instanceof ByteTag)) {
            throw new IllegalArgumentException("Expected byte tag for '" + name + "' tag");
        }
        return tag.get(name) instanceof ByteTag && ((ByteTag)tag.get(name)).asBoolean();
    }
    
    public static boolean requiredBoolean(final JsonObject obj, final String name) {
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
    
    public static int requiredInt(final CompoundTag tag, final String name) {
        if (!(tag.get(name) instanceof IntTag)) {
            throw new IllegalArgumentException("Expected int tag for '" + name + "' tag");
        }
        return (tag.get(name) instanceof IntTag) ? ((IntTag)tag.get(name)).asInt() : 0;
    }
    
    public static int requiredInt(final JsonObject obj, final String name) {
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
    
    public static String requiredString(final CompoundTag tag, final String name) {
        if (!(tag.get(name) instanceof StringTag)) {
            throw new IllegalArgumentException("Expected string tag for '" + name + "' tag");
        }
        return (tag.get(name) instanceof StringTag) ? ((StringTag)tag.get(name)).getValue() : "";
    }
    
    public static String requiredString(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            throw new IllegalArgumentException("Missing string for '" + name + "' tag");
        }
        final JsonElement element = obj.get(name);
        if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isString()) {
            throw new IllegalArgumentException("Expected string for '" + name + "' tag");
        }
        return element.getAsString();
    }
    
    public static CompoundTag requiredCompound(final CompoundTag tag, final String name) {
        if (!(tag.get(name) instanceof CompoundTag)) {
            throw new IllegalArgumentException("Expected compound tag for '" + name + "' tag");
        }
        return (CompoundTag)((tag.get(name) instanceof CompoundTag) ? tag.get(name) : new CompoundTag());
    }
    
    public static JsonObject requiredObject(final JsonObject obj, final String name) {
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
