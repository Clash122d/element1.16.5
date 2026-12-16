// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.config.objectmapping.InvalidTypeException;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;

class StringSerializer implements TypeSerializer<String>
{
    @Override
    public String deserialize(final TypeToken<?> type, final ConfigurationNode value) throws InvalidTypeException {
        return value.getString();
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final String obj, final ConfigurationNode value) {
        value.setValue(obj);
    }
}
