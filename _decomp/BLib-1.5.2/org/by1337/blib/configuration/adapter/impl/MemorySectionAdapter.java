// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl;

import org.bukkit.configuration.ConfigurationSection;
import org.by1337.blib.configuration.YamlContext;
import org.bukkit.configuration.MemorySection;
import org.by1337.blib.configuration.adapter.ClassAdapter;

public class MemorySectionAdapter implements ClassAdapter<MemorySection>
{
    @Override
    public ConfigurationSection serialize(final MemorySection obj, final YamlContext ignore) {
        return (ConfigurationSection)obj;
    }
    
    @Override
    public MemorySection deserialize(final YamlContext context) {
        return context.getHandle();
    }
}
