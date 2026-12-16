// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.BasicConfigurationNode;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationOptions;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;

class ConfigurationNodeSerializer implements TypeSerializer<ConfigurationNode>
{
    static final Class<ConfigurationNode> TYPE;
    
    @Override
    public ConfigurationNode deserialize(final Type type, final ConfigurationNode node) {
        return node.copy();
    }
    
    @Override
    public void serialize(final Type type, final ConfigurationNode obj, final ConfigurationNode node) throws SerializationException {
        node.set(obj);
    }
    
    @Override
    public ConfigurationNode emptyValue(final Type specificType, final ConfigurationOptions options) {
        return BasicConfigurationNode.root(options);
    }
    
    static {
        TYPE = ConfigurationNode.class;
    }
}
