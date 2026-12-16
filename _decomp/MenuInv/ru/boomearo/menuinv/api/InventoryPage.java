// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

import ru.boomearo.menuinv.api.icon.IconHandler;
import ru.boomearo.menuinv.api.icon.BottomInventoryClickHandler;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.boomearo.menuinv.api.session.InventorySession;
import ru.boomearo.menuinv.api.frames.PagedIcons;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public interface InventoryPage
{
    String getName();
    
    Inventory getInventory();
    
    MenuType getMenuType();
    
    Player getPlayer();
    
    PagedIcons getListedIconsItems(final String p0);
    
    InventorySession getSession();
    
    void setNeedUpdate();
    
    default boolean updateScrolls(final String name) {
        return this.updateScrolls(name, false);
    }
    
    boolean updateScrolls(final String p0, final boolean p1);
    
    default boolean update(final PagedIcons pagedIcons) {
        return this.update(pagedIcons, false);
    }
    
    boolean update(final PagedIcons p0, final boolean p1);
    
    default boolean update(final ItemIcon itemIcon) {
        return this.update(itemIcon, false);
    }
    
    boolean update(final ItemIcon p0, final boolean p1);
    
    default void update() {
        this.update(false);
    }
    
    void update(final boolean p0);
    
    default void reopen() {
        this.reopen(false);
    }
    
    void reopen(final boolean p0);
    
    default void close() {
        this.close(false);
    }
    
    void close(final boolean p0);
    
    boolean isClosed();
    
    TemplatePage getTemplatePage();
    
    InventoryCloseHandler getInventoryCloseHandler();
    
    BottomInventoryClickHandler getBottomInventoryClickHandler();
    
    boolean isHandlerExists(final IconHandler p0);
    
    ItemIcon getItemIconBySlot(final int p0);
}
