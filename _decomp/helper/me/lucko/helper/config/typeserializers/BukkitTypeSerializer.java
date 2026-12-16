// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.typeserializers;

import java.util.Iterator;
import java.util.LinkedHashMap;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import org.bukkit.configuration.serialization.ConfigurationSerialization;
import me.lucko.helper.config.ConfigurationNode;
import java.util.Map;
import com.google.common.reflect.TypeToken;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import me.lucko.helper.config.objectmapping.serialize.TypeSerializer;

public final class BukkitTypeSerializer implements TypeSerializer<ConfigurationSerializable>
{
    private static final TypeToken<Map<String, Object>> TYPE;
    public static final BukkitTypeSerializer INSTANCE;
    
    private BukkitTypeSerializer() {
    }
    
    @Override
    public ConfigurationSerializable deserialize(final TypeToken<?> type, final ConfigurationNode from) throws ObjectMappingException {
        final Map<String, Object> map = from.getValue(BukkitTypeSerializer.TYPE);
        deserializeChildren(map);
        return ConfigurationSerialization.deserializeObject((Map)map);
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final ConfigurationSerializable from, final ConfigurationNode to) {
        final Map<String, Object> serialized = from.serialize();
        final Map<String, Object> map = new LinkedHashMap<String, Object>(serialized.size() + 1);
        map.put("==", ConfigurationSerialization.getAlias((Class)from.getClass()));
        map.putAll(serialized);
        to.setValue(map);
    }
    
    private static void deserializeChildren(final Map<String, Object> map) {
        for (final Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() instanceof Map) {
                try {
                    final Map<String, Object> value = entry.getValue();
                    deserializeChildren(value);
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
        TYPE = new TypeToken<Map<String, Object>>() {};
        INSTANCE = new BukkitTypeSerializer();
    }
}
