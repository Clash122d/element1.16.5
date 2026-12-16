// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.frames;

import ru.boomearo.menuinv.api.icon.scrolls.ScrollType;

public interface PagedIcons
{
    int getCurrentPage();
    
    int getMaxPage();
    
    boolean setCurrentPage(final int p0);
    
    boolean nextPage();
    
    boolean previouslyPage();
    
    boolean scrollPage(final ScrollType p0);
    
    void resetChanges();
    
    void forceUpdate();
}
