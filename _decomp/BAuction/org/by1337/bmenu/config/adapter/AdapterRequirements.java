// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.config.adapter;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import org.by1337.bmenu.menu.requirement.Requirement;
import org.bukkit.configuration.ConfigurationSection;
import org.by1337.blib.configuration.YamlContext;
import org.by1337.bmenu.menu.requirement.Requirements;
import org.by1337.blib.configuration.adapter.ClassAdapter;

public class AdapterRequirements implements ClassAdapter<Requirements>
{
    public ConfigurationSection serialize(final Requirements obj, final YamlContext context) {
        throw new IllegalStateException();
    }
    
    public Requirements deserialize(final YamlContext context) {
        final List<Requirement> requirementList = context.getMap("requirements", (Class)Requirement.class, (Map)new HashMap()).values().stream().toList();
        final List<String> denyCommands = Collections.unmodifiableList((List<? extends String>)context.getList("deny_commands", (Class)String.class, (List)new ArrayList()));
        return new Requirements(requirementList, denyCommands);
    }
}
