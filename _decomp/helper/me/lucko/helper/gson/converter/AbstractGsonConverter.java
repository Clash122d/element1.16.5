// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.gson.converter;

import javax.annotation.Nullable;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonArray;
import java.util.Iterator;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import me.lucko.helper.utils.annotation.NonnullByDefault;
import java.util.Set;
import java.util.List;
import java.util.Map;

@NonnullByDefault
abstract class AbstractGsonConverter<M extends Map<String, Object>, L extends List<Object>, S extends Set<Object>> implements GsonConverter
{
    protected abstract MapBuilder<M, String, Object> newMapBuilder();
    
    protected abstract ListBuilder<L, Object> newListBuilder();
    
    protected abstract SetBuilder<S, Object> newSetBuilder();
    
    @Override
    public M unwrapObject(final JsonObject object) {
        final MapBuilder<M, String, Object> builder = this.newMapBuilder();
        for (final Map.Entry<String, JsonElement> e : object.entrySet()) {
            builder.put(e.getKey(), this.unwrapElement(e.getValue()));
        }
        return builder.build();
    }
    
    @Override
    public L unwrapArray(final JsonArray array) {
        final ListBuilder<L, Object> builder = this.newListBuilder();
        for (final JsonElement element : array) {
            builder.add(this.unwrapElement(element));
        }
        return builder.build();
    }
    
    @Override
    public S unwrapArrayToSet(final JsonArray array) {
        final SetBuilder<S, Object> builder = this.newSetBuilder();
        for (final JsonElement element : array) {
            builder.add(this.unwrapElement(element));
        }
        return builder.build();
    }
    
    @Override
    public Object unwarpPrimitive(final JsonPrimitive primitive) {
        if (primitive.isBoolean()) {
            return primitive.getAsBoolean();
        }
        if (primitive.isNumber()) {
            return primitive.getAsNumber();
        }
        if (primitive.isString()) {
            return primitive.getAsString();
        }
        throw new IllegalArgumentException("Unknown primitive type: " + primitive);
    }
    
    @Nullable
    @Override
    public Object unwrapElement(final JsonElement element) {
        if (element.isJsonNull()) {
            return null;
        }
        if (element.isJsonArray()) {
            return this.unwrapArray(element.getAsJsonArray());
        }
        if (element.isJsonObject()) {
            return this.unwrapObject(element.getAsJsonObject());
        }
        if (element.isJsonPrimitive()) {
            return this.unwarpPrimitive(element.getAsJsonPrimitive());
        }
        throw new IllegalArgumentException("Unknown element type: " + element);
    }
    
    @Override
    public JsonElement wrap(final Object object) {
        if (object instanceof JsonElement) {
            return (JsonElement)object;
        }
        if (object instanceof Iterable) {
            final Iterable iterable = (Iterable)object;
            final JsonArray array = new JsonArray();
            for (final Object o : iterable) {
                array.add(this.wrap(o));
            }
            return (JsonElement)array;
        }
        if (object instanceof Map) {
            final Map<?, ?> map = (Map<?, ?>)object;
            final JsonObject obj = new JsonObject();
            for (final Map.Entry<?, ?> e : map.entrySet()) {
                if (e.getKey() instanceof String) {
                    final String key = (String)e.getKey();
                    obj.add(key, this.wrap(e.getValue()));
                }
            }
            return (JsonElement)obj;
        }
        if (object instanceof String) {
            return (JsonElement)new JsonPrimitive((String)object);
        }
        if (object instanceof Character) {
            return (JsonElement)new JsonPrimitive((Character)object);
        }
        if (object instanceof Boolean) {
            return (JsonElement)new JsonPrimitive((Boolean)object);
        }
        if (object instanceof Number) {
            return (JsonElement)new JsonPrimitive((Number)object);
        }
        throw new IllegalArgumentException("Unable to wrap object: " + object.getClass());
    }
    
    protected interface SetBuilder<S extends Set<E>, E>
    {
        void add(@Nullable final E p0);
        
        S build();
    }
    
    protected interface ListBuilder<L extends List<E>, E>
    {
        void add(@Nullable final E p0);
        
        L build();
    }
    
    protected interface MapBuilder<M extends Map<K, V>, K, V>
    {
        void put(@Nullable final K p0, @Nullable final V p1);
        
        M build();
    }
}
