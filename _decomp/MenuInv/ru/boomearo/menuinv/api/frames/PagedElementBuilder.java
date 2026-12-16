// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.frames;

import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.Delayable;
import ru.boomearo.menuinv.api.frames.iteration.FrameIterationHandler;

public interface PagedElementBuilder
{
    FramedIconsHandlerFactory build();
    
    PagedElementBuilder setFrameIterationHandler(final FrameIterationHandler p0);
    
    FrameIterationHandler getFrameIterationHandler();
    
    PagedElementBuilder setCacheHandler(final Delayable<InventoryPage> p0);
    
    Delayable<InventoryPage> getCacheHandler();
}
