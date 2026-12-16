// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.gson.typeadapters;

import java.io.IOException;
import java.util.Iterator;
import com.google.gson.stream.JsonReader;
import java.util.Map;
import org.bukkit.configuration.serialization.ConfigurationSerialization;
import java.util.LinkedHashMap;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.TypeAdapterFactory;

public final class BukkitSerializableAdapterFactory implements TypeAdapterFactory
{
    public static final BukkitSerializableAdapterFactory INSTANCE;
    
    private BukkitSerializableAdapterFactory() {
    }
    
    public <T> TypeAdapter<T> create(final Gson gson, final TypeToken<T> type) {
        final Class<? super T> clazz = type.getRawType();
        if (!ConfigurationSerializable.class.isAssignableFrom(clazz)) {
            return null;
        }
        return (TypeAdapter<T>)new Adapter(gson);
    }
    
    static {
        INSTANCE = new BukkitSerializableAdapterFactory();
    }
    
    private static final class Adapter extends TypeAdapter<ConfigurationSerializable>
    {
        private static final Type RAW_OUTPUT_TYPE;
        private final Gson gson;
        
        private Adapter(final Gson gson) {
            this.gson = gson;
        }
        
        public void write(final JsonWriter out, final ConfigurationSerializable value) {
            if (value == null) {
                this.gson.toJson((Object)null, Adapter.RAW_OUTPUT_TYPE, out);
                return;
            }
            final Map<String, Object> serialized = value.serialize();
            final Map<String, Object> map = new LinkedHashMap<String, Object>(serialized.size() + 1);
            map.put("==", ConfigurationSerialization.getAlias((Class)value.getClass()));
            map.putAll(serialized);
            this.gson.toJson((Object)map, Adapter.RAW_OUTPUT_TYPE, out);
        }
        
        public ConfigurationSerializable read(final JsonReader in) {
            final Map<String, Object> map = (Map<String, Object>)this.gson.fromJson(in, Adapter.RAW_OUTPUT_TYPE);
            if (map == null) {
                return null;
            }
            this.deserializeChildren(map);
            return ConfigurationSerialization.deserializeObject((Map)map);
        }
        
        private void deserializeChildren(final Map<String, Object> map) {
            for (final Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() instanceof Map) {
                    try {
                        final Map<String, Object> value = entry.getValue();
                        this.deserializeChildren(value);
                        if (value.containsKey("==")) {
                            entry.setValue(ConfigurationSerialization.deserializeObject((Map)value));
                        }
                    }
                    catch (final Exception ex) {}
                }
                if (entry.getValue() instanceof Number) {
                    final double doubleVal = entry.getValue().doubleValue();
                    final int intVal = (int)doubleVal;
                    final long longVal = (long)doubleVal;
                    if (intVal == doubleVal) {
                        entry.setValue(intVal);
                    }
                    else if (longVal == doubleVal) {
                        entry.setValue(longVal);
                    }
                    else {
                        entry.setValue(doubleVal);
                    }
                }
            }
        }
        
        static {
            RAW_OUTPUT_TYPE = new TypeToken<Map<String, Object>>() {}.getType();
        }
    }
}
