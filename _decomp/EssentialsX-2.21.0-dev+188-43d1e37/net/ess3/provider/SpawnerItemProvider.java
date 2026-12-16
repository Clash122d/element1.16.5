// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.ChatColor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.EntityType;
import java.util.Map;

public interface SpawnerItemProvider extends Provider
{
    public static final Map<EntityType, String> entityToDisplayName = Stream.of(new String[] { "CAVE_SPIDER:Cave Spider", "PIG_ZOMBIE:Zombie Pigman", "ZOMBIFIED_PIGLIN:Zombie Piglin", "MAGMA_CUBE:Magma Cube", "ENDER_DRAGON:Ender Dragon", "MUSHROOM_COW:Mooshroom", "SNOWMAN:Snow Golem", "OCELOT:Ocelot", "IRON_GOLEM:Iron Golem", "WITHER:Wither", "HORSE:Horse" }).filter(s -> {
        try {
            EntityType.valueOf(s);
            return true;
        }
        catch (final IllegalArgumentException e) {
            return false;
        }
    }).collect(Collectors.toMap(s -> EntityType.valueOf(s.split(":")[0]), s -> s.split(":")[1]));
    
    ItemStack setEntityType(final ItemStack is, final EntityType type) throws IllegalArgumentException;
    
    EntityType getEntityType(final ItemStack is) throws IllegalArgumentException;
    
    default ItemStack setDisplayName(final ItemStack is, final EntityType type) {
        final ItemMeta meta = is.getItemMeta();
        String displayName;
        if (SpawnerItemProvider.entityToDisplayName.containsKey(type)) {
            displayName = SpawnerItemProvider.entityToDisplayName.get(type);
        }
        else {
            displayName = type.getName();
        }
        meta.setDisplayName(ChatColor.RESET + displayName + " Spawner");
        is.setItemMeta(meta);
        return is;
    }
}
