// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;

final class ConfigurateDataComponentValueTypeSerializer implements TypeSerializer<ConfigurateDataComponentValue>
{
    static final TypeSerializer<ConfigurateDataComponentValue> INSTANCE;
    
    private ConfigurateDataComponentValueTypeSerializer() {
    }
    
    @Override
    public ConfigurateDataComponentValue deserialize(final Type type, final ConfigurationNode node) throws SerializationException {
        return ConfigurateDataComponentValue.capturingDataComponentValue(node);
    }
    
    @Override
    public void serialize(final Type type, final ConfigurateDataComponentValue obj, final ConfigurationNode node) throws SerializationException {
        if (obj == null) {
            node.set(null);
            return;
        }
        obj.applyTo(node);
    }
    
    static {
        INSTANCE = new ConfigurateDataComponentValueTypeSerializer();
    }
}
