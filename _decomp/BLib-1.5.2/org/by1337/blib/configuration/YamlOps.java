// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration;

import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import blib.com.mojang.datafixers.util.Pair;
import java.util.stream.Stream;
import com.google.common.collect.Lists;
import blib.com.mojang.serialization.MapLike;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Collection;
import java.util.function.Function;
import java.util.ArrayList;
import blib.com.mojang.serialization.DataResult;
import java.math.BigDecimal;
import blib.com.mojang.serialization.DynamicOps;

public class YamlOps implements DynamicOps<YamlValue>
{
    public static final YamlOps INSTANCE;
    
    protected YamlOps() {
    }
    
    @Override
    public YamlValue empty() {
        return YamlValue.EMPTY;
    }
    
    @Override
    public <U> U convertTo(final DynamicOps<U> outOps, final YamlValue input) {
        if (input.isMap()) {
            return this.convertMap(outOps, input);
        }
        if (input.isList()) {
            return this.convertList(outOps, input);
        }
        if (input.isEmpty()) {
            return outOps.empty();
        }
        if (input.getValue() instanceof Boolean) {
            return outOps.createBoolean(input.getAsBoolean());
        }
        if (input.getValue() instanceof Number) {
            final BigDecimal value = new BigDecimal(input.getAsString());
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
        return outOps.createString(input.getAsString());
    }
    
    @Override
    public DataResult<Number> getNumberValue(final YamlValue input) {
        final Object value = input.getValue();
        if (value instanceof final Number n) {
            return DataResult.success(n);
        }
        try {
            return (DataResult<Number>)DataResult.success(input.getAsInteger());
        }
        catch (final NumberFormatException e) {
            return DataResult.error(() -> "Not a number: " + String.valueOf(e) + " " + String.valueOf(input));
        }
    }
    
    @Override
    public DataResult<Boolean> getBooleanValue(final YamlValue input) {
        final Object value = input.getValue();
        DataResult<Boolean> dataResult;
        if (value instanceof final Number n) {
            dataResult = DataResult.success(n.byteValue() != 0);
        }
        else {
            dataResult = DataResult.success(input.getAsBoolean());
        }
        return dataResult;
    }
    
    @Override
    public YamlValue createBoolean(final boolean value) {
        return YamlValue.wrap(value);
    }
    
    @Override
    public YamlValue createNumeric(final Number i) {
        return YamlValue.wrap(i);
    }
    
    @Override
    public DataResult<String> getStringValue(final YamlValue input) {
        if (input.isPrimitive()) {
            return DataResult.success(input.getAsString());
        }
        return DataResult.error(() -> "Not a string: " + String.valueOf(input));
    }
    
    @Override
    public YamlValue createString(final String value) {
        return YamlValue.wrap(value);
    }
    
    @Override
    public DataResult<YamlValue> mergeToList(final YamlValue list, final YamlValue value) {
        if (!list.isList() && !list.isEmpty()) {
            return DataResult.error(() -> "mergeToList called with not a list: " + String.valueOf(list), list);
        }
        final List<YamlValue> result = new ArrayList<YamlValue>();
        if (!list.isEmpty()) {
            result.addAll((Collection<? extends YamlValue>)list.getAsList((Function<YamlValue, Object>)Function.identity()));
        }
        result.add(value);
        return DataResult.success(YamlValue.wrap(value));
    }
    
    @Override
    public DataResult<YamlValue> mergeToList(final YamlValue list, final List<YamlValue> values) {
        if (!list.isList() && !list.isEmpty()) {
            return DataResult.error(() -> "mergeToList called with not a list: " + String.valueOf(list), list);
        }
        final List<YamlValue> result = new ArrayList<YamlValue>();
        if (!list.isEmpty()) {
            result.addAll((Collection<? extends YamlValue>)list.getAsList((Function<YamlValue, Object>)Function.identity()));
        }
        result.addAll(values);
        return DataResult.success(YamlValue.wrap(result));
    }
    
    @Override
    public DataResult<YamlValue> mergeToMap(final YamlValue map, final YamlValue key, final YamlValue value) {
        if (!map.isMap() && !map.isEmpty()) {
            return DataResult.error(() -> "mergeToMap called with not a map: " + String.valueOf(map), map);
        }
        if (!key.isPrimitive()) {
            return DataResult.error(() -> "key is not a primitive: " + String.valueOf(key), map);
        }
        final Map<YamlValue, YamlValue> result = new HashMap<YamlValue, YamlValue>();
        if (!map.isEmpty()) {
            result.putAll(map.getAsMap((Function<YamlValue, ? extends YamlValue>)Function.identity(), (Function<YamlValue, ? extends YamlValue>)Function.identity()));
        }
        result.put(key, value);
        return DataResult.success(YamlValue.wrap(result));
    }
    
    @Override
    public DataResult<YamlValue> mergeToMap(final YamlValue map, final MapLike<YamlValue> values) {
        if (!map.isMap() && !map.isEmpty()) {
            return DataResult.error(() -> "mergeToMap called with not a map: " + String.valueOf(map), map);
        }
        final Map<YamlValue, YamlValue> result = new HashMap<YamlValue, YamlValue>();
        if (!map.isEmpty()) {
            result.putAll(map.getAsMap((Function<YamlValue, ? extends YamlValue>)Function.identity(), (Function<YamlValue, ? extends YamlValue>)Function.identity()));
        }
        final List<YamlValue> missed = Lists.newArrayList();
        values.entries().forEach(entry -> {
            final YamlValue key = entry.getFirst();
            if (!key.isPrimitive()) {
                missed.add(key);
                return;
            }
            else {
                result.put(key, entry.getSecond());
                return;
            }
        });
        if (!missed.isEmpty()) {
            return DataResult.error(() -> "some keys are not primitives: " + String.valueOf(missed), YamlValue.wrap(result));
        }
        return DataResult.success(YamlValue.wrap(result));
    }
    
    @Override
    public DataResult<Stream<Pair<YamlValue, YamlValue>>> getMapValues(final YamlValue input) {
        if (!input.isMap()) {
            return DataResult.error(() -> "Not a map: " + String.valueOf(input));
        }
        return DataResult.success(input.entrySet().stream().map(e -> Pair.of((YamlValue)e.getKey(), (YamlValue)(e.getValue().isEmpty() ? null : e.getValue()))));
    }
    
    @Override
    public DataResult<Consumer<BiConsumer<YamlValue, YamlValue>>> getMapEntries(final YamlValue input) {
        if (!input.isMap()) {
            return DataResult.error(() -> "Not a map: " + String.valueOf(input));
        }
        return DataResult.success(c -> {
            input.entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map.Entry<YamlValue, YamlValue> entry = iterator.next();
                c.accept(entry.getKey(), entry.getValue().isEmpty() ? null : entry.getValue());
            }
        });
    }
    
