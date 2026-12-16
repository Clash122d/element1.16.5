// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon;

import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.InventoryPage;

@FunctionalInterface
public interface IconUpdate
{
    ItemStack onUpdate(final InventoryPage p0, final Player p1);
}
