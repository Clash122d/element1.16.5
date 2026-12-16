// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import me.lucko.helper.config.objectmapping.ObjectMappingException;
import com.google.common.reflect.TypeToken;
import me.lucko.helper.config.ConfigurationNode;

class ConfigurationNodeSerializer implements TypeSerializer<ConfigurationNode>
{
    static final TypeToken<ConfigurationNode> TYPE;
    
    @Override
    public ConfigurationNode deserialize(final TypeToken<?> type, final ConfigurationNode node) throws ObjectMappingException {
        return node.copy();
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final ConfigurationNode obj, final ConfigurationNode node) throws ObjectMappingException {
        node.setValue(obj);
    }
    
    static {
        TYPE = TypeToken.of((Class)ConfigurationNode.class);
    }
}
