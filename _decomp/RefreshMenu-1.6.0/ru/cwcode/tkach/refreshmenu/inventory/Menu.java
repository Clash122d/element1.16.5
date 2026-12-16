// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory;

import java.util.Collection;
import ru.cwcode.tkach.refreshmenu.RefreshMenu;
import ru.cwcode.tkach.refreshmenu.inventory.view.Behavior;
import java.util.Iterator;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import java.util.HashMap;

public class Menu
{
    private final HashMap<String, View> views;
    public transient boolean shouldUnload;
    private transient MenuManager menuManager;
    
    public Menu() {
        this.views = new HashMap<String, View>();
        this.shouldUnload = true;
        this.menuManager = null;
    }
    
    public void open(final Player player) {
        this.openView(player, "default");
    }
    
    public void openView(final Player player, final String name) {
        final View view = this.views.get(name);
        if (view == null) {
            this.menuManager.getPlugin().getLogger().warning("No view with name `" + name);
            return;
        }
        view.setMenu(this);
        view.open(player);
    }
    
    public void bind(final char character, final ClickType type, final Runnable runnable) {
        for (final View view : this.views.values()) {
            view.getBehavior().bind(character, type, runnable);
        }
    }
    
    public void bind(final Behavior.ClickData clickData, final Runnable runnable) {
        for (final View view : this.views.values()) {
            view.getBehavior().bind(clickData, runnable);
        }
    }
    
    public boolean hasViewers() {
        for (final View value : this.views.values()) {
            if (!value.getInventory().getViewers().isEmpty()) {
                return true;
            }
        }
        return false;
    }
    
    public void setView(final String name, final View view) {
        final View prevView = this.views.put(name, view);
        RefreshMenu.getMenuRefreshManager().tryUnregister(prevView);
        RefreshMenu.getMenuRefreshManager().tryRegister(view);
    }
    
    public MenuManager getManager() {
        return this.menuManager;
    }
    
    public Collection<View> getViews() {
        return this.views.values();
    }
    
    public boolean hasView(final String key) {
        return this.views.containsKey(key);
    }
    
    public View getView(final String key) {
        return this.views.get(key);
    }
    
    public void setMenuManager(final MenuManager menuManager) {
        this.menuManager = menuManager;
    }
}
