// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.config.adapter;

import org.by1337.blib.util.NameKey;
import org.by1337.bauction.util.common.NumberUtil;
import org.bukkit.configuration.ConfigurationSection;
import org.by1337.blib.configuration.YamlContext;
import org.by1337.bauction.boost.Boost;
import org.by1337.blib.configuration.adapter.ClassAdapter;

public class AdapterBoost implements ClassAdapter<Boost>
{
    public ConfigurationSection serialize(final Boost boost, final YamlContext yamlContext) {
        yamlContext.set("name", (Object)boost.getId());
        yamlContext.set("permission", (Object)boost.getPermission());
        yamlContext.set("external-slots", (Object)boost.getExternalSlots());
        yamlContext.set("external-sell-time", (Object)boost.getExternalSellTime());
        return (ConfigurationSection)yamlContext.getHandle();
    }
    
    public Boost deserialize(final YamlContext yamlContext) {
        final NameKey id = yamlContext.getAsNameKey("name");
        final String permission = yamlContext.getAsString("permission");
        final int externalSlots = yamlContext.getAsInteger("external-slots");
        final long externalSellTime = NumberUtil.getTime(yamlContext.getAsString("external-sell-time"));
        return new Boost(id, permission, externalSlots, externalSellTime);
    }
}
