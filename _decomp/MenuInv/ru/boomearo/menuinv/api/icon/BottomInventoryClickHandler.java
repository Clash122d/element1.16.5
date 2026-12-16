// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon;

import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.InventoryPage;

@FunctionalInterface
public interface BottomInventoryClickHandler
{
    boolean canClick(final InventoryPage p0, final Player p1, final int p2, final ClickType p3);
}