    @Override
    public DataResult<MapLike<YamlValue>> getMap(final YamlValue input) {
        if (!input.isMap()) {
            return DataResult.error(() -> "Not a map: " + String.valueOf(input));
        }
        final Map<YamlValue, YamlValue> map = input.getAsMap(Function.identity(), Function.identity());
        return (DataResult<MapLike<YamlValue>>)DataResult.success(new MapLike<YamlValue>() {
            @Nullable
            @Override
            public YamlValue get(final YamlValue key) {
                final YamlValue v = map.get(key);
                return (v == null || v.isEmpty()) ? null : v;
            }
            
            @Nullable
            @Override
            public YamlValue get(final String key) {
                return this.get(YamlValue.wrap(key));
            }
            
            @Override
            public Stream<Pair<YamlValue, YamlValue>> entries() {
                return map.entrySet().stream().map(e -> Pair.of((Object)e.getKey(), (Object)e.getValue()));
            }
            
            @Override
            public String toString() {
                return "MapLike" + String.valueOf(map);
            }
        });
    }
    
    @Override
    public YamlValue createMap(final Stream<Pair<YamlValue, YamlValue>> map) {
        final Map<YamlValue, YamlValue> result = new HashMap<YamlValue, YamlValue>();
        map.forEach(e -> result.put(e.getFirst(), e.getSecond()));
        return YamlValue.wrap(result);
    }
    
    @Override
    public DataResult<Stream<YamlValue>> getStream(final YamlValue input) {
        if (!input.isList()) {
            return DataResult.error(() -> "Not a list: " + String.valueOf(input));
        }
        return DataResult.success(input.stream());
    }
    
    @Override
    public YamlValue createList(final Stream<YamlValue> input) {
        final ArrayList obj;
        final List<YamlValue> result = obj = new ArrayList();
        Objects.requireNonNull(obj);
        input.forEach(obj::add);
        return YamlValue.wrap(result);
    }
    
    @Override
    public YamlValue remove(final YamlValue input, final String key) {
        if (input.isMap()) {
            final Map<YamlValue, YamlValue> map = input.getAsMap(Function.identity(), Function.identity());
            map.remove(YamlValue.wrap(key));
            return YamlValue.wrap(map);
        }
        return input;
    }
    
    static {
        INSTANCE = new YamlOps();
    }
}
