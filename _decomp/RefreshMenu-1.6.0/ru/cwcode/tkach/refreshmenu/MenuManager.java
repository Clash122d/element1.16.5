// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu;

import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.event.inventory.InventoryCloseEvent;
import java.util.Iterator;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import java.util.ArrayList;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import java.util.List;
import org.bukkit.plugin.java.JavaPlugin;

public class MenuManager
{
    private final JavaPlugin plugin;
    List<Menu> activeMenu;
    
    protected MenuManager(final JavaPlugin plugin) {
        this.activeMenu = new ArrayList<Menu>();
        this.plugin = plugin;
    }
    
    public void addActiveMenu(final Menu menu) {
        if (this.hasActiveMenu(menu)) {
            return;
        }
        this.activeMenu.add(menu);
    }
    
    public void removeActiveMenu(final Menu menu) {
        this.activeMenu.remove(menu);
        for (final View view : menu.getViews()) {
            RefreshMenu.getMenuRefreshManager().tryUnregister(view);
        }
    }
    
    public boolean hasActiveMenu(final Menu menu) {
        return this.activeMenu.contains(menu);
    }
    
    public void onInventoryClose(final InventoryCloseEvent event, final View view) {
        Bukkit.getScheduler().runTask((Plugin)this.plugin, () -> {
            if (!view.getMenu().hasViewers() && view.getMenu().shouldUnload) {
                this.removeActiveMenu(view.getMenu());
            }
        });
    }
    
    public void open(final Menu menu, final Player player) {
        menu.setMenuManager(this);
        this.addActiveMenu(menu);
        menu.open(player);
    }
    
    public JavaPlugin getPlugin() {
        return this.plugin;
    }
    
    public List<Menu> getActiveMenu() {
        return this.activeMenu;
    }
}
