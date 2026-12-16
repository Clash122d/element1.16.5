// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.config.adapter;

import org.by1337.bmenu.menu.requirement.RequirementType;
import org.bukkit.configuration.ConfigurationSection;
import org.by1337.blib.configuration.YamlContext;
import org.by1337.bmenu.menu.requirement.Requirement;
import org.by1337.blib.configuration.adapter.ClassAdapter;

public class AdapterIRequirement implements ClassAdapter<Requirement>
{
    public ConfigurationSection serialize(final Requirement obj, final YamlContext context) {
        throw new IllegalStateException();
    }
    
    public Requirement deserialize(final YamlContext context) {
        final String type = context.getAsString("type");
        final RequirementType requirementType = RequirementType.byName(type);
        if (requirementType == null) {
            throw new IllegalArgumentException("unknown requirement type: " + type);
        }
        return requirementType.fromYaml.apply(context);
    }
}
