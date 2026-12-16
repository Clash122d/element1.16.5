// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.configurate.serialize;

import us.ajg0702.leaderboards.libs.configurate.BasicConfigurationNode;
import us.ajg0702.leaderboards.libs.configurate.ConfigurationOptions;
import java.lang.reflect.Type;
import us.ajg0702.leaderboards.libs.configurate.ConfigurationNode;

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
