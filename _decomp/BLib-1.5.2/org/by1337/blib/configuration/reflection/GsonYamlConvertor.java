// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.reflection;

import org.by1337.blib.nbt.impl.LongArrNBT;
import org.by1337.blib.nbt.impl.IntArrNBT;
import org.by1337.blib.nbt.impl.ByteArrNBT;
import org.by1337.blib.nbt.impl.ListNBT;
import org.by1337.blib.nbt.impl.ShortNBT;
import org.by1337.blib.nbt.impl.IntNBT;
import org.by1337.blib.nbt.impl.FloatNBT;
import org.by1337.blib.nbt.impl.DoubleNBT;
import org.by1337.blib.nbt.impl.ByteNBT;
import org.by1337.blib.nbt.impl.LongNBT;
import org.by1337.blib.nbt.impl.StringNBT;
import org.by1337.blib.nbt.impl.CompoundTag;
import java.util.List;
import com.google.gson.JsonNull;
import java.util.ArrayList;
import org.bukkit.configuration.file.YamlConfiguration;
import java.util.Iterator;
import org.by1337.blib.configuration.adapter.AdapterRegistry;
import com.google.gson.JsonArray;
import java.util.Collection;
import com.google.gson.JsonPrimitive;
import java.util.Map;
import com.google.gson.JsonObject;
import org.bukkit.configuration.MemorySection;
import org.by1337.blib.configuration.YamlValue;
import org.by1337.blib.nbt.NBT;
import com.google.gson.JsonElement;
import org.by1337.blib.configuration.YamlContext;
import com.google.gson.Gson;

public class GsonYamlConvertor
{
    private static final Gson GSON;
    
    public static <T> T deserializeFromYaml(final Class<T> tClass, final YamlContext context) {
        return deserializeFromYaml(tClass, context, GsonYamlConvertor.GSON);
    }
    
    public static <T> T deserializeFromYaml(final Class<T> tClass, final YamlContext context, final Gson gson) {
        return (T)gson.fromJson(convertYamlToJson(context.getHandle()), (Class)tClass);
    }
    
    public static <T> T deserializeFromGson(final Class<T> tClass, final JsonElement jsonElement) {
        return deserializeFromGson(tClass, jsonElement, GsonYamlConvertor.GSON);
    }
    
    public static <T> T deserializeFromGson(final Class<T> tClass, final JsonElement jsonElement, final Gson gson) {
        return (T)gson.fromJson(jsonElement, (Class)tClass);
    }
    
    public static <T> T deserializeFromNBT(final Class<T> tClass, final NBT nbt, final Gson gson) {
        return deserializeFromGson(tClass, convertNBTToJson(nbt), gson);
    }
    
    public static <T> T deserializeFromNBT(final Class<T> tClass, final NBT nbt) {
        return deserializeFromGson(tClass, convertNBTToJson(nbt));
    }
    
    public static JsonElement convertYamlToJson(final Object o) {
        if (o instanceof final YamlValue yamlValue) {
            return convertYamlToJson(yamlValue.unpack());
        }
        if (o instanceof final MemorySection memorySection) {
            final JsonObject jsonObject = new JsonObject();
            for (final String key : memorySection.getKeys(false)) {
                jsonObject.add(key, convertYamlToJson(memorySection.get(key)));
            }
            return (JsonElement)jsonObject;
        }
        if (o instanceof Map) {
            final Map<?, ?> map = (Map<?, ?>)o;
            final JsonObject jsonObject = new JsonObject();
            for (final Object key2 : map.keySet()) {
                jsonObject.add(String.valueOf(key2), convertYamlToJson(map.get(key2)));
            }
            return (JsonElement)jsonObject;
        }
        if (o instanceof final YamlContext context) {
            return convertYamlToJson(context.getHandle());
        }
        if (o instanceof final Number number) {
            return (JsonElement)new JsonPrimitive(number);
        }
        if (o instanceof final String s) {
            return (JsonElement)new JsonPrimitive(s);
        }
        if (o instanceof final Character c) {
            return (JsonElement)new JsonPrimitive(c);
        }
        if (o instanceof final Boolean b) {
            return (JsonElement)new JsonPrimitive(b);
        }
        if (o instanceof Collection) {
            final Collection<?> list = (Collection<?>)o;
            final JsonArray array = new JsonArray();
            for (final Object object : list) {
                array.add(convertYamlToJson(object));
            }
            return (JsonElement)array;
        }
        if (AdapterRegistry.hasAdapter(o.getClass()) || AdapterRegistry.hasPrimitiveAdapter(o.getClass())) {
            return convertYamlToJson(AdapterRegistry.serialize(o));
        }
        throw new IllegalStateException("Unknown type " + o.getClass().getCanonicalName() + " " + String.valueOf(o));
    }
    
