// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.frames;

import ru.boomearo.menuinv.api.InventoryLocation;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.Delayable;
import ru.boomearo.menuinv.api.frames.iteration.FrameIterationHandler;

public class FramedIconsTemplate extends Frame
{
    protected final FramedIconsHandlerFactory iconsFactory;
    protected final FrameIterationHandler iterationHandler;
    protected final Delayable<InventoryPage> cacheHandler;
    
    public FramedIconsTemplate(final String name, final InventoryLocation first, final InventoryLocation second, final FramedIconsHandlerFactory iconsFactory, final FrameIterationHandler iterationHandler, final Delayable<InventoryPage> cacheHandler) {
        super(name, first, second);
        this.iconsFactory = iconsFactory;
        this.iterationHandler = iterationHandler;
        this.cacheHandler = cacheHandler;
    }
    
    public FramedIconsTemplate(final String name, final InventoryLocation first, final int width, final int height, final FramedIconsHandlerFactory iconsFactory, final FrameIterationHandler iterationHandler, final Delayable<InventoryPage> cacheHandler) {
        super(name, first, width, height);
        this.iconsFactory = iconsFactory;
        this.iterationHandler = iterationHandler;
        this.cacheHandler = cacheHandler;
    }
    
    public FramedIconsHandlerFactory getIconsFactory() {
        return this.iconsFactory;
    }
    
    public FrameIterationHandler getIterationHandler() {
        return this.iterationHandler;
    }
    
    public Delayable<InventoryPage> getCacheHandler() {
        return this.cacheHandler;
    }
}
