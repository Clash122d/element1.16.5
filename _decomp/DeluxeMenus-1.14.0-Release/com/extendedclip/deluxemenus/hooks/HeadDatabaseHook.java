// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.hooks;

import com.extendedclip.deluxemenus.DeluxeMenus;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import me.arcaniax.hdb.api.HeadDatabaseAPI;

public class HeadDatabaseHook implements ItemHook
{
    private final HeadDatabaseAPI api;
    
    public HeadDatabaseHook() {
        this.api = new HeadDatabaseAPI();
    }
    
    @Override
    public ItemStack getItem(@NotNull final String... arguments) {
        if (arguments.length == 0) {
            return DeluxeMenus.getInstance().getHead().clone();
        }
        try {
            final ItemStack item = this.api.getItemHead(arguments[0]);
            return (item != null) ? item : DeluxeMenus.getInstance().getHead().clone();
        }
        catch (final NullPointerException exception) {
            DeluxeMenus.printStacktrace("Something went wrong while trying to get head database head: " + arguments[0], (Throwable)exception);
            return DeluxeMenus.getInstance().getHead().clone();
        }
    }
}
