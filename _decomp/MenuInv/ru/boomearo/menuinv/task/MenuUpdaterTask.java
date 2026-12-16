// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.task;

import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.Inventory;
import java.util.Iterator;
import ru.boomearo.menuinv.api.MenuInventoryHolder;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

public class MenuUpdaterTask extends BukkitRunnable
{
    public void run() {
        for (final Player pl : Bukkit.getOnlinePlayers()) {
            final Inventory inv = pl.getOpenInventory().getTopInventory();
            final InventoryHolder holder = inv.getHolder();
            if (holder instanceof MenuInventoryHolder) {
                final MenuInventoryHolder mih = (MenuInventoryHolder)holder;
                mih.getPage().update();
            }
        }
    }
}
