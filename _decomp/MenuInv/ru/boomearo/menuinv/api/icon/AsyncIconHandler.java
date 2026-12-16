// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon;

import java.time.Duration;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.InventoryPage;
import java.util.concurrent.Future;
import org.bukkit.inventory.ItemStack;
import ru.boomearo.menuinv.api.AsyncResetHandler;
import java.util.concurrent.ExecutorService;

public class AsyncIconHandler extends IconHandler
{
    private final ExecutorService executorService;
    private final IconHandler onLoadedHandler;
    private final IconHandler onLoadingHandler;
    private final AsyncResetHandler asyncResetHandler;
    private IconHandler currentHandler;
    private ItemStack itemResult;
    private Exception exceptionResult;
    private Future<?> task;
    private boolean forceUpdate;
    
    public AsyncIconHandler(final ExecutorService executorService, final IconHandler onLoadedHandler, final IconHandler onLoadingHandler, final AsyncResetHandler asyncResetHandler) {
        this.itemResult = null;
        this.exceptionResult = null;
        this.task = null;
        this.forceUpdate = false;
        this.executorService = executorService;
        this.onLoadedHandler = onLoadedHandler;
        this.onLoadingHandler = onLoadingHandler;
        this.asyncResetHandler = asyncResetHandler;
        this.currentHandler = this.onLoadingHandler;
    }
    
    @Override
    public ItemStack onUpdate(final InventoryPage page, final Player player) throws Exception {
        if (this.task != null) {
            if (this.task.isDone()) {
                this.task = null;
            }
        }
        else {
            this.task = this.executorService.submit(() -> {
                try {
                    if (!page.isClosed() && page.isHandlerExists(this)) {
                        this.itemResult = this.onLoadedHandler.onUpdate(page, player);
                    }
                }
                catch (final Exception e) {
                    this.exceptionResult = e;
                }
                finally {
                    this.currentHandler = this.onLoadedHandler;
                    this.forceUpdate = true;
                }
                return;
            });
        }
        if (this.itemResult != null) {
            return this.itemResult;
        }
        if (this.exceptionResult != null) {
            throw this.exceptionResult;
        }
        return this.onLoadingHandler.onUpdate(page, player);
    }
    
    @Override
    public void onClick(final InventoryPage page, final ItemIcon icon, final Player player, final ClickType click) {
        this.currentHandler.onClick(page, icon, player, click);
    }
    
    @Override
    public Duration getClickTime(final InventoryPage page, final Player player, final ClickType click) {
        return this.currentHandler.getClickTime(page, player, click);
    }
    
    @Override
    public int compareTo(final IconHandler other) {
        return this.currentHandler.compareTo(other);
    }
    
    @Override
    public Duration onUpdateTime(final InventoryPage page, final boolean force) {
        if (this.asyncResetHandler.onIconReset(page, force)) {
            this.currentHandler = this.onLoadingHandler;
            this.itemResult = null;
            this.exceptionResult = null;
            if (this.task != null) {
                this.task.cancel(false);
                this.task = null;
            }
        }
        if (this.forceUpdate) {
            this.forceUpdate = false;
            return Duration.ZERO;
        }
        return this.currentHandler.onUpdateTime(page, force);
    }
}
