// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.frames;

import ru.boomearo.menuinv.api.Updatable;
import ru.boomearo.menuinv.api.MenuType;
import ru.boomearo.menuinv.api.icon.DummyIconHandler;
import java.util.Collections;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.boomearo.menuinv.api.icon.ItemIconImpl;
import java.util.ArrayList;
import ru.boomearo.menuinv.api.icon.UpdateExceptionHandler;
import ru.boomearo.menuinv.api.InventoryPageImpl;
import ru.boomearo.menuinv.api.icon.scrolls.ScrollType;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.Delayable;
import ru.boomearo.menuinv.api.frames.iteration.FrameIterationHandler;
import ru.boomearo.menuinv.api.InventoryLocation;
import ru.boomearo.menuinv.api.icon.IconHandler;
import java.util.List;

public class PagedIconsImpl extends FramedIcons implements PagedIcons
{
    private long updateHandlerCooldown;
    private int page;
    private int maxPage;
    private boolean changes;
    private boolean forceUpdate;
    private List<IconHandler> cachedHandlers;
    private long cacheTime;
    
    public PagedIconsImpl(final String name, final InventoryLocation first, final InventoryLocation second, final FramedIconsHandler iconsHandler, final FrameIterationHandler iterationHandler, final Delayable<InventoryPage> cacheHandler) {
        super(name, first, second, iconsHandler, iterationHandler, cacheHandler);
        this.updateHandlerCooldown = 0L;
        this.page = 1;
        this.maxPage = 1;
        this.changes = false;
        this.forceUpdate = false;
        this.cachedHandlers = null;
        this.cacheTime = 0L;
    }
    
    @Override
    public int getCurrentPage() {
        return this.page;
    }
    
    @Override
    public boolean setCurrentPage(final int page) {
        final int oldPage = this.page;
        int nextPage = page;
        if (nextPage > this.maxPage) {
            nextPage = this.maxPage;
        }
        if (nextPage <= 0) {
            nextPage = 1;
        }
        this.page = nextPage;
        final boolean change = this.page != oldPage;
        if (change) {
            this.changes = true;
        }
        return change;
    }
    
    private void setMaxPage(final int maxPage) {
        final int oldMaxPage = this.maxPage;
        int newMaxPage = maxPage;
        if (newMaxPage <= 0) {
            newMaxPage = 1;
        }
        this.maxPage = newMaxPage;
        if (this.maxPage != oldMaxPage) {
            this.changes = true;
        }
    }
    
    @Override
    public boolean nextPage() {
        final int oldPage = this.page;
        int newPage = this.page + 1;
        if (newPage > this.maxPage) {
            newPage = this.maxPage;
        }
        if (newPage <= 0) {
            newPage = 1;
        }
        this.page = newPage;
        final boolean change = this.page != oldPage;
        if (change) {
            this.changes = true;
        }
        return change;
    }
    
    @Override
    public boolean previouslyPage() {
        final int oldPage = this.page;
        int newPage = this.page - 1;
        if (newPage <= 0) {
            newPage = 1;
        }
        this.page = newPage;
        final boolean change = this.page != oldPage;
        if (change) {
            this.changes = true;
        }
        return change;
    }
    
    @Override
    public boolean scrollPage(final ScrollType type) {
        if (type == ScrollType.NEXT) {
            return this.nextPage();
        }
        return type == ScrollType.PREVIOUSLY && this.previouslyPage();
    }
    
    @Override
    public void resetChanges() {
        this.changes = false;
    }
    
    @Override
    public void forceUpdate() {
        this.forceUpdate = true;
    }
    
    private List<IconHandler> getHandlers(final InventoryPageImpl page, final UpdateExceptionHandler updateExceptionHandler) {
        List<IconHandler> handlers = null;
        try {
            handlers = ((Updatable<List<IconHandler>, InventoryPageImpl>)this.iconsHandler).onUpdate(page, page.getPlayer());
        }
        catch (final Exception e) {
            updateExceptionHandler.onException(page, page.getPlayer(), e);
        }
        if (handlers == null) {
            handlers = new ArrayList<IconHandler>();
        }
        return handlers;
    }
    
