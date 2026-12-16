// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue;

public interface Trimable
{
    boolean trim(final boolean aggressive);
    
    default void recycle() {
    }
}
