// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view;

import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.ViewDrawer;
import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.PagedViewDrawer;
import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.ExtendedViewDrawer;
import org.bukkit.plugin.Plugin;
import ru.cwcode.tkach.refreshmenu.RefreshMenu;
import org.bukkit.Bukkit;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public class ExtendedView<T extends Ingredient> extends PagedView<T>
{
    @Override
    public void onOwnInventoryClick(final InventoryClickEvent event) {
        this.shape.findCharAtIndex(event.getRawSlot()).ifPresent(character -> {
            this.execute((Player)event.getWhoClicked(), () -> this.behavior.execute(event, new Behavior.ClickData(character, event.getClick())));
            super.onOwnInventoryClick(event);
        });
    }
    
    @Override
    public boolean onInventoryClose(final InventoryCloseEvent event) {
        final boolean isClosed = super.onInventoryClose(event);
        if (isClosed) {
            Bukkit.getScheduler().runTaskLater((Plugin)RefreshMenu.plugin, () -> ((Player)event.getPlayer()).updateInventory(), 1L);
        }
        return isClosed;
    }
    
    @Override
    protected void initializeDrawer() {
        this.drawer = new ExtendedViewDrawer();
    }
    
    @Override
    public ExtendedViewDrawer getDrawer() {
        return (ExtendedViewDrawer)this.drawer;
    }
}
