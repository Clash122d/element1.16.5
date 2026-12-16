// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon.scrolls;

import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.InventoryPage;

@FunctionalInterface
public interface ScrollUpdate
{
    ItemStack onUpdate(final InventoryPage p0, final Player p1, final ScrollType p2, final int p3, final int p4);
}
