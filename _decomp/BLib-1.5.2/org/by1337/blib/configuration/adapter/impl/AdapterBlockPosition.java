// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl;

import org.bukkit.configuration.ConfigurationSection;
import org.by1337.blib.configuration.YamlContext;
import org.by1337.blib.world.BlockPosition;
import org.by1337.blib.configuration.adapter.ClassAdapter;

public class AdapterBlockPosition implements ClassAdapter<BlockPosition>
{
    @Override
    public ConfigurationSection serialize(final BlockPosition obj, final YamlContext context) {
        context.set("x", obj.getX());
        context.set("y", obj.getY());
        context.set("z", obj.getZ());
        return (ConfigurationSection)context.getHandle();
    }
    
    @Override
    public BlockPosition deserialize(final YamlContext context) {
        return new BlockPosition(context.getAsInteger("x"), context.getAsInteger("y"), context.getAsInteger("z"));
    }
}
