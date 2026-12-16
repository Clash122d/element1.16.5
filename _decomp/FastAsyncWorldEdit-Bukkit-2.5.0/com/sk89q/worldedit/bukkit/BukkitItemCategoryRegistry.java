// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.sk89q.worldedit.world.item.ItemType;
import java.util.Set;
import org.bukkit.Material;
import org.bukkit.Tag;
import com.sk89q.worldedit.world.registry.ItemCategoryRegistry;

public class BukkitItemCategoryRegistry implements ItemCategoryRegistry
{
    private Set<ItemType> getFromBukkitTag(final Tag<Material> tag) {
        return (Set)tag.getValues().stream().map(BukkitAdapter::asItemType).collect(Collectors.toSet());
    }
    
    @Override
    public Set<ItemType> getCategorisedByName(final String category) {
        final String[] split = category.split(":");
        final String namespace = (split.length > 1) ? split[0] : "minecraft";
        final String key = (split.length > 1) ? split[1] : category;
        final Tag<Material> tag = (Tag<Material>)Bukkit.getTag("items", new NamespacedKey(namespace, key), (Class)Material.class);
        return this.getFromBukkitTag(tag);
    }
}
