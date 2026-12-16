// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules.configurationSerializable;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import java.util.Iterator;
import org.bukkit.configuration.serialization.ConfigurationSerialization;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.TreeNode;
import java.util.Map;
import java.util.HashMap;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonNode;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ObjectMapper;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import org.bukkit.configuration.serialization.ConfigurationSerializable;

public class ConfigurationSerializableDeserializer<T extends ConfigurationSerializable> extends JsonDeserializer<T>
{
    final Class<T> targetClass;
    
    public ConfigurationSerializableDeserializer(final Class<T> targetClass) {
        this.targetClass = targetClass;
    }
    
    @Override
    public T deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final ObjectMapper mapper = (ObjectMapper)p.getCodec();
        final JsonNode node = mapper.readTree(p);
        final Map<String, Object> map = new HashMap<String, Object>();
        final Iterator<Map.Entry<String, JsonNode>> fields = node.fields();
        while (fields.hasNext()) {
            final Map.Entry<String, JsonNode> field = fields.next();
            map.put(field.getKey(), mapper.treeToValue(field.getValue(), Object.class));
        }
        this.preprocessMap(map);
        return this.targetClass.cast(ConfigurationSerialization.deserializeObject((Map)map, (Class)this.targetClass));
    }
    
    protected void preprocessMap(final Map<String, Object> map) {
    }
}
