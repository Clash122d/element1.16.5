// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.config.serializers;

import com.earth2me.essentials.libs.configurate.serialize.SerializationException;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import java.lang.reflect.Type;
import com.earth2me.essentials.config.entities.LazyLocation;
import com.earth2me.essentials.libs.configurate.serialize.TypeSerializer;

public class LocationTypeSerializer implements TypeSerializer<LazyLocation>
{
    @Override
    public LazyLocation deserialize(final Type type, final ConfigurationNode node) throws SerializationException {
        final String worldValue = node.node("world").getString();
        if (worldValue == null || worldValue.isEmpty()) {
            throw new SerializationException("No world value present!");
        }
        return new LazyLocation(worldValue, node.node("world-name").getString(""), node.node("x").getDouble(), node.node("y").getDouble(), node.node("z").getDouble(), node.node("yaw").getFloat(), node.node("pitch").getFloat());
    }
    
    @Override
    public void serialize(final Type type, final LazyLocation value, final ConfigurationNode node) throws SerializationException {
        if (value == null || value.world() == null) {
            node.raw(null);
            return;
        }
        node.node("world").set(String.class, value.world());
        node.node("world-name").set(String.class, value.worldName());
        node.node("x").set(Double.class, value.x());
        node.node("y").set(Double.class, value.y());
        node.node("z").set(Double.class, value.z());
        node.node("yaw").set(Float.class, value.yaw());
        node.node("pitch").set(Float.class, value.pitch());
    }
}
