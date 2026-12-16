// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.hooks;

import io.th0rgal.oraxen.items.ItemBuilder;
import io.th0rgal.oraxen.api.OraxenItems;
import org.bukkit.Material;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.inventory.ItemStack;
import java.util.Map;
import com.extendedclip.deluxemenus.cache.SimpleCache;

public class OraxenHook implements ItemHook, SimpleCache
{
    private final Map<String, ItemStack> cache;
    
    public OraxenHook() {
        this.cache = new ConcurrentHashMap<String, ItemStack>();
    }
    
    @Override
    public ItemStack getItem(@NotNull final String... arguments) {
        if (arguments.length == 0) {
            return new ItemStack(Material.STONE);
        }
        final ItemStack item = this.cache.computeIfAbsent(arguments[0], id -> {
            final ItemBuilder builder = OraxenItems.getItemById(id);
            return (builder == null) ? null : builder.build().clone();
        });
        return (item == null) ? new ItemStack(Material.STONE) : item.clone();
    }
    
    @Override
    public void clearCache() {
        this.cache.clear();
    }
}
