// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.frames;

import ru.boomearo.menuinv.api.InfinityUpdateDelay;
import com.google.common.base.Preconditions;
import java.time.Duration;
import ru.boomearo.menuinv.api.frames.iteration.DefaultIterationHandlerImpl;
import java.util.concurrent.ForkJoinPool;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.Delayable;
import ru.boomearo.menuinv.api.frames.iteration.FrameIterationHandler;
import ru.boomearo.menuinv.api.AsyncResetHandler;
import java.util.concurrent.ExecutorService;

public class AsyncPagedIconsBuilder implements PagedElementBuilder
{
    private ExecutorService executorService;
    private PagedIconsBuilder loadedPagedIconsBuilder;
    private PagedIconsBuilder loadingPagedIconsBuilder;
    private AsyncResetHandler asyncResetHandler;
    private FrameIterationHandler frameIterationHandler;
    private Delayable<InventoryPage> cacheHandler;
    
    public AsyncPagedIconsBuilder() {
        this.executorService = ForkJoinPool.commonPool();
        this.loadedPagedIconsBuilder = new PagedIconsBuilder();
        this.loadingPagedIconsBuilder = new PagedIconsBuilder();
        this.asyncResetHandler = ((page, force) -> force);
        this.frameIterationHandler = DefaultIterationHandlerImpl.DEFAULT;
        this.cacheHandler = ((page, force) -> Duration.ZERO);
    }
    
    public AsyncPagedIconsBuilder setExecutorService(final ExecutorService executorService) {
        Preconditions.checkArgument(executorService != null, (Object)"executorService is null!");
        this.executorService = executorService;
        return this;
    }
    
    public AsyncPagedIconsBuilder setLoadedPagedIcons(final PagedIconsBuilder loadedPagedIcons) {
        Preconditions.checkArgument(loadedPagedIcons != null, (Object)"loadedPagedIcons is null!");
        this.loadedPagedIconsBuilder = loadedPagedIcons;
        return this;
    }
    
    public AsyncPagedIconsBuilder setImmutableLoadedPagedIcons(final PagedIconsBuilder loadedPagedIcons) {
        Preconditions.checkArgument(loadedPagedIcons != null, (Object)"loadedPagedIcons is null!");
        loadedPagedIcons.setUpdateDelay((Delayable<InventoryPage>)new InfinityUpdateDelay<InventoryPage>(true));
        loadedPagedIcons.setCacheHandler((Delayable<InventoryPage>)new InfinityUpdateDelay<InventoryPage>(true));
        this.loadedPagedIconsBuilder = loadedPagedIcons;
        return this;
    }
    
    public AsyncPagedIconsBuilder setLoadingPagedIcons(final PagedIconsBuilder loadingPagedIcons) {
        Preconditions.checkArgument(loadingPagedIcons != null, (Object)"loadingPagedIcons is null!");
        this.loadingPagedIconsBuilder = loadingPagedIcons;
        return this;
    }
    
    public AsyncPagedIconsBuilder setImmutableLoadingPagedIcons(final PagedIconsBuilder loadingPagedIcons) {
        Preconditions.checkArgument(loadingPagedIcons != null, (Object)"loadingPagedIcons is null!");
        loadingPagedIcons.setUpdateDelay((Delayable<InventoryPage>)new InfinityUpdateDelay<InventoryPage>(true));
        loadingPagedIcons.setCacheHandler((Delayable<InventoryPage>)new InfinityUpdateDelay<InventoryPage>(true));
        this.loadingPagedIconsBuilder = loadingPagedIcons;
        return this;
    }
    
    public AsyncPagedIconsBuilder setAsyncIconResetHandler(final AsyncResetHandler asyncResetHandler) {
        Preconditions.checkArgument(asyncResetHandler != null, (Object)"asyncIconResetHandler is null!");
        this.asyncResetHandler = asyncResetHandler;
        return this;
    }
    
    @Override
    public AsyncPagedIconsBuilder setFrameIterationHandler(final FrameIterationHandler frameIterationHandler) {
        Preconditions.checkArgument(frameIterationHandler != null, (Object)"frameIterationHandler is null!");
        this.frameIterationHandler = frameIterationHandler;
        return this;
    }
    
    @Override
    public AsyncPagedIconsBuilder setCacheHandler(final Delayable<InventoryPage> cacheHandler) {
        Preconditions.checkArgument(cacheHandler != null, (Object)"cacheHandler is null!");
        this.cacheHandler = cacheHandler;
        return this;
    }
    
    @Override
    public FramedIconsHandlerFactory build() {
        return () -> new AsyncFramedIconsHandler(this.executorService, this.loadedPagedIconsBuilder.build().create(), this.loadingPagedIconsBuilder.build().create(), this.asyncResetHandler);
    }
    
    public ExecutorService getExecutorService() {
        return this.executorService;
    }
    
    public PagedIconsBuilder getLoadedPagedIconsBuilder() {
        return this.loadedPagedIconsBuilder;
    }
    
    public PagedIconsBuilder getLoadingPagedIconsBuilder() {
        return this.loadingPagedIconsBuilder;
    }
    
    public AsyncResetHandler getAsyncResetHandler() {
        return this.asyncResetHandler;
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
