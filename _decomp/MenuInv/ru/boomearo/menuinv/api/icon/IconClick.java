// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon;

import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.InventoryPage;

@FunctionalInterface
public interface IconClick
{
    void onClick(final InventoryPage p0, final ItemIcon p1, final Player p2, final ClickType p3);
}
