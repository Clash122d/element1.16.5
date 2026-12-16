// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.menu.paginated;

import javax.annotation.Nonnull;

public final class PageInfo
{
    private final int current;
    private final int size;
    
    @Nonnull
    public static PageInfo create(final int current, final int size) {
        return new PageInfo(current, size);
    }
    
    private PageInfo(final int current, final int size) {
        this.current = current;
        this.size = size;
    }
    
    public int getCurrent() {
        return this.current;
    }
    
    public int getSize() {
        return this.size;
    }
}
