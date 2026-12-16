// 
// Decompiled by Procyon v0.6.0
// 

package com.mojang.serialization;

import java.util.function.UnaryOperator;
import java.util.stream.StreamSupport;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BiConsumer;
import com.mojang.datafixers.util.Pair;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.List;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonArray;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonNull;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;

public class JsonOps implements DynamicOps<JsonElement>
{
    public static final JsonOps INSTANCE;
    public static final JsonOps COMPRESSED;
    private final boolean compressed;
    
    protected JsonOps(final boolean compressed) {
        this.compressed = compressed;
    }
    
    @Override
    public JsonElement empty() {
        return JsonNull.INSTANCE;
    }
    
    @Override
    public <U> U convertTo(final DynamicOps<U> outOps, final JsonElement input) {
        if (input instanceof JsonObject) {
            return this.convertMap(outOps, input);
        }
        if (input instanceof JsonArray) {
            return this.convertList(outOps, input);
        }
        if (input instanceof JsonNull) {
            return outOps.empty();
        }
        final JsonPrimitive primitive = input.getAsJsonPrimitive();
        if (primitive.isString()) {
            return outOps.createString(primitive.getAsString());
        }
        if (primitive.isBoolean()) {
            return outOps.createBoolean(primitive.getAsBoolean());
        }
        final BigDecimal value = primitive.getAsBigDecimal();
        try {
            final long l = value.longValueExact();
            if ((byte)l == l) {
                return outOps.createByte((byte)l);
            }
            if ((short)l == l) {
                return outOps.createShort((short)l);
            }
            if ((int)l == l) {
                return outOps.createInt((int)l);
            }
            return outOps.createLong(l);
        }
        catch (final ArithmeticException e) {
            final double d = value.doubleValue();
            if ((float)d == d) {
                return outOps.createFloat((float)d);
            }
            return outOps.createDouble(d);
        }
    }
    
    @Override
    public DataResult<Number> getNumberValue(final JsonElement input) {
        if (input instanceof JsonPrimitive) {
            if (input.getAsJsonPrimitive().isNumber()) {
                return DataResult.success(input.getAsNumber());
            }
            if (this.compressed && input.getAsJsonPrimitive().isString()) {
                try {
                    return (DataResult<Number>)DataResult.success(Integer.parseInt(input.getAsString()));
                }
                catch (final NumberFormatException e) {
                    return DataResult.error(() -> "Not a number: " + e + " " + input);
                }
            }
        }
        return DataResult.error(() -> "Not a number: " + input);
    }
    
    @Override
    public JsonElement createNumeric(final Number i) {
        return new JsonPrimitive(i);
    }
    
    @Override
    public DataResult<Boolean> getBooleanValue(final JsonElement input) {
        if (input instanceof JsonPrimitive && input.getAsJsonPrimitive().isBoolean()) {
            return DataResult.success(input.getAsBoolean());
        }
        return DataResult.error(() -> "Not a boolean: " + input);
    }
    
    @Override
    public JsonElement createBoolean(final boolean value) {
        return new JsonPrimitive(value);
    }
    
    @Override
    public DataResult<String> getStringValue(final JsonElement input) {
        if (input instanceof JsonPrimitive && (input.getAsJsonPrimitive().isString() || (input.getAsJsonPrimitive().isNumber() && this.compressed))) {
            return DataResult.success(input.getAsString());
        }
        return DataResult.error(() -> "Not a string: " + input);
    }
    
    @Override
    public JsonElement createString(final String value) {
        return new JsonPrimitive(value);
    }
    
    @Override
    public DataResult<JsonElement> mergeToList(final JsonElement list, final JsonElement value) {
        if (!(list instanceof JsonArray) && list != this.empty()) {
            return DataResult.error(() -> "mergeToList called with not a list: " + list, list);
        }
        final JsonArray result = new JsonArray();
        if (list != this.empty()) {
            result.addAll(list.getAsJsonArray());
        }
        result.add(value);
        return (DataResult<JsonElement>)DataResult.success(result);
    }
    
    @Override
    public DataResult<JsonElement> mergeToList(final JsonElement list, final List<JsonElement> values) {
        if (!(list instanceof JsonArray) && list != this.empty()) {
            return DataResult.error(() -> "mergeToList called with not a list: " + list, list);
        }
        final JsonArray result = new JsonArray();
        if (list != this.empty()) {
            result.addAll(list.getAsJsonArray());
        }
        final JsonArray obj = result;
        Objects.requireNonNull(obj);
        values.forEach(obj::add);
        return (DataResult<JsonElement>)DataResult.success(result);
    }
    
