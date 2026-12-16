// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;

public interface TypeSerializer<T>
{
    T deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException;
    
    void serialize(final TypeToken<?> type, final T obj, final ConfigurationNode value) throws ObjectMappingException;
}
