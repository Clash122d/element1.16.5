// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon.scrolls;

import java.time.Duration;
import org.bukkit.inventory.ItemStack;
import ru.boomearo.menuinv.api.frames.PagedIcons;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.Delayable;
import ru.boomearo.menuinv.api.icon.IconClickDelay;
import ru.boomearo.menuinv.api.icon.IconClick;
import ru.boomearo.menuinv.api.icon.IconHandler;

public class ScrollIconHandler extends IconHandler
{
    private final String name;
    private final ScrollType scrollType;
    private final IconClick iconClick;
    private final IconClickDelay iconClickDelay;
    private final Delayable<InventoryPage> updateDelay;
    private final ScrollUpdate scrollHideUpdate;
    private final ScrollUpdate scrollVisibleUpdate;
    
    @Override
    public void onClick(final InventoryPage page, final ItemIcon icon, final Player player, final ClickType clickType) {
        final PagedIcons pagedIcons = page.getListedIconsItems(this.name);
        if (pagedIcons == null) {
            return;
        }
        final boolean change = pagedIcons.scrollPage(this.scrollType);
        if (change) {
            page.update(pagedIcons, true);
            page.updateScrolls(this.name, true);
            this.iconClick.onClick(page, icon, player, clickType);
        }
    }
    
    @Override
    public ItemStack onUpdate(final InventoryPage page, final Player player) {
        final PagedIcons pagedIcons = page.getListedIconsItems(this.name);
        if (pagedIcons == null) {
            return null;
        }
        if (this.scrollType == ScrollType.NEXT) {
            if (pagedIcons.getCurrentPage() >= pagedIcons.getMaxPage()) {
                return this.scrollHideUpdate.onUpdate(page, player, this.scrollType, pagedIcons.getCurrentPage(), pagedIcons.getMaxPage());
            }
            return this.scrollVisibleUpdate.onUpdate(page, player, this.scrollType, pagedIcons.getCurrentPage(), pagedIcons.getMaxPage());
        }
        else {
            if (this.scrollType != ScrollType.PREVIOUSLY) {
                return null;
            }
            if (pagedIcons.getCurrentPage() <= 1) {
                return this.scrollHideUpdate.onUpdate(page, player, this.scrollType, pagedIcons.getCurrentPage(), pagedIcons.getMaxPage());
            }
            return this.scrollVisibleUpdate.onUpdate(page, player, this.scrollType, pagedIcons.getCurrentPage(), pagedIcons.getMaxPage());
        }
    }
    
    @Override
    public Duration getClickTime(final InventoryPage page, final Player player, final ClickType click) {
        return this.iconClickDelay.getClickTime(page, player, click);
    }
    
    @Override
    public Duration onUpdateTime(final InventoryPage page, final boolean force) {
        return this.updateDelay.onUpdateTime(page, force);
    }
    
    public ScrollIconHandler(final String name, final ScrollType scrollType, final IconClick iconClick, final IconClickDelay iconClickDelay, final Delayable<InventoryPage> updateDelay, final ScrollUpdate scrollHideUpdate, final ScrollUpdate scrollVisibleUpdate) {
        this.name = name;
        this.scrollType = scrollType;
        this.iconClick = iconClick;
        this.iconClickDelay = iconClickDelay;
        this.updateDelay = updateDelay;
        this.scrollHideUpdate = scrollHideUpdate;
        this.scrollVisibleUpdate = scrollVisibleUpdate;
    }
    
    public String getName() {
        return this.name;
    }
    
    public ScrollType getScrollType() {
        return this.scrollType;
    }
    
    public IconClick getIconClick() {
        return this.iconClick;
    }
    
    public IconClickDelay getIconClickDelay() {
        return this.iconClickDelay;
    }
    
    public Delayable<InventoryPage> getUpdateDelay() {
        return this.updateDelay;
    }
    
    public ScrollUpdate getScrollHideUpdate() {
        return this.scrollHideUpdate;
    }
    
    public ScrollUpdate getScrollVisibleUpdate() {
        return this.scrollVisibleUpdate;
    }
}
