// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;
import java.util.UUID;

class UUIDSerializer implements TypeSerializer<UUID>
{
    @Override
    public UUID deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
        try {
            return UUID.fromString(value.getString());
        }
        catch (final IllegalArgumentException ex) {
            throw new ObjectMappingException("Value not a UUID", ex);
        }
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final UUID obj, final ConfigurationNode value) throws ObjectMappingException {
        value.setValue(obj.toString());
    }
}