    public static YamlContext serializeToYaml(final Object source) {
        return serializeToYaml(source, GsonYamlConvertor.GSON);
    }
    
    public static YamlContext serializeToYaml(final Object source, final Gson gson) {
        final JsonElement element = gson.toJsonTree(source);
        if (!(element instanceof JsonObject)) {
            throw new IllegalStateException();
        }
        return (YamlContext)convertJsonToYaml(element);
    }
    
    public static YamlContext convertToYamFromJson(final JsonObject jsonObject) {
        return (YamlContext)convertJsonToYaml((JsonElement)jsonObject);
    }
    
    private static Object convertJsonToYaml(final JsonElement o) {
        if (o instanceof final JsonObject jsonObject) {
            final YamlContext context = new YamlContext((MemorySection)new YamlConfiguration());
            for (final Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                context.set(entry.getKey(), convertJsonToYaml(entry.getValue()));
            }
            return context;
        }
        if (o instanceof final JsonArray array) {
            final List<Object> list = new ArrayList<Object>();
            for (final JsonElement element : array) {
                list.add(convertJsonToYaml(element));
            }
            return list;
        }
        if (o instanceof final JsonPrimitive primitive) {
            if (primitive.isNumber()) {
                return primitive.getAsNumber();
            }
            if (primitive.isBoolean()) {
                return primitive.getAsBoolean();
            }
            return primitive.getAsString();
        }
        else {
            if (o instanceof JsonNull) {
                return null;
            }
            throw new IllegalStateException("Unknown type " + String.valueOf(o.getClass()));
        }
    }
    
    public static CompoundTag convertYamlToNBT(final YamlContext section) {
        return convertYamlToNBT(section.getHandle());
    }
    
    public static CompoundTag convertYamlToNBT(final MemorySection section) {
        return (CompoundTag)convertYamlToNBT((Object)section);
    }
    
    private static NBT convertYamlToNBT(final Object o) {
        if (o instanceof final MemorySection memorySection) {
            final CompoundTag compoundTag = new CompoundTag();
            for (final String key : memorySection.getKeys(false)) {
                compoundTag.putTag(key, convertYamlToNBT(memorySection.get(key)));
            }
            return compoundTag;
        }
        if (o instanceof final YamlContext context) {
            return convertYamlToNBT(context.getHandle());
        }
        if (o instanceof final YamlValue yamlValue) {
            return convertYamlToNBT(yamlValue.unpack());
        }
        if (o instanceof final Number n) {
            return convertNumberToNbt(n);
        }
        if (o instanceof final String s) {
            return new StringNBT(s);
        }
        if (o instanceof final Character c) {
            return new StringNBT(String.valueOf(c));
        }
        if (o instanceof final Boolean b) {
            return new StringNBT(String.valueOf(b));
        }
        if (o instanceof List) {
            final List<?> list = (List<?>)o;
            final List<NBT> list2 = new ArrayList<NBT>();
            for (final Object object : list) {
                list2.add(convertYamlToNBT(object));
            }
            return convertNBTList(list2);
        }
        if (AdapterRegistry.hasAdapter(o.getClass()) || AdapterRegistry.hasPrimitiveAdapter(o.getClass())) {
            return convertYamlToNBT(AdapterRegistry.serialize(o));
        }
        throw new IllegalStateException("Unknown type " + String.valueOf(o));
    }
    
    public static CompoundTag convertJsonToNBT(final JsonObject jsonObject) {
        return (CompoundTag)jsonToNBT((JsonElement)jsonObject);
    }
    
