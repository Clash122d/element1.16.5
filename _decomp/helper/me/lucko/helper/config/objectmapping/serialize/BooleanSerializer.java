// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.config.Types;
import me.lucko.helper.config.objectmapping.InvalidTypeException;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;

class BooleanSerializer implements TypeSerializer<Boolean>
{
    @Override
    public Boolean deserialize(final TypeToken<?> type, final ConfigurationNode value) throws InvalidTypeException {
        return value.getBoolean();
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final Boolean obj, final ConfigurationNode value) {
        value.setValue(Types.asBoolean(obj));
    }
}
