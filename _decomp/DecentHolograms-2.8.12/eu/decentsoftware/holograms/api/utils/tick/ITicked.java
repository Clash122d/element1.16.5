// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.tick;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;

public interface ITicked
{
    String getId();
    
    void tick();
    
    long getInterval();
    
    default boolean shouldTick(final long tick) {
        return tick % this.getInterval() == 0L;
    }
    
    default void register() {
        DecentHologramsAPI.get().getTicker().register(this);
    }
    
    default void unregister() {
        DecentHologramsAPI.get().getTicker().unregister(this.getId());
    }
}
