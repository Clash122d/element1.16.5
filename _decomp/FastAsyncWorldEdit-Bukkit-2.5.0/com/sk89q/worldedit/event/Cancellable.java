// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.event;

public interface Cancellable
{
    boolean isCancelled();
    
    void setCancelled(final boolean cancelled);
}
