// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.frames;

import java.time.Duration;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.InventoryPage;
import java.util.concurrent.Future;
import ru.boomearo.menuinv.api.icon.IconHandler;
import java.util.List;
import ru.boomearo.menuinv.api.AsyncResetHandler;
import java.util.concurrent.ExecutorService;

public class AsyncFramedIconsHandler implements FramedIconsHandler
{
    private final ExecutorService executorService;
    private final FramedIconsHandler onLoadedHandler;
    private final FramedIconsHandler onLoadingHandler;
    private final AsyncResetHandler asyncResetHandler;
    private FramedIconsHandler currentHandler;
    private List<IconHandler> handlersResult;
    private Exception exceptionResult;
    private Future<?> task;
    private boolean forceUpdate;
    
    public AsyncFramedIconsHandler(final ExecutorService executorService, final FramedIconsHandler onLoadedHandler, final FramedIconsHandler onLoadingHandler, final AsyncResetHandler asyncResetHandler) {
        this.handlersResult = null;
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
    public List<IconHandler> onUpdate(final InventoryPage page, final Player player) throws Exception {
        if (this.task != null) {
            if (this.task.isDone()) {
                this.task = null;
            }
        }
        else {
            this.task = this.executorService.submit(() -> {
                try {
                    if (!page.isClosed()) {
                        this.handlersResult = this.onLoadedHandler.onUpdate(page, player);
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
        if (this.handlersResult != null) {
            return this.handlersResult;
        }
        if (this.exceptionResult != null) {
            throw this.exceptionResult;
        }
        return this.onLoadingHandler.onUpdate(page, player);
    }
    
    @Override
    public Duration onUpdateTime(final InventoryPage page, final boolean force) {
        if (this.asyncResetHandler.onIconReset(page, force)) {
            this.currentHandler = this.onLoadingHandler;
            this.handlersResult = null;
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
