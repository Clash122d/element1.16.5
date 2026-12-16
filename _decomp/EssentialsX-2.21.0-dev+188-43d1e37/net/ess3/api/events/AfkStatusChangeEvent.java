// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api.events;

import net.ess3.api.IUser;
import org.bukkit.event.HandlerList;

public class AfkStatusChangeEvent extends StatusChangeEvent
{
    private static final HandlerList handlers;
    private final Cause cause;
    
    @Deprecated
    public AfkStatusChangeEvent(final IUser affected, final boolean value) {
        this(affected, value, Cause.UNKNOWN);
    }
    
    public AfkStatusChangeEvent(final IUser affected, final boolean value, final Cause cause) {
        super(affected, affected, value);
        this.cause = cause;
    }
    
    public Cause getCause() {
        return this.cause;
    }
    
    public HandlerList getHandlers() {
        return AfkStatusChangeEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return AfkStatusChangeEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
    
    public enum Cause
    {
        ACTIVITY, 
        MOVE, 
        INTERACT, 
        COMMAND, 
        JOIN, 
        CHAT, 
        QUIT, 
        UNKNOWN;
    }
}
