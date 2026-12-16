// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.hooks;

import com.extendedclip.deluxemenus.utils.SkullUtils;
import com.extendedclip.deluxemenus.DeluxeMenus;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.inventory.ItemStack;
import java.util.Map;
import com.extendedclip.deluxemenus.cache.SimpleCache;

public class TextureHeadHook implements ItemHook, SimpleCache
{
    private final Map<String, ItemStack> cache;
    
    public TextureHeadHook() {
        this.cache = new ConcurrentHashMap<String, ItemStack>();
    }
    
    @Override
    public ItemStack getItem(@NotNull final String... arguments) {
        if (arguments.length == 0) {
            return DeluxeMenus.getInstance().getHead().clone();
        }
        try {
            return this.cache.computeIfAbsent(arguments[0], key -> SkullUtils.getSkullByBase64EncodedTextureUrl(SkullUtils.getEncoded(key))).clone();
        }
        catch (final Exception exception) {
            DeluxeMenus.printStacktrace("Something went wrong while trying to get texture head: " + arguments[0], (Throwable)exception);
            return DeluxeMenus.getInstance().getHead().clone();
        }
    }
    
    @Override
    public void clearCache() {
        this.cache.clear();
    }
}