    @Override
    public DataResult<JsonElement> mergeToMap(final JsonElement map, final JsonElement key, final JsonElement value) {
        if (!(map instanceof JsonObject) && map != this.empty()) {
            return DataResult.error(() -> "mergeToMap called with not a map: " + map, map);
        }
        if (!(key instanceof JsonPrimitive) || (!key.getAsJsonPrimitive().isString() && !this.compressed)) {
            return DataResult.error(() -> "key is not a string: " + key, map);
        }
        final JsonObject output = new JsonObject();
        if (map != this.empty()) {
            map.getAsJsonObject().entrySet().forEach(entry -> output.add(entry.getKey(), entry.getValue()));
        }
        output.add(key.getAsString(), value);
        return (DataResult<JsonElement>)DataResult.success(output);
    }
    
    @Override
    public DataResult<JsonElement> mergeToMap(final JsonElement map, final MapLike<JsonElement> values) {
        if (!(map instanceof JsonObject) && map != this.empty()) {
            return DataResult.error(() -> "mergeToMap called with not a map: " + map, map);
        }
        final JsonObject output = new JsonObject();
        if (map != this.empty()) {
            map.getAsJsonObject().entrySet().forEach(entry -> output.add(entry.getKey(), entry.getValue()));
        }
        final List<JsonElement> missed = (List<JsonElement>)Lists.newArrayList();
        values.entries().forEach(entry -> {
            final JsonElement key = entry.getFirst();
            if (!(key instanceof JsonPrimitive) || (!key.getAsJsonPrimitive().isString() && !this.compressed)) {
                missed.add(key);
                return;
            }
            else {
                output.add(key.getAsString(), entry.getSecond());
                return;
            }
        });
        if (!missed.isEmpty()) {
            return (DataResult<JsonElement>)DataResult.error(() -> "some keys are not strings: " + missed, output);
        }
        return (DataResult<JsonElement>)DataResult.success(output);
    }
    
    @Override
    public DataResult<Stream<Pair<JsonElement, JsonElement>>> getMapValues(final JsonElement input) {
        if (!(input instanceof JsonObject)) {
            return DataResult.error(() -> "Not a JSON object: " + input);
        }
        return DataResult.success(input.getAsJsonObject().entrySet().stream().map(entry -> Pair.of(new JsonPrimitive(entry.getKey()), (JsonElement)((entry.getValue() instanceof JsonNull) ? null : entry.getValue()))));
    }
    
