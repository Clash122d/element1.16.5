// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl;

import org.bukkit.configuration.ConfigurationSection;
import org.by1337.blib.configuration.YamlContext;
import org.by1337.blib.world.Vector2D;
import org.by1337.blib.configuration.adapter.ClassAdapter;

public class AdapterVector2D implements ClassAdapter<Vector2D>
{
    @Override
    public ConfigurationSection serialize(final Vector2D obj, final YamlContext context) {
        context.set("x", obj.getX());
        context.set("z", obj.getZ());
        return (ConfigurationSection)context.getHandle();
    }
    
    @Override
    public Vector2D deserialize(final YamlContext context) {
        return new Vector2D(context.getAsDouble("x"), context.getAsDouble("z"));
    }
}