    public static JsonObject convertCompoundTagToJson(final CompoundTag compoundTag) {
        return (JsonObject)convertNBTToJson(compoundTag);
    }
    
    public static JsonElement convertNBTToJson(final NBT nbt) {
        if (nbt instanceof final CompoundTag compoundTag) {
            final JsonObject object = new JsonObject();
            for (final Map.Entry<String, NBT> entry : compoundTag.getTags().entrySet()) {
                object.add((String)entry.getKey(), convertNBTToJson(entry.getValue()));
            }
            return (JsonElement)object;
        }
        final Object value = nbt.getAsObject();
        if (value instanceof List) {
            final List<?> list = (List<?>)value;
            final JsonArray array = new JsonArray();
            for (final Object o : list) {
                array.add(convertNBTToJson((NBT)o));
            }
            return (JsonElement)array;
        }
        if (value instanceof final Number n) {
            return (JsonElement)new JsonPrimitive(n);
        }
        if (value instanceof final Object[]arr) {
            final JsonArray array = new JsonArray();
            for (final Object o2 : arr) {
                array.add(convertNBTToJson((NBT)o2));
            }
            return (JsonElement)array;
        }
        if (value instanceof final String s) {
            return (JsonElement)new JsonPrimitive(s);
        }
        throw new IllegalStateException("Unknown type " + String.valueOf(value) + " in " + String.valueOf(nbt.getClass()));
    }
    
    private static NBT jsonToNBT(final JsonElement element) {
        if (element instanceof final JsonPrimitive primitive) {
            if (primitive.isNumber()) {
                return convertNumberToNbt(primitive.getAsNumber());
            }
            return new StringNBT(primitive.getAsString());
        }
        else {
            if (element instanceof final JsonObject object) {
                final CompoundTag compoundTag = new CompoundTag();
                for (final Map.Entry<String, JsonElement> entry : object.entrySet()) {
                    compoundTag.putTag(entry.getKey(), jsonToNBT(entry.getValue()));
                }
                return compoundTag;
            }
            if (element instanceof final JsonArray array) {
                final List<NBT> list = new ArrayList<NBT>();
                for (final JsonElement jsonElement : array) {
                    list.add(jsonToNBT(jsonElement));
                }
                return convertNBTList(list);
            }
            throw new IllegalStateException("Unknown type " + String.valueOf(element));
        }
    }
    
    private static NBT convertNumberToNbt(final Number n) {
        if (n instanceof final Long l) {
            return LongNBT.valueOf(l);
        }
        if (n instanceof final Byte b) {
            return ByteNBT.valueOf(b);
        }
        if (n instanceof final Double d) {
            return new DoubleNBT((double)d);
        }
        if (n instanceof final Float f) {
            return new FloatNBT((float)f);
        }
        if (n instanceof final Integer i) {
            return IntNBT.valueOf(i);
        }
        if (n instanceof final Short j) {
            return ShortNBT.valueOf(j);
        }
        throw new IllegalStateException("Unknown type " + String.valueOf(n.getClass()));
    }
    
    private static NBT convertNBTList(final List<NBT> list) {
        if (list.isEmpty()) {
            return new ListNBT();
        }
        final NBT nbt = list.get(0);
        if (nbt instanceof ByteNBT) {
            final byte[] arr = new byte[list.size()];
            for (int i = 0; i < list.size(); ++i) {
                arr[i] = list.get(i).getValue();
            }
            return new ByteArrNBT(arr);
        }
        if (nbt instanceof IntNBT) {
            final int[] arr2 = new int[list.size()];
            for (int i = 0; i < list.size(); ++i) {
                arr2[i] = list.get(i).getValue();
            }
            return new IntArrNBT(arr2);
        }
        if (nbt instanceof LongNBT) {
            final long[] arr3 = new long[list.size()];
            for (int i = 0; i < list.size(); ++i) {
                arr3[i] = list.get(i).getValue();
            }
            return new LongArrNBT(arr3);
        }
        return new ListNBT(list);
    }
    
    static {
        GSON = new Gson();
    }
}
