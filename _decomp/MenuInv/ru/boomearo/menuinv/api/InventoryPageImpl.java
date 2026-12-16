// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

import org.bukkit.Bukkit;
import ru.boomearo.menuinv.api.icon.IconHandler;
import ru.boomearo.menuinv.api.icon.scrolls.ScrollIconHandler;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.frames.PagedIcons;
import java.util.Iterator;
import java.util.Arrays;
import org.bukkit.inventory.InventoryHolder;
import ru.boomearo.menuinv.api.icon.IconHandlerFactory;
import ru.boomearo.menuinv.api.session.InventorySession;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import ru.boomearo.menuinv.api.icon.ItemIconImpl;
import ru.boomearo.menuinv.api.frames.PagedIconsImpl;
import java.util.Map;
import ru.boomearo.menuinv.api.icon.BottomInventoryClickHandler;
import ru.boomearo.menuinv.api.icon.UpdateExceptionHandler;
import ru.boomearo.menuinv.api.icon.ClickExceptionHandler;
import org.bukkit.plugin.Plugin;

public class InventoryPageImpl implements InventoryPage
{
    private final Plugin plugin;
    private final String name;
    private final MenuType menuType;
    private final InventoryTitleHandler inventoryTitleHandler;
    private final InventoryReopenHandler inventoryReopenHandler;
    private final ClickExceptionHandler clickExceptionHandler;
    private final UpdateExceptionHandler updateExceptionHandler;
    private final InventoryCloseHandler inventoryCloseHandler;
    private final Delayable<InventoryPage> globalUpdateDelay;
    private final BottomInventoryClickHandler bottomInventoryClickHandler;
    private final Map<String, PagedIconsImpl> listedIcons;
    private final ItemIconImpl[] activeIcons;
    private Inventory inventory;
    private final Player player;
    private final InventorySession session;
    private final TemplatePageImpl templatePage;
    private long cooldown;
    private boolean needUpdate;
    private boolean closed;
    
    public InventoryPageImpl(final Plugin plugin, final String name, final MenuType menuType, final Map<Integer, ItemIconImpl> iconsPosition, final Map<String, PagedIconsImpl> listedIcons, final InventoryTitleHandler inventoryTitleHandler, final InventoryReopenHandler inventoryReopenHandler, final ClickExceptionHandler clickExceptionHandler, final UpdateExceptionHandler updateExceptionHandler, final InventoryCloseHandler inventoryCloseHandler, final Delayable<InventoryPage> globalUpdateDelay, final BottomInventoryClickHandler bottomInventoryClickHandler, final IconHandlerFactory background, final Player player, final InventorySession session, final TemplatePageImpl templatePage) {
        this.cooldown = 0L;
        this.needUpdate = false;
        this.closed = false;
        this.plugin = plugin;
        this.name = name;
        this.menuType = menuType;
        this.listedIcons = listedIcons;
        this.inventoryTitleHandler = inventoryTitleHandler;
        this.inventoryReopenHandler = inventoryReopenHandler;
        this.clickExceptionHandler = clickExceptionHandler;
        this.updateExceptionHandler = updateExceptionHandler;
        this.inventoryCloseHandler = inventoryCloseHandler;
        this.globalUpdateDelay = globalUpdateDelay;
        this.bottomInventoryClickHandler = bottomInventoryClickHandler;
        this.player = player;
        this.session = session;
        this.templatePage = templatePage;
        this.inventory = this.menuType.createInventory((InventoryHolder)new MenuInventoryHolder(this), this.inventoryTitleHandler.createTitle(this));
        Arrays.fill(this.activeIcons = new ItemIconImpl[this.menuType.getSize()], null);
        if (background != null) {
            for (int i = 0; i < this.menuType.getSize(); ++i) {
                this.activeIcons[i] = new ItemIconImpl(i, background.create());
            }
        }
        for (final ItemIconImpl ii : iconsPosition.values()) {
            this.activeIcons[ii.getSlot()] = ii;
        }
    }
    
    @Override
    public void setNeedUpdate() {
        this.needUpdate = true;
    }
    
    @Override
    public PagedIcons getListedIconsItems(final String name) {
        return this.listedIcons.get(name);
    }
    
    public void handleInventoryClick(final int slot, final ClickType type) {
        final ItemIconImpl ii = this.activeIcons[slot];
        if (ii != null) {
            try {
                ii.getIconHandler().handleClick(this, ii, this.player, type);
            }
            catch (final Exception e) {
                this.clickExceptionHandler.onException(this, this.player, type, e);
            }
        }
    }
    
    @Override
    public void update(final boolean force) {
        this.performUpdate(force, true, false);
    }
    
    public void updateOnCreate() {
        this.performUpdate(true, false, true);
    }
    
    private void performUpdate() {
        this.performUpdate(false, false, false);
    }
    
