// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.eventbus;

public interface Cancellable
{
    boolean cancelled();
    
    void cancelled(final boolean cancelled);
    
    public abstract static class Impl implements Cancellable
    {
        protected boolean cancelled;
        
        @Override
        public boolean cancelled() {
            return this.cancelled;
        }
        
        @Override
        public void cancelled(final boolean cancelled) {
            this.cancelled = cancelled;
        }
    }
}
