// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl;

import org.bukkit.configuration.ConfigurationSection;
import org.by1337.blib.configuration.YamlContext;
import org.by1337.blib.configuration.adapter.ClassAdapter;

public class YamlContextAdapter implements ClassAdapter<YamlContext>
{
    @Override
    public ConfigurationSection serialize(final YamlContext obj, final YamlContext ignore) {
        return (ConfigurationSection)obj.getHandle();
    }
    
    @Override
    public YamlContext deserialize(final YamlContext context) {
        return context;
    }
}
