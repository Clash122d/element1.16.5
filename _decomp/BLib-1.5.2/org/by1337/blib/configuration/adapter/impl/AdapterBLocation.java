// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl;

import org.bukkit.configuration.ConfigurationSection;
import org.by1337.blib.configuration.YamlContext;
import org.by1337.blib.world.BLocation;
import org.by1337.blib.configuration.adapter.ClassAdapter;

public class AdapterBLocation implements ClassAdapter<BLocation>
{
    @Override
    public ConfigurationSection serialize(final BLocation obj, final YamlContext context) {
        context.set("world", obj.getWorldName());
        context.set("x", obj.getX());
        context.set("y", obj.getY());
        context.set("z", obj.getZ());
        context.set("yaw", obj.getYaw());
        context.set("pitch", obj.getPitch());
        return (ConfigurationSection)context.getHandle();
    }
    
    @Override
    public BLocation deserialize(final YamlContext context) {
        final String world = context.getAsString("world");
        final double x = context.getAsDouble("x");
        final double y = context.getAsDouble("y");
        final double z = context.getAsDouble("z");
        final float yaw = context.getAsFloat("yaw");
        final float pitch = context.getAsFloat("pitch");
        return new BLocation(x, y, z, yaw, pitch, world);
    }
}
