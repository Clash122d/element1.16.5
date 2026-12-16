// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.frames;

import ru.boomearo.menuinv.api.InventoryLocation;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.Delayable;
import ru.boomearo.menuinv.api.frames.iteration.FrameIterationHandler;

public class FramedIcons extends Frame
{
    protected final FramedIconsHandler iconsHandler;
    protected final FrameIterationHandler iterationHandler;
    protected final Delayable<InventoryPage> cacheHandler;
    
    public FramedIcons(final String name, final InventoryLocation first, final InventoryLocation second, final FramedIconsHandler iconsHandler, final FrameIterationHandler iterationHandler, final Delayable<InventoryPage> cacheHandler) {
        super(name, first, second);
        this.iconsHandler = iconsHandler;
        this.iterationHandler = iterationHandler;
        this.cacheHandler = cacheHandler;
    }
    
    public FramedIconsHandler getIconsHandler() {
        return this.iconsHandler;
    }
    
    public FrameIterationHandler getIterationHandler() {
        return this.iterationHandler;
    }
    
    public Delayable<InventoryPage> getCacheHandler() {
        return this.cacheHandler;
    }
}
