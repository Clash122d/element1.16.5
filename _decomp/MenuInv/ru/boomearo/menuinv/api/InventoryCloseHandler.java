// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

import org.bukkit.entity.Player;

@FunctionalInterface
public interface InventoryCloseHandler
{
    void onClose(final InventoryPage p0, final Player p1);
}
