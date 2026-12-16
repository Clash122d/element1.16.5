// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.events;

import main.java.me.dniym.enums.Protections;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class IllegalStackLogEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancelled;
    private String message;
    private Protections protection;
    
    public IllegalStackLogEvent(final String message, final Protections prot) {
        this.cancelled = false;
        this.message = "";
        this.protection = null;
        this.setMessage(message);
        this.setProtection(prot);
    }
    
    public static HandlerList getHandlerList() {
        return IllegalStackLogEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public HandlerList getHandlers() {
        return IllegalStackLogEvent.handlers;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public void setMessage(final String message) {
        this.message = message;
    }
    
    public Protections getProtection() {
        return this.protection;
    }
    
    public void setProtection(final Protections protection) {
        this.protection = protection;
    }
    
    static {
        handlers = new HandlerList();
    }
}
