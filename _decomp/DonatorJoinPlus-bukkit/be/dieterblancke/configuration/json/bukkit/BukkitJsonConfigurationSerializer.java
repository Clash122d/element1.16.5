// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.json.bukkit;

import org.bukkit.configuration.serialization.ConfigurationSerialization;
import java.util.LinkedHashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonSerializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonSerializer;

public class BukkitJsonConfigurationSerializer implements JsonSerializer<ConfigurationSerializable>
{
    private final Gson gson;
    
    public BukkitJsonConfigurationSerializer() {
        this.gson = new Gson();
    }
    
    public JsonElement serialize(final ConfigurationSerializable serializable, final Type type, final JsonSerializationContext context) {
        return this.gson.toJsonTree((Object)this.createSerializedObjectMap(serializable));
    }
    
    private Map<String, Object> createSerializedObjectMap(final ConfigurationSerializable serializable) {
        final Map<String, Object> map = new LinkedHashMap<String, Object>();
        map.put("==", ConfigurationSerialization.getAlias((Class)serializable.getClass()));
        serializable.serialize().forEach((key, value) -> {
            if (value instanceof ConfigurationSerializable) {
                map.put(key, this.createSerializedObjectMap((ConfigurationSerializable)value));
            }
            else {
                map.put(key, value);
            }
            return;
        });
        return map;
    }
}
