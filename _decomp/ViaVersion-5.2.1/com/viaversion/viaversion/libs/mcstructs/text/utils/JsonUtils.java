// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.utils;

import java.util.Iterator;
import java.util.List;
import com.viaversion.viaversion.libs.gson.JsonArray;
import java.util.Collection;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import java.util.Comparator;
import javax.annotation.Nullable;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.gson.JsonSyntaxException;
import com.viaversion.viaversion.libs.gson.JsonElement;

public class JsonUtils
{
    public static boolean getBoolean(final JsonElement element, final String key) {
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isBoolean()) {
            return element.getAsBoolean();
        }
        throw new JsonSyntaxException("Expected " + key + " to be a boolean, was " + element);
    }
    
    public static boolean getBoolean(final JsonObject object, final String key) {
        if (object.has(key)) {
            return getBoolean(object.get(key), key);
        }
        throw new JsonSyntaxException("Missing " + key + ", expected to find a boolean");
    }
    
    public static boolean getBoolean(final JsonObject object, final String key, final boolean fallback) {
        if (object.has(key)) {
            return getBoolean(object, key);
        }
        return fallback;
    }
    
    public static int getInt(final JsonElement element, final String key) {
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
            return element.getAsInt();
        }
        throw new JsonSyntaxException("Expected " + key + " to be a boolean, was " + element);
    }
    
    public static int getInt(final JsonObject object, final String key) {
        if (object.has(key)) {
            return getInt(object.get(key), key);
        }
        throw new JsonSyntaxException("Missing " + key + ", expected to find a boolean");
    }
    
    public static int getInt(final JsonObject object, final String key, final int fallback) {
        if (object.has(key)) {
            return getInt(object, key);
        }
        return fallback;
    }
    
    public static String getString(final JsonElement element, final String key) {
        if (element.isJsonPrimitive()) {
            return element.getAsString();
        }
        throw new JsonSyntaxException("Expected " + key + " to be a string, was " + element);
    }
    
    public static String getString(final JsonObject object, final String key) {
        if (object.has(key)) {
            return getString(object.get(key), key);
        }
        throw new JsonSyntaxException("Missing " + key + ", expected to find a string");
    }
    
    public static String getString(final JsonObject object, final String key, final String fallback) {
        if (object.has(key)) {
            return getString(object, key);
        }
        return fallback;
    }
    
    public static JsonObject getJsonObject(final JsonElement element, final String key) {
        if (element.isJsonObject()) {
            return element.getAsJsonObject();
        }
        throw new JsonSyntaxException("Expected " + key + " to be a JsonObject, was " + element);
    }
    
    public static JsonObject getJsonObject(final JsonObject object, final String key) {
        if (object.has(key)) {
            return getJsonObject(object.get(key), key);
        }
        throw new JsonSyntaxException("Missing " + key + ", expected to find a JsonObject");
    }
    
    public static String toSortedString(@Nullable final JsonElement element, @Nullable final Comparator<String> comparator) {
        if (element == null) {
            return null;
        }
        if (comparator != null) {
            return sort(element, comparator).toString();
        }
        return sort(element, Comparator.naturalOrder()).toString();
    }
    
    public static JsonElement sort(@Nullable final JsonElement element, @Nonnull final Comparator<String> comparator) {
        if (element == null) {
            return null;
        }
        if (element.isJsonArray()) {
            final JsonArray array = element.getAsJsonArray();
            for (int i = 0; i < array.size(); ++i) {
                array.set(i, sort(array.get(i), comparator));
            }
            return array;
        }
        if (element.isJsonObject()) {
            final JsonObject object = element.getAsJsonObject();
            final JsonObject sorted = new JsonObject();
            final List<String> keys = new ArrayList<String>(object.keySet());
            keys.sort(comparator);
            for (final String key : keys) {
                sorted.add(key, sort(object.get(key), comparator));
            }
            return sorted;
        }
        return element;
    }
}
