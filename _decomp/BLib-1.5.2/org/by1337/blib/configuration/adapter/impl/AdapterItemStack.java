// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl;

import org.by1337.blib.BLib;
import org.bukkit.configuration.ConfigurationSection;
import org.by1337.blib.configuration.YamlContext;
import org.bukkit.inventory.ItemStack;
import org.by1337.blib.configuration.adapter.ClassAdapter;

public class AdapterItemStack implements ClassAdapter<ItemStack>
{
    @Override
    public ConfigurationSection serialize(final ItemStack obj, final YamlContext context) {
        context.set("item", BLib.getApi().getItemStackSerialize().serialize(obj));
        return (ConfigurationSection)context.getHandle();
    }
    
    @Override
    public ItemStack deserialize(final YamlContext context) {
        return BLib.getApi().getItemStackSerialize().deserialize(context.getAsString("item"));
    }
}
