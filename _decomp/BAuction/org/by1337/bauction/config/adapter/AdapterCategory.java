// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.config.adapter;

import org.by1337.blib.util.NameKey;
import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import org.bukkit.configuration.ConfigurationSection;
import org.by1337.blib.configuration.YamlContext;
import org.by1337.bauction.util.auction.Category;
import org.by1337.blib.configuration.adapter.ClassAdapter;

public class AdapterCategory implements ClassAdapter<Category>
{
    public ConfigurationSection serialize(final Category category, final YamlContext context) {
        context.set("selected-name", (Object)category.selectedName());
        context.set("unselected-name", (Object)category.unselectedName());
        context.set("raw-name", (Object)category.rawName());
        context.set("priority", (Object)category.priority());
        context.set("tags", (Object)category.tags());
        context.set("name", (Object)category.nameKey());
        return (ConfigurationSection)context.getHandle();
    }
    
    public Category deserialize(final YamlContext context) {
        final String selectedName = context.getAsString("selected-name");
        final String unselectedName = context.getAsString("unselected-name");
        final String rawName = context.getAsString("raw-name");
        final int priority = context.getAsInteger("priority");
        final HashSet<String> tags = new HashSet<String>(context.getList("tags", (Class)String.class));
        final NameKey name = context.getAsNameKey("name");
        return new Category(selectedName, unselectedName, rawName, priority, tags, name);
    }
}
