// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.event;

import org.bukkit.event.Event;

public abstract class DecentHologramsEvent extends Event
{
    protected DecentHologramsEvent() {
    }
    
    protected DecentHologramsEvent(final boolean isAsync) {
        super(isAsync);
    }
}
