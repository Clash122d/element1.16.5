// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.gson;

import java.util.stream.Stream;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.BiConsumer;
import java.util.stream.Collector;
import java.util.function.Function;
import com.google.gson.JsonNull;
import com.google.gson.JsonPrimitive;
import javax.annotation.Nullable;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import java.util.Objects;
import com.google.gson.JsonObject;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public final class JsonBuilder
{
    public static JsonObjectBuilder object(final JsonObject object, final boolean copy) {
        Objects.requireNonNull(object, "object");
        if (copy) {
            return object().addAll(object, true);
        }
        return new JsonObjectBuilderImpl(object);
    }
    
    public static JsonObjectBuilder object(final JsonObject object) {
        Objects.requireNonNull(object, "object");
        return object(object, false);
    }
    
    public static JsonObjectBuilder object() {
        return object(new JsonObject());
    }
    
    public static JsonArrayBuilder array(final JsonArray array, final boolean copy) {
        Objects.requireNonNull(array, "array");
        if (copy) {
            return array().addAll((Iterable<JsonElement>)array, true);
        }
        return new JsonArrayBuilderImpl(array);
    }
    
    public static JsonArrayBuilder array(final JsonArray array) {
        Objects.requireNonNull(array, "array");
        return array(array, false);
    }
    
    public static JsonArrayBuilder array() {
        return array(new JsonArray());
    }
    
    public static JsonElement primitive(@Nullable final String value) {
        return (JsonElement)((value == null) ? nullValue() : new JsonPrimitive(value));
    }
    
    public static JsonElement primitive(@Nullable final Number value) {
        return (JsonElement)((value == null) ? nullValue() : new JsonPrimitive(value));
    }
    
    public static JsonElement primitive(@Nullable final Boolean value) {
        return (JsonElement)((value == null) ? nullValue() : new JsonPrimitive(value));
    }
    
    public static JsonElement primitive(@Nullable final Character value) {
        return (JsonElement)((value == null) ? nullValue() : new JsonPrimitive(value));
    }
    
    public static JsonNull nullValue() {
        return JsonNull.INSTANCE;
    }
    
    public static JsonPrimitive primitiveNonNull(final String value) {
        Objects.requireNonNull(value, "value");
        return new JsonPrimitive(value);
    }
    
    public static JsonPrimitive primitiveNonNull(final Number value) {
        Objects.requireNonNull(value, "value");
        return new JsonPrimitive(value);
    }
    
    public static JsonPrimitive primitiveNonNull(final Boolean value) {
        Objects.requireNonNull(value, "value");
        return new JsonPrimitive(value);
    }
    
    public static JsonPrimitive primitiveNonNull(final Character value) {
        Objects.requireNonNull(value, "value");
        return new JsonPrimitive(value);
    }
    
    public static <T> Collector<T, JsonObjectBuilder, JsonObject> collectToObject(final Function<? super T, String> keyMapper, final Function<? super T, JsonElement> valueMapper) {
        return Collector.of(JsonBuilder::object, (r, t) -> r.add(keyMapper.apply(t), valueMapper.apply(t)), (l, r) -> l.addAll(r.build()), JsonObjectBuilder::build, new Collector.Characteristics[0]);
    }
    
    public static <T> Collector<T, JsonArrayBuilder, JsonArray> collectToArray(final Function<? super T, JsonElement> valueMapper) {
        return Collector.of(JsonBuilder::array, (r, t) -> r.add(valueMapper.apply(t)), (l, r) -> l.addAll((Iterable<JsonElement>)r.build()), JsonArrayBuilder::build, new Collector.Characteristics[0]);
    }
    
    public static Collector<JsonElement, JsonArrayBuilder, JsonArray> collectToArray() {
        return Collector.of(JsonBuilder::array, JsonArrayBuilder::add, (l, r) -> l.addAll((Iterable<JsonElement>)r.build()), JsonArrayBuilder::build, new Collector.Characteristics[0]);
    }
    
    public static Collector<GsonSerializable, JsonArrayBuilder, JsonArray> collectSerializablesToArray() {
        return Collector.of(JsonBuilder::array, JsonArrayBuilder::add, (l, r) -> l.addAll((Iterable<JsonElement>)r.build()), JsonArrayBuilder::build, new Collector.Characteristics[0]);
    }
    
    private JsonBuilder() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    public interface JsonObjectBuilder extends BiConsumer<String, JsonElement>, Consumer<Map.Entry<String, JsonElement>>
    {
        default void accept(final Map.Entry<String, JsonElement> entry) {
            Objects.requireNonNull(entry, "entry");
            this.add(entry.getKey(), entry.getValue());
        }
        
        default void accept(final String property, final JsonElement value) {
            this.add(property, value);
        }
        
        JsonObjectBuilder add(final String p0, @Nullable final JsonElement p1, final boolean p2);
        
        default JsonObjectBuilder add(final String property, @Nullable final JsonElement value) {
            return this.add(property, value, false);
        }
        
        default JsonObjectBuilder add(final String property, @Nullable final GsonSerializable serializable) {
            return (serializable == null) ? this.add(property, (JsonElement)JsonBuilder.nullValue()) : this.add(property, serializable.serialize());
        }
        
        default JsonObjectBuilder add(final String property, @Nullable final String value) {
            return this.add(property, JsonBuilder.primitive(value));
        }
        
        default JsonObjectBuilder add(final String property, @Nullable final Number value) {
            return this.add(property, JsonBuilder.primitive(value));
        }
        
        default JsonObjectBuilder add(final String property, @Nullable final Boolean value) {
            return this.add(property, JsonBuilder.primitive(value));
        }
        
        default JsonObjectBuilder add(final String property, @Nullable final Character value) {
            return this.add(property, JsonBuilder.primitive(value));
        }
        
        JsonObjectBuilder addIfAbsent(final String p0, @Nullable final JsonElement p1, final boolean p2);
        
        default JsonObjectBuilder addIfAbsent(final String property, @Nullable final JsonElement value) {
            return this.addIfAbsent(property, value, false);
        }
        
        default JsonObjectBuilder addIfAbsent(final String property, @Nullable final GsonSerializable serializable) {
            return (serializable == null) ? this.addIfAbsent(property, (JsonElement)JsonBuilder.nullValue()) : this.addIfAbsent(property, serializable.serialize());
        }
        
        default JsonObjectBuilder addIfAbsent(final String property, @Nullable final String value) {
            return this.addIfAbsent(property, JsonBuilder.primitive(value));
        }
        
        default JsonObjectBuilder addIfAbsent(final String property, @Nullable final Number value) {
            return this.addIfAbsent(property, JsonBuilder.primitive(value));
        }
        
        default JsonObjectBuilder addIfAbsent(final String property, @Nullable final Boolean value) {
            return this.addIfAbsent(property, JsonBuilder.primitive(value));
        }
        
        default JsonObjectBuilder addIfAbsent(final String property, @Nullable final Character value) {
            return this.addIfAbsent(property, JsonBuilder.primitive(value));
        }
        
        default <T extends JsonElement> JsonObjectBuilder addAll(final Iterable<Map.Entry<String, T>> iterable, final boolean deepCopy) {
            Objects.requireNonNull(iterable, "iterable");
            for (final Map.Entry<String, T> e : iterable) {
                if (e != null) {
                    if (e.getKey() == null) {
                        continue;
                    }
                    this.add(e.getKey(), e.getValue(), deepCopy);
                }
            }
            return this;
        }
        
        default <T extends JsonElement> JsonObjectBuilder addAll(final Iterable<Map.Entry<String, T>> iterable) {
            return this.addAll(iterable, false);
        }
        
        default <T extends JsonElement> JsonObjectBuilder addAll(final Stream<Map.Entry<String, T>> stream, final boolean deepCopy) {
            Objects.requireNonNull(stream, "stream");
            stream.forEach(e -> {
                if (e == null || e.getKey() == null) {
                    return;
                }
                else {
                    this.add(e.getKey(), e.getValue(), deepCopy);
                    return;
                }
            });
            return this;
        }
        
        default <T extends JsonElement> JsonObjectBuilder addAll(final Stream<Map.Entry<String, T>> stream) {
            return this.addAll(stream, false);
        }
        
        default JsonObjectBuilder addAll(final JsonObject object, final boolean deepCopy) {
            Objects.requireNonNull(object, "object");
            return this.addAll((Iterable<Map.Entry<String, JsonElement>>)object.entrySet(), deepCopy);
        }
        
        default JsonObjectBuilder addAll(final JsonObject object) {
            return this.addAll(object, false);
        }
        
        default <T extends GsonSerializable> JsonObjectBuilder addAllSerializables(final Iterable<Map.Entry<String, T>> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final Map.Entry<String, T> e : iterable) {
                if (e != null) {
                    if (e.getKey() == null) {
                        continue;
                    }
                    this.add(e.getKey(), e.getValue());
                }
            }
            return this;
        }
        
        default JsonObjectBuilder addAllStrings(final Iterable<Map.Entry<String, String>> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final Map.Entry<String, String> e : iterable) {
                if (e != null) {
                    if (e.getKey() == null) {
                        continue;
                    }
                    this.add(e.getKey(), e.getValue());
                }
            }
            return this;
        }
        
        default <T extends Number> JsonObjectBuilder addAllNumbers(final Iterable<Map.Entry<String, T>> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final Map.Entry<String, T> e : iterable) {
                if (e != null) {
                    if (e.getKey() == null) {
                        continue;
                    }
                    this.add(e.getKey(), e.getValue());
                }
            }
            return this;
        }
        
        default JsonObjectBuilder addAllBooleans(final Iterable<Map.Entry<String, Boolean>> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final Map.Entry<String, Boolean> e : iterable) {
                if (e != null) {
                    if (e.getKey() == null) {
                        continue;
                    }
                    this.add(e.getKey(), e.getValue());
                }
            }
            return this;
        }
        
        default JsonObjectBuilder addAllCharacters(final Iterable<Map.Entry<String, Character>> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final Map.Entry<String, Character> e : iterable) {
                if (e != null) {
                    if (e.getKey() == null) {
                        continue;
                    }
                    this.add(e.getKey(), e.getValue());
                }
            }
            return this;
        }
        
        default <T extends JsonElement> JsonObjectBuilder addAllIfAbsent(final Iterable<Map.Entry<String, T>> iterable, final boolean deepCopy) {
            Objects.requireNonNull(iterable, "iterable");
            for (final Map.Entry<String, T> e : iterable) {
                if (e != null) {
                    if (e.getKey() == null) {
                        continue;
                    }
                    this.addIfAbsent(e.getKey(), e.getValue(), deepCopy);
                }
            }
            return this;
        }
        
        default <T extends JsonElement> JsonObjectBuilder addAllIfAbsent(final Iterable<Map.Entry<String, T>> iterable) {
            return this.addAllIfAbsent(iterable, false);
        }
        
        default <T extends JsonElement> JsonObjectBuilder addAllIfAbsent(final Stream<Map.Entry<String, T>> stream, final boolean deepCopy) {
            Objects.requireNonNull(stream, "stream");
            stream.forEach(e -> {
                if (e == null || e.getKey() == null) {
                    return;
                }
                else {
                    this.addIfAbsent(e.getKey(), e.getValue(), deepCopy);
                    return;
                }
            });
            return this;
        }
        
        default <T extends JsonElement> JsonObjectBuilder addAllIfAbsent(final Stream<Map.Entry<String, T>> stream) {
            return this.addAllIfAbsent(stream, false);
        }
        
        default JsonObjectBuilder addAllIfAbsent(final JsonObject object, final boolean deepCopy) {
            Objects.requireNonNull(object, "object");
            return this.addAllIfAbsent((Iterable<Map.Entry<String, JsonElement>>)object.entrySet(), deepCopy);
        }
        
        default JsonObjectBuilder addAllIfAbsent(final JsonObject object) {
            return this.addAllIfAbsent(object, false);
        }
        
        default <T extends GsonSerializable> JsonObjectBuilder addAllSerializablesIfAbsent(final Iterable<Map.Entry<String, T>> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final Map.Entry<String, T> e : iterable) {
                if (e != null) {
                    if (e.getKey() == null) {
                        continue;
                    }
                    this.addIfAbsent(e.getKey(), e.getValue());
                }
            }
            return this;
        }
        
        default JsonObjectBuilder addAllStringsIfAbsent(final Iterable<Map.Entry<String, String>> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final Map.Entry<String, String> e : iterable) {
                if (e != null) {
                    if (e.getKey() == null) {
                        continue;
                    }
                    this.addIfAbsent(e.getKey(), e.getValue());
                }
            }
            return this;
        }
        
        default <T extends Number> JsonObjectBuilder addAllNumbersIfAbsent(final Iterable<Map.Entry<String, T>> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final Map.Entry<String, T> e : iterable) {
                if (e != null) {
                    if (e.getKey() == null) {
                        continue;
                    }
                    this.addIfAbsent(e.getKey(), e.getValue());
                }
            }
            return this;
        }
        
        default JsonObjectBuilder addAllBooleansIfAbsent(final Iterable<Map.Entry<String, Boolean>> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final Map.Entry<String, Boolean> e : iterable) {
                if (e != null) {
                    if (e.getKey() == null) {
                        continue;
                    }
                    this.addIfAbsent(e.getKey(), e.getValue());
                }
            }
            return this;
        }
        
        default JsonObjectBuilder addAllCharactersIfAbsent(final Iterable<Map.Entry<String, Character>> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final Map.Entry<String, Character> e : iterable) {
                if (e != null) {
                    if (e.getKey() == null) {
                        continue;
                    }
                    this.addIfAbsent(e.getKey(), e.getValue());
                }
            }
            return this;
        }
        
        JsonObject build();
    }
    
    public interface JsonArrayBuilder extends Consumer<JsonElement>
    {
        default void accept(final JsonElement value) {
            this.add(value);
        }
        
        JsonArrayBuilder add(@Nullable final JsonElement p0, final boolean p1);
        
        default JsonArrayBuilder add(@Nullable final JsonElement value) {
            return this.add(value, false);
        }
        
        default JsonArrayBuilder add(@Nullable final GsonSerializable serializable) {
            return (serializable == null) ? this.add((JsonElement)JsonBuilder.nullValue()) : this.add(serializable.serialize());
        }
        
        default JsonArrayBuilder add(@Nullable final String value) {
            return this.add(JsonBuilder.primitive(value));
        }
        
        default JsonArrayBuilder add(@Nullable final Number value) {
            return this.add(JsonBuilder.primitive(value));
        }
        
        default JsonArrayBuilder add(@Nullable final Boolean value) {
            return this.add(JsonBuilder.primitive(value));
        }
        
        default JsonArrayBuilder add(@Nullable final Character value) {
            return this.add(JsonBuilder.primitive(value));
        }
        
        default <T extends JsonElement> JsonArrayBuilder addAll(final Iterable<T> iterable, final boolean copy) {
            Objects.requireNonNull(iterable, "iterable");
            for (final T e : iterable) {
                this.add(e, copy);
            }
            return this;
        }
        
        default <T extends JsonElement> JsonArrayBuilder addAll(final Iterable<T> iterable) {
            return this.addAll(iterable, false);
        }
        
        default <T extends JsonElement> JsonArrayBuilder addAll(final Stream<T> stream, final boolean copy) {
            Objects.requireNonNull(stream, "iterable");
            stream.forEach(e -> this.add(e, copy));
            return this;
        }
        
        default <T extends JsonElement> JsonArrayBuilder addAll(final Stream<T> stream) {
            return this.addAll(stream, false);
        }
        
        default <T extends GsonSerializable> JsonArrayBuilder addSerializables(final Iterable<T> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final T e : iterable) {
                this.add(e);
            }
            return this;
        }
        
        default JsonArrayBuilder addStrings(final Iterable<String> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final String e : iterable) {
                this.add(e);
            }
            return this;
        }
        
        default <T extends Number> JsonArrayBuilder addNumbers(final Iterable<T> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final T e : iterable) {
                this.add(e);
            }
            return this;
        }
        
        default JsonArrayBuilder addBooleans(final Iterable<Boolean> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final Boolean e : iterable) {
                this.add(e);
            }
            return this;
        }
        
        default JsonArrayBuilder addCharacters(final Iterable<Character> iterable) {
            Objects.requireNonNull(iterable, "iterable");
            for (final Character e : iterable) {
                this.add(e);
            }
            return this;
        }
        
        JsonArray build();
    }
    
    private static final class JsonObjectBuilderImpl implements JsonObjectBuilder
    {
        private final JsonObject handle;
        
        private JsonObjectBuilderImpl(final JsonObject handle) {
            this.handle = handle;
        }
        
        @Override
        public JsonObjectBuilder add(final String property, @Nullable JsonElement value, final boolean copy) {
            Objects.requireNonNull(property, "property");
            if (value == null) {
                value = (JsonElement)JsonBuilder.nullValue();
            }
            if (copy && value.isJsonObject()) {
                this.handle.add(property, (JsonElement)JsonBuilder.object(value.getAsJsonObject(), true).build());
            }
            else if (copy && value.isJsonArray()) {
                this.handle.add(property, (JsonElement)JsonBuilder.array(value.getAsJsonArray(), true).build());
            }
            else {
                this.handle.add(property, value);
            }
            return this;
        }
        
        @Override
        public JsonObjectBuilder addIfAbsent(final String property, @Nullable final JsonElement value, final boolean copy) {
            Objects.requireNonNull(property, "property");
            if (this.handle.has(property)) {
                return this;
            }
            return this.add(property, value, copy);
        }
        
        @Override
        public JsonObject build() {
            return this.handle;
        }
    }
    
    private static final class JsonArrayBuilderImpl implements JsonArrayBuilder
    {
        private final JsonArray handle;
        
        private JsonArrayBuilderImpl(final JsonArray handle) {
            this.handle = handle;
        }
        
        @Override
        public JsonArrayBuilder add(@Nullable JsonElement value, final boolean copy) {
            if (value == null) {
                value = (JsonElement)JsonBuilder.nullValue();
            }
            if (copy && value.isJsonObject()) {
                this.handle.add((JsonElement)JsonBuilder.object(value.getAsJsonObject(), true).build());
            }
            else if (copy && value.isJsonArray()) {
                this.handle.add((JsonElement)JsonBuilder.array(value.getAsJsonArray(), true).build());
            }
            else {
                this.handle.add(value);
            }
            return this;
        }
        
        @Override
        public JsonArray build() {
            return this.handle;
        }
    }
}
