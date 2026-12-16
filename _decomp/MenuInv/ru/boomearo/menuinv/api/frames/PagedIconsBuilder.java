// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.frames;

import java.util.List;
import org.bukkit.entity.Player;
import com.google.common.base.Preconditions;
import java.time.Duration;
import ru.boomearo.menuinv.api.frames.iteration.DefaultIterationHandlerImpl;
import ru.boomearo.menuinv.api.DefaultUpdateDelay;
import ru.boomearo.menuinv.api.icon.IconHandler;
import java.util.ArrayList;
import ru.boomearo.menuinv.api.frames.iteration.FrameIterationHandler;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.Delayable;

public class PagedIconsBuilder implements PagedElementBuilderUpdatable<PagedIconsBuilder>
{
    private PagedIconsUpdate pagedIconsUpdate;
    private Delayable<InventoryPage> updateDelay;
    private FrameIterationHandler frameIterationHandler;
    private Delayable<InventoryPage> cacheHandler;
    
    public PagedIconsBuilder() {
        this.pagedIconsUpdate = ((inventoryPage, player) -> new ArrayList<IconHandler>());
        this.updateDelay = new DefaultUpdateDelay<InventoryPage>();
        this.frameIterationHandler = DefaultIterationHandlerImpl.DEFAULT;
        this.cacheHandler = ((page, force) -> Duration.ZERO);
    }
    
    public PagedIconsBuilder setPagedItemsUpdate(final PagedIconsUpdate pagedIconsUpdate) {
        Preconditions.checkArgument(pagedIconsUpdate != null, (Object)"pagedItemsUpdate is null!");
        this.pagedIconsUpdate = pagedIconsUpdate;
        return this;
    }
    
    @Override
    public PagedIconsBuilder setUpdateDelay(final Delayable<InventoryPage> updateDelay) {
        Preconditions.checkArgument(updateDelay != null, (Object)"updateDelay is null!");
        this.updateDelay = updateDelay;
        return this;
    }
    
    @Override
    public PagedIconsBuilder setFrameIterationHandler(final FrameIterationHandler frameIterationHandler) {
        Preconditions.checkArgument(frameIterationHandler != null, (Object)"frameIterationHandler is null!");
        this.frameIterationHandler = frameIterationHandler;
        return this;
    }
    
    @Override
    public PagedIconsBuilder setCacheHandler(final Delayable<InventoryPage> cacheHandler) {
        Preconditions.checkArgument(cacheHandler != null, (Object)"cacheHandler is null!");
        this.cacheHandler = cacheHandler;
        return this;
    }
    
    @Override
    public FramedIconsHandlerFactory build() {
        return () -> new FramedIconsHandler() {
            @Override
            public List<IconHandler> onUpdate(final InventoryPage inventoryPage, final Player player) {
                return PagedIconsBuilder.this.pagedIconsUpdate.onUpdate(inventoryPage, player);
            }
            
            @Override
            public Duration onUpdateTime(final InventoryPage inventoryPage, final boolean force) {
                return PagedIconsBuilder.this.updateDelay.onUpdateTime(inventoryPage, force);
            }
        };
    }
    
    public PagedIconsUpdate getPagedIconsUpdate() {
        return this.pagedIconsUpdate;
    }
    
    public Delayable<InventoryPage> getUpdateDelay() {
        return this.updateDelay;
    }
    
    @Override
    public FrameIterationHandler getFrameIterationHandler() {
        return this.frameIterationHandler;
    }
    
    @Override
    public Delayable<InventoryPage> getCacheHandler() {
        return this.cacheHandler;
    }
}
