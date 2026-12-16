// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.dupe.marker.impl;

import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.DeluxeMenus;
import org.bukkit.NamespacedKey;
import com.extendedclip.deluxemenus.dupe.marker.ItemMarker;

public class PDCMenuItemMarker implements ItemMarker
{
    private final NamespacedKey mark;
    
    public PDCMenuItemMarker(@NotNull final DeluxeMenus plugin, @NotNull final String mark) {
        this.mark = new NamespacedKey((Plugin)plugin, mark);
    }
    
    @NotNull
    @Override
    public ItemStack mark(@NotNull final ItemStack itemStack) {
        final ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta == null) {
            return itemStack;
        }
        final PersistentDataContainer container = itemMeta.getPersistentDataContainer();
        container.set(this.mark, PersistentDataType.BYTE, (Object)1);
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
    
    @NotNull
    @Override
    public ItemStack unmark(@NotNull final ItemStack itemStack) {
        final ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta == null) {
            return itemStack;
        }
        final PersistentDataContainer container = itemMeta.getPersistentDataContainer();
        container.remove(this.mark);
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
    
    @Override
    public boolean isMarked(@NotNull final ItemStack itemStack) {
        final ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta == null) {
            return false;
        }
        final PersistentDataContainer container = itemMeta.getPersistentDataContainer();
        return container.has(this.mark, PersistentDataType.BYTE);
    }
}
