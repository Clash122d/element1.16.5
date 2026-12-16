// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.hooks;

import dev.lone.itemsadder.api.CustomStack;
import org.bukkit.Material;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.inventory.ItemStack;
import java.util.Map;
import com.extendedclip.deluxemenus.cache.SimpleCache;

public class ItemsAdderHook implements ItemHook, SimpleCache
{
    private final Map<String, ItemStack> cache;
    
    public ItemsAdderHook() {
        this.cache = new ConcurrentHashMap<String, ItemStack>();
    }
    
    @Override
    public ItemStack getItem(@NotNull final String... arguments) {
        if (arguments.length == 0) {
            return new ItemStack(Material.STONE, 1);
        }
        final ItemStack cached = this.cache.get(arguments[0]);
        if (cached != null) {
            return cached.clone();
        }
        final CustomStack customStack = CustomStack.getInstance(arguments[0]);
        if (customStack == null) {
            return new ItemStack(Material.STONE, 1);
        }
        final ItemStack item = customStack.getItemStack().clone();
        this.cache.put(arguments[0], item);
        return item.clone();
    }
    
    @Override
    public void clearCache() {
        this.cache.clear();
    }
}
