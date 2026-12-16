// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.internal.exception.events;

import com.google.common.base.Preconditions;
import org.bukkit.Bukkit;
import me.lucko.helper.internal.exception.InternalException;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class HelperExceptionEvent extends Event
{
    private static final HandlerList handlers;
    private final InternalException exception;
    
    public HelperExceptionEvent(final InternalException exception) {
        super(!Bukkit.isPrimaryThread());
        this.exception = (InternalException)Preconditions.checkNotNull((Object)exception, (Object)"exception");
    }
    
    public InternalException getException() {
        return this.exception;
    }
    
    public HandlerList getHandlers() {
        return HelperExceptionEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return HelperExceptionEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
