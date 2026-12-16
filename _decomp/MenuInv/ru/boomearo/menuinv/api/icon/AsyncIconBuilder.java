// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon;

import ru.boomearo.menuinv.api.Delayable;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.InfinityUpdateDelay;
import com.google.common.base.Preconditions;
import java.util.concurrent.ForkJoinPool;
import ru.boomearo.menuinv.api.AsyncResetHandler;
import java.util.concurrent.ExecutorService;

public class AsyncIconBuilder implements ElementBuilder
{
    private ExecutorService executorService;
    private ElementBuilder loadedIconBuilder;
    private ElementBuilder loadingIconBuilder;
    private AsyncResetHandler asyncResetHandler;
    
    public AsyncIconBuilder() {
        this.executorService = ForkJoinPool.commonPool();
        this.loadedIconBuilder = new IconBuilder();
        this.loadingIconBuilder = new IconBuilder();
        this.asyncResetHandler = ((page, force) -> force);
    }
    
    public AsyncIconBuilder setExecutorService(final ExecutorService executorService) {
        Preconditions.checkArgument(executorService != null, (Object)"executorService is null!");
        this.executorService = executorService;
        return this;
    }
    
    public AsyncIconBuilder setLoadedIcon(final ElementBuilder elementBuilder) {
        Preconditions.checkArgument(elementBuilder != null, (Object)"ElementBuilder is null!");
        this.loadedIconBuilder = elementBuilder;
        return this;
    }
    
    public AsyncIconBuilder setImmutableLoadedIcon(final ElementBuilder elementBuilder) {
        if (elementBuilder instanceof ElementBuilderUpdatable) {
            final ElementBuilderUpdatable<?> elementBuilderUpdatable = (ElementBuilderUpdatable<?>)elementBuilder;
            elementBuilderUpdatable.setUpdateDelay(new InfinityUpdateDelay<InventoryPage>(true));
        }
        return this.setLoadedIcon(elementBuilder);
    }
    
    public AsyncIconBuilder setLoadingIcon(final ElementBuilder elementBuilder) {
        Preconditions.checkArgument(elementBuilder != null, (Object)"iconBuilder is null!");
        this.loadingIconBuilder = elementBuilder;
        return this;
    }
    
    public AsyncIconBuilder setImmutableLoadingIcon(final ElementBuilder elementBuilder) {
        if (elementBuilder instanceof ElementBuilderUpdatable) {
            final ElementBuilderUpdatable<?> elementBuilderUpdatable = (ElementBuilderUpdatable<?>)elementBuilder;
            elementBuilderUpdatable.setUpdateDelay(new InfinityUpdateDelay<InventoryPage>(true));
        }
        return this.setLoadingIcon(elementBuilder);
    }
    
    public AsyncIconBuilder setAsyncIconResetHandler(final AsyncResetHandler asyncResetHandler) {
        Preconditions.checkArgument(asyncResetHandler != null, (Object)"asyncIconResetHandler is null!");
        this.asyncResetHandler = asyncResetHandler;
        return this;
    }
    
    @Override
    public IconHandlerFactory build() {
        return () -> new AsyncIconHandler(this.executorService, this.loadedIconBuilder.build().create(), this.loadingIconBuilder.build().create(), this.asyncResetHandler);
    }
}
