// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.config.adapter;

import org.by1337.blib.util.NameKey;
import org.bukkit.configuration.ConfigurationSection;
import org.by1337.blib.configuration.YamlContext;
import org.by1337.bauction.util.auction.Sorting;
import org.by1337.blib.configuration.adapter.ClassAdapter;

public class AdapterSortingType implements ClassAdapter<Sorting>
{
    public ConfigurationSection serialize(final Sorting sorting, final YamlContext yamlContext) {
        yamlContext.set("type", (Object)sorting.type());
        yamlContext.set("value", (Object)sorting.value());
        yamlContext.set("selected-name", (Object)sorting.selectedName());
        yamlContext.set("unselected-name", (Object)sorting.unselectedName());
        yamlContext.set("priority", (Object)sorting.priority());
        yamlContext.set("name", (Object)sorting.nameKey());
        return (ConfigurationSection)yamlContext.getHandle();
    }
    
    public Sorting deserialize(final YamlContext context) {
        final Sorting.SortingType type = (Sorting.SortingType)context.getAs("type", (Class)Sorting.SortingType.class);
        final String value = context.getAsString("value");
        final String unselectedName = context.getAsString("unselected-name");
        final String selectedName = context.getAsString("selected-name");
        final int priority = context.getAsInteger("priority");
        final NameKey name = context.getAsNameKey("name");
        return new Sorting(type, value, selectedName, unselectedName, priority, name);
    }
}
