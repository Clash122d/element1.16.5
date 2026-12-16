// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.hooks;

import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import java.util.function.Function;
import com.extendedclip.deluxemenus.utils.SkullUtils;
import org.bukkit.plugin.Plugin;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.DeluxeMenus;
import org.bukkit.inventory.ItemStack;
import java.util.Map;
import com.extendedclip.deluxemenus.cache.SimpleCache;
import org.bukkit.event.Listener;

public class NamedHeadHook implements ItemHook, Listener, SimpleCache
{
    private final Map<String, ItemStack> cache;
    
    public NamedHeadHook(@NotNull final DeluxeMenus plugin) {
        this.cache = new ConcurrentHashMap<String, ItemStack>();
        plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
    }
    
    @Override
    public ItemStack getItem(@NotNull final String... arguments) {
        if (arguments.length == 0) {
            return DeluxeMenus.getInstance().getHead().clone();
        }
        try {
            return this.cache.computeIfAbsent(arguments[0], SkullUtils::getSkullByName).clone();
        }
        catch (final Exception exception) {
            DeluxeMenus.printStacktrace("Something went wrong while trying to get a head by name: " + arguments[0], (Throwable)exception);
            return DeluxeMenus.getInstance().getHead().clone();
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerQuit(final PlayerQuitEvent event) {
        this.cache.remove(event.getPlayer().getName());
    }
    
    public void clearCache() {
        this.cache.clear();
    }
}
