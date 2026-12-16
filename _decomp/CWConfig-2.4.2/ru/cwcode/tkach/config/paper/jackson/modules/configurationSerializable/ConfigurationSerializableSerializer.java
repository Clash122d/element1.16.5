// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules.configurationSerializable;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import java.io.IOException;
import java.util.Map;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;
import org.bukkit.configuration.serialization.ConfigurationSerializable;

public class ConfigurationSerializableSerializer<T extends ConfigurationSerializable> extends JsonSerializer<T>
{
    @Override
    public void serialize(final ConfigurationSerializable value, final JsonGenerator gen, final SerializerProvider provider) throws IOException {
        gen.writeObject(this.preprocessMap(value.serialize()));
    }
    
    protected Map<String, Object> preprocessMap(final Map<String, Object> immutableMap) {
        return immutableMap;
    }
    
    @Override
    public void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        final JavaType mapType = visitor.getProvider().getTypeFactory().constructMapType(Map.class, String.class, Object.class);
        visitor.expectMapFormat(mapType);
    }
}
