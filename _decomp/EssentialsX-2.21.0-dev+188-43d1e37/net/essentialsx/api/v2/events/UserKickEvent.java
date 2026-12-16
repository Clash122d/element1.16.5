// 
// Decompiled by Procyon v0.6.0
// 

package net.essentialsx.api.v2.events;

import com.earth2me.essentials.IUser;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class UserKickEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final IUser kicked;
    private final IUser kicker;
    private String reason;
    private boolean cancelled;
    
    public UserKickEvent(final IUser kicked, final IUser kicker, final String reason) {
        this.kicked = kicked;
        this.kicker = kicker;
        this.reason = reason;
    }
    
    public IUser getKicked() {
        return this.kicked;
    }
    
    public IUser getKicker() {
        return this.kicker;
    }
    
    public String getReason() {
        return this.reason;
    }
    
    public void setReason(final String reason) {
        this.reason = reason;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public HandlerList getHandlers() {
        return UserKickEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return UserKickEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
