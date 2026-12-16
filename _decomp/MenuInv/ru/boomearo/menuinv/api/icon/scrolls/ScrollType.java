// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon.scrolls;

public enum ScrollType
{
    NEXT {
        @Override
        public int getNextPage(final int currentPage) {
            return currentPage + 1;
        }
    }, 
    PREVIOUSLY {
        @Override
        public int getNextPage(final int currentPage) {
            return currentPage - 1;
        }
    };
    
    public abstract int getNextPage(final int p0);
}