    private void performUpdate(final boolean force, final boolean reopenIfNeed, final boolean create) {
        final boolean forceUpdate = this.needUpdate || force;
        try {
            if (this.globalUpdateDelay.canUpdate(this, forceUpdate, this.cooldown) || create) {
                this.cooldown = System.currentTimeMillis();
                if (reopenIfNeed) {
                    try {
                        if (this.inventoryReopenHandler.reopenCondition(this, forceUpdate)) {
                            this.reopen(true);
                            return;
                        }
                    }
                    catch (final Exception e) {
                        this.updateExceptionHandler.onException(this, this.player, e);
                    }
                }
                for (final PagedIconsImpl lii : this.listedIcons.values()) {
                    lii.updateActiveIcons(this, this.activeIcons, forceUpdate, create, this.updateExceptionHandler);
                }
                boolean shouldUpdateInventory = false;
                for (final ItemIconImpl ii : this.activeIcons) {
                    if (ii != null) {
                        final ItemStack itemStack = ii.getItemStack(this, forceUpdate, create, this.updateExceptionHandler);
                        if (itemStack != null) {
                            this.inventory.setItem(ii.getSlot(), itemStack);
                            shouldUpdateInventory = true;
                        }
                    }
                }
                if (shouldUpdateInventory) {
                    this.player.updateInventory();
                }
            }
        }
        catch (final Exception e) {
            this.updateExceptionHandler.onException(this, this.player, e);
        }
        finally {
            this.needUpdate = false;
        }
    }
    
    @Override
    public boolean update(final PagedIcons pagedIcons, final boolean force) {
        if (!(pagedIcons instanceof PagedIconsImpl)) {
            return false;
        }
        final PagedIconsImpl pagedIconsImpl = (PagedIconsImpl)pagedIcons;
        final List<ItemIcon> updatedIcons = pagedIconsImpl.updateActiveIcons(this, this.activeIcons, force, false, this.updateExceptionHandler);
        if (updatedIcons == null) {
            return false;
        }
        for (final ItemIcon itemIcon : updatedIcons) {
            this.update(itemIcon, force);
        }
        return true;
    }
    
    @Override
    public boolean update(final ItemIcon itemIcon, final boolean force) {
        if (!(itemIcon instanceof ItemIconImpl)) {
            return false;
        }
        final ItemIconImpl itemIconImpl = (ItemIconImpl)itemIcon;
        final ItemStack itemStack = itemIconImpl.getItemStack(this, force, false, this.updateExceptionHandler);
        if (itemStack == null) {
            return false;
        }
        this.inventory.setItem(itemIconImpl.getSlot(), itemStack);
        return true;
    }
    
    @Override
    public boolean updateScrolls(final String name, final boolean force) {
        boolean updated = false;
        for (final ItemIconImpl icon : this.activeIcons) {
            if (icon != null) {
                final IconHandler iconHandler = icon.getIconHandler();
                if (iconHandler instanceof ScrollIconHandler) {
                    final ScrollIconHandler scrollIconHandler = (ScrollIconHandler)iconHandler;
                    if (scrollIconHandler.getName().equals(name)) {
                        if (this.update(icon, force)) {
                            updated = true;
                        }
                    }
                }
            }
        }
        return updated;
    }
    
    @Override
    public void reopen(final boolean force) {
        if (force) {
            this.performReopen();
            return;
        }
        Bukkit.getScheduler().runTask(this.plugin, this::performReopen);
    }
    
    private void performReopen() {
        this.inventory = this.menuType.createInventory((InventoryHolder)new MenuInventoryHolder(this), this.inventoryTitleHandler.createTitle(this));
        for (final PagedIconsImpl pi : this.listedIcons.values()) {
            pi.resetChanges();
        }
        this.performUpdate();
        this.player.openInventory(this.inventory);
    }
    
    @Override
    public void close(final boolean force) {
        if (force) {
            this.player.closeInventory();
            return;
        }
        Bukkit.getScheduler().runTask(this.plugin, this.player::closeInventory);
    }
    
    @Override
    public boolean isClosed() {
        return this.closed;
    }
    
    @Override
    public boolean isHandlerExists(final IconHandler iconHandler) {
        for (final ItemIconImpl icon : this.activeIcons) {
            if (icon != null) {
                if (icon.getIconHandler() == iconHandler) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public ItemIcon getItemIconBySlot(final int slot) {
        return this.activeIcons[slot];
    }
    
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public MenuType getMenuType() {
        return this.menuType;
    }
    
    public InventoryTitleHandler getInventoryTitleHandler() {
        return this.inventoryTitleHandler;
    }
    
    public InventoryReopenHandler getInventoryReopenHandler() {
        return this.inventoryReopenHandler;
    }
    
    public ClickExceptionHandler getClickExceptionHandler() {
        return this.clickExceptionHandler;
    }
    
    public UpdateExceptionHandler getUpdateExceptionHandler() {
        return this.updateExceptionHandler;
    }
    
    @Override
    public InventoryCloseHandler getInventoryCloseHandler() {
        return this.inventoryCloseHandler;
    }
    
    public Delayable<InventoryPage> getGlobalUpdateDelay() {
        return this.globalUpdateDelay;
    }
    
    @Override
    public BottomInventoryClickHandler getBottomInventoryClickHandler() {
        return this.bottomInventoryClickHandler;
    }
    
    public Map<String, PagedIconsImpl> getListedIcons() {
        return this.listedIcons;
    }
    
    public ItemIconImpl[] getActiveIcons() {
        return this.activeIcons;
    }
    
    @Override
    public Inventory getInventory() {
        return this.inventory;
    }
    
    @Override
    public Player getPlayer() {
        return this.player;
    }
    
    @Override
    public InventorySession getSession() {
        return this.session;
    }
    
    @Override
    public TemplatePageImpl getTemplatePage() {
        return this.templatePage;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public boolean isNeedUpdate() {
        return this.needUpdate;
    }
    
    public void setClosed(final boolean closed) {
        this.closed = closed;
    }
}
