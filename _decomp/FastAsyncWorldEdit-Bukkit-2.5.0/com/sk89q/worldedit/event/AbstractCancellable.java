// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.event;

public abstract class AbstractCancellable extends Event implements Cancellable
{
    private boolean cancelled;
    
    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    @Override
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
}