    @Override
    public DataResult<Consumer<BiConsumer<JsonElement, JsonElement>>> getMapEntries(final JsonElement input) {
        if (!(input instanceof JsonObject)) {
            return DataResult.error(() -> "Not a JSON object: " + input);
        }
        return DataResult.success(c -> {
            input.getAsJsonObject().entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map.Entry<String, JsonElement> entry = iterator.next();
                c.accept(this.createString((String)entry.getKey()), (entry.getValue() instanceof JsonNull) ? null : entry.getValue());
            }
        });
    }
    
    @Override
    public DataResult<MapLike<JsonElement>> getMap(final JsonElement input) {
        if (!(input instanceof JsonObject)) {
            return DataResult.error(() -> "Not a JSON object: " + input);
        }
        final JsonObject object = input.getAsJsonObject();
        return (DataResult<MapLike<JsonElement>>)DataResult.success(new MapLike<JsonElement>() {
            @Nullable
            @Override
            public JsonElement get(final JsonElement key) {
                final JsonElement element = object.get(key.getAsString());
                if (element instanceof JsonNull) {
                    return null;
                }
                return element;
            }
            
            @Nullable
            @Override
            public JsonElement get(final String key) {
                final JsonElement element = object.get(key);
                if (element instanceof JsonNull) {
                    return null;
                }
                return element;
            }
            
            @Override
            public Stream<Pair<JsonElement, JsonElement>> entries() {
                return object.entrySet().stream().map(e -> Pair.of(new JsonPrimitive(e.getKey()), (Object)e.getValue()));
            }
            
            @Override
            public String toString() {
                return "MapLike[" + object;
            }
        });
    }
    
    @Override
    public JsonElement createMap(final Stream<Pair<JsonElement, JsonElement>> map) {
        final JsonObject result = new JsonObject();
        map.forEach(p -> result.add(p.getFirst().getAsString(), p.getSecond()));
        return result;
    }
    
    @Override
    public DataResult<Stream<JsonElement>> getStream(final JsonElement input) {
        if (input instanceof JsonArray) {
            return DataResult.success(StreamSupport.stream(input.getAsJsonArray().spliterator(), false).map(e -> (e instanceof JsonNull) ? null : e));
        }
        return DataResult.error(() -> "Not a json array: " + input);
    }
    
    @Override
    public DataResult<Consumer<Consumer<JsonElement>>> getList(final JsonElement input) {
        if (input instanceof JsonArray) {
            return DataResult.success(c -> {
                input.getAsJsonArray().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final JsonElement element = iterator.next();
                    c.accept((element instanceof JsonNull) ? null : element);
                }
                return;
            });
        }
        return DataResult.error(() -> "Not a json array: " + input);
    }
    
    @Override
    public JsonElement createList(final Stream<JsonElement> input) {
        final JsonArray obj;
        final JsonArray result = obj = new JsonArray();
        Objects.requireNonNull(obj);
        input.forEach(obj::add);
        return result;
    }
    
    @Override
    public JsonElement remove(final JsonElement input, final String key) {
        if (input instanceof JsonObject) {
            final JsonObject result = new JsonObject();
            input.getAsJsonObject().entrySet().stream().filter(entry -> !Objects.equals(entry.getKey(), key)).forEach(entry -> result.add(entry.getKey(), entry.getValue()));
            return result;
        }
        return input;
    }
    
    @Override
    public String toString() {
        return "JSON";
    }
    
    @Override
    public ListBuilder<JsonElement> listBuilder() {
        return new ArrayBuilder();
    }
    
    @Override
    public boolean compressMaps() {
        return this.compressed;
    }
    
    @Override
    public RecordBuilder<JsonElement> mapBuilder() {
        return new JsonRecordBuilder();
    }
    
    static {
        INSTANCE = new JsonOps(false);
        COMPRESSED = new JsonOps(true);
    }
    
    private static final class ArrayBuilder implements ListBuilder<JsonElement>
    {
        private DataResult<JsonArray> builder;
        
        private ArrayBuilder() {
            this.builder = DataResult.success(new JsonArray(), Lifecycle.stable());
        }
        
        @Override
        public DynamicOps<JsonElement> ops() {
            return JsonOps.INSTANCE;
        }
        
        @Override
        public ListBuilder<JsonElement> add(final JsonElement value) {
            this.builder = this.builder.map(b -> {
                b.add(value);
                return b;
            });
            return this;
        }
        
        @Override
        public ListBuilder<JsonElement> add(final DataResult<JsonElement> value) {
            this.builder = this.builder.apply2stable((b, element) -> {
                b.add(element);
                return b;
            }, value);
            return this;
        }
        
        @Override
        public ListBuilder<JsonElement> withErrorsFrom(final DataResult<?> result) {
            this.builder = this.builder.flatMap(r -> result.map(v -> r));
            return this;
        }
        
        @Override
        public ListBuilder<JsonElement> mapError(final UnaryOperator<String> onError) {
            this.builder = this.builder.mapError(onError);
            return this;
        }
        
        @Override
        public DataResult<JsonElement> build(final JsonElement prefix) {
            final DataResult<JsonElement> result = this.builder.flatMap(b -> {
                if (!(prefix instanceof JsonArray) && prefix != this.ops().empty()) {
                    return DataResult.error(() -> "Cannot append a list to not a list: " + prefix, prefix);
                }
                else {
                    final JsonArray array = new JsonArray();
                    if (prefix != this.ops().empty()) {
                        array.addAll(prefix.getAsJsonArray());
                    }
                    array.addAll(b);
                    return (DataResult<JsonElement>)DataResult.success(array, Lifecycle.stable());
                }
            });
            this.builder = DataResult.success(new JsonArray(), Lifecycle.stable());
            return result;
        }
    }
    
    private class JsonRecordBuilder extends RecordBuilder.AbstractStringBuilder<JsonElement, JsonObject>
    {
        protected JsonRecordBuilder() {
            super(JsonOps.this);
        }
        
        @Override
        protected JsonObject initBuilder() {
            return new JsonObject();
        }
        
        @Override
        protected JsonObject append(final String key, final JsonElement value, final JsonObject builder) {
            builder.add(key, value);
            return builder;
        }
        
        @Override
        protected DataResult<JsonElement> build(final JsonObject builder, final JsonElement prefix) {
            if (prefix == null || prefix instanceof JsonNull) {
                return (DataResult<JsonElement>)DataResult.success(builder);
            }
            if (prefix instanceof JsonObject) {
                final JsonObject result = new JsonObject();
                for (final Map.Entry<String, JsonElement> entry : prefix.getAsJsonObject().entrySet()) {
                    result.add(entry.getKey(), entry.getValue());
                }
                for (final Map.Entry<String, JsonElement> entry : builder.entrySet()) {
                    result.add(entry.getKey(), entry.getValue());
                }
                return (DataResult<JsonElement>)DataResult.success(result);
            }
            return DataResult.error(() -> "mergeToMap called with not a map: " + prefix, prefix);
        }
    }
}