    private List<IconHandler> getCachedHandlers(final InventoryPageImpl page, final boolean force, final UpdateExceptionHandler updateExceptionHandler) {
        if (this.cachedHandlers == null || this.cacheHandler.canUpdate(page, force, this.cacheTime)) {
            this.cacheTime = System.currentTimeMillis();
            this.cachedHandlers = this.getHandlers(page, updateExceptionHandler);
        }
        return this.cachedHandlers;
    }
    
    public List<ItemIcon> updateActiveIcons(final InventoryPageImpl page, final ItemIconImpl[] activeIcons, final boolean force, final boolean create, final UpdateExceptionHandler updateExceptionHandler) {
        final boolean updateForce = this.forceUpdate || force;
        try {
            if (((Delayable<InventoryPageImpl>)this.iconsHandler).canUpdate(page, updateForce, this.updateHandlerCooldown) || create) {
                this.updateHandlerCooldown = System.currentTimeMillis();
                final List<IconHandler> handlers = this.getCachedHandlers(page, updateForce, updateExceptionHandler);
                Collections.sort(handlers);
                final int maxSize = handlers.size();
                final MenuType type = page.getMenuType();
                final int pageLimit = this.getWidth() * this.getHeight();
                this.setMaxPage(maxSize / pageLimit + ((maxSize % pageLimit > 0) ? 1 : 0));
                this.setCurrentPage(this.page);
                int pageOffset = (this.page - 1) * pageLimit;
                if (pageOffset > maxSize) {
                    pageOffset = maxSize;
                }
                int i = pageOffset;
                final FrameIterationHandler iterationHandler = this.iterationHandler;
                final List<ItemIcon> updatedIcons = new ArrayList<ItemIcon>();
                for (int z = iterationHandler.startPositionZ(this.getHeight()); iterationHandler.hasNextZ(z, this.getHeight()); z = iterationHandler.manipulateZ(z)) {
                    for (int x = iterationHandler.startPositionX(this.getWidth()); iterationHandler.hasNextX(x, this.getWidth()); x = iterationHandler.manipulateX(x)) {
                        int slotOffset;
                        if (iterationHandler.isReverse()) {
                            slotOffset = this.first.getZ() * type.getWidth() + this.first.getX() + z + x * type.getWidth();
                        }
                        else {
                            slotOffset = this.first.getZ() * type.getWidth() + this.first.getX() + x + z * type.getWidth();
                        }
                        if (i > maxSize - 1) {
                            updatedIcons.add(this.setItemIcon(activeIcons, slotOffset, DummyIconHandler.INSTANCE));
                        }
                        else {
                            updatedIcons.add(this.setItemIcon(activeIcons, slotOffset, handlers.get(i)));
                        }
                        ++i;
                    }
                }
                return updatedIcons;
            }
        }
        finally {
            this.forceUpdate = false;
        }
        return null;
    }
    
    private ItemIconImpl setItemIcon(final ItemIconImpl[] activeIcons, final int slot, final IconHandler iconHandler) {
        final ItemIconImpl current = activeIcons[slot];
        if (current != null) {
            current.setIconHandler(iconHandler);
            return current;
        }
        final ItemIconImpl newItemIcon = new ItemIconImpl(slot, iconHandler);
        return activeIcons[slot] = newItemIcon;
    }
    
    public long getUpdateHandlerCooldown() {
        return this.updateHandlerCooldown;
    }
    
    public int getPage() {
        return this.page;
    }
    
    @Override
    public int getMaxPage() {
        return this.maxPage;
    }
    
    public boolean isChanges() {
        return this.changes;
    }
    
    public boolean isForceUpdate() {
        return this.forceUpdate;
    }
    
    public List<IconHandler> getCachedHandlers() {
        return this.cachedHandlers;
    }
    
    public long getCacheTime() {
        return this.cacheTime;
    }
}
