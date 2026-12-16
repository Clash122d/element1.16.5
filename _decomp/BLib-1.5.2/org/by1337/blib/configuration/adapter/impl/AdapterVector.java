// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl;

import org.bukkit.configuration.ConfigurationSection;
import org.by1337.blib.configuration.YamlContext;
import org.bukkit.util.Vector;
import org.by1337.blib.configuration.adapter.ClassAdapter;

public class AdapterVector implements ClassAdapter<Vector>
{
    @Override
    public ConfigurationSection serialize(final Vector obj, final YamlContext context) {
        context.set("x", obj.getX());
        context.set("y", obj.getY());
        context.set("z", obj.getZ());
        return (ConfigurationSection)context.getHandle();
    }
    
    @Override
    public Vector deserialize(final YamlContext context) {
        return new Vector((double)context.getAsDouble("x"), (double)context.getAsDouble("y"), (double)context.getAsDouble("z"));
    }
}
