// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import org.bukkit.Material;
import java.util.ArrayList;
import java.util.Collection;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.world.registry.BundledItemRegistry;

class BukkitItemRegistry extends BundledItemRegistry
{
    @Override
    public Component getRichName(final ItemType itemType) {
        if (WorldEditPlugin.getInstance().getBukkitImplAdapter() != null) {
            return WorldEditPlugin.getInstance().getBukkitImplAdapter().getRichItemName(itemType);
        }
        return super.getRichName(itemType);
    }
    
    @Override
    public Component getRichName(final BaseItemStack itemStack) {
        if (WorldEditPlugin.getInstance().getBukkitImplAdapter() != null) {
            return WorldEditPlugin.getInstance().getBukkitImplAdapter().getRichItemName(itemStack);
        }
        return super.getRichName(itemStack);
    }
    
    @Override
    public Collection<String> values() {
        final ArrayList<String> values = new ArrayList<String>();
        for (final Material m : Material.values()) {
            if (!m.isLegacy() && (m.isBlock() || m.isItem())) {
                final String id = m.getKey().toString();
                values.add(id);
            }
        }
        return values;
    }
}
