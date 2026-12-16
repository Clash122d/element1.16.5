// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal.inventory;

import org.bukkit.inventory.InventoryView;

public interface Personal
{
    void watch(final InventoryView targetPlayerView);
    
    void unwatch();
}
