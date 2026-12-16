// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import java.util.HashSet;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Set;
import org.bukkit.Material;
import org.bukkit.Tag;
import com.sk89q.worldedit.world.registry.BlockCategoryRegistry;

public class BukkitBlockCategoryRegistry implements BlockCategoryRegistry
{
    private Set<BlockType> getFromBukkitTag(final Tag<Material> tag) {
        return (Set)tag.getValues().stream().map(BukkitAdapter::asBlockType).collect(Collectors.toSet());
    }
    
    @Override
    public Set<BlockType> getCategorisedByName(final String category) {
        final String[] split = category.split(":");
        final String namespace = (split.length > 1) ? split[0] : "minecraft";
        final String key = (split.length > 1) ? split[1] : category;
        final Tag<Material> tag = (Tag<Material>)Bukkit.getTag("blocks", new NamespacedKey(namespace, key), (Class)Material.class);
        if (tag == null) {
            return new HashSet<BlockType>();
        }
        return this.getFromBukkitTag(tag);
    }
}
