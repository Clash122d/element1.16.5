// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api.events;

import net.ess3.api.IUser;
import com.earth2me.essentials.CommandSource;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class TPARequestEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final CommandSource requester;
    private final IUser target;
    private boolean cancelled;
    private boolean requestToTPAHere;
    
    public TPARequestEvent(final CommandSource requester, final IUser target, final boolean tpaHere) {
        this.cancelled = false;
        this.requester = requester;
        this.target = target;
        this.requestToTPAHere = tpaHere;
    }
    
    public static HandlerList getHandlerList() {
        return TPARequestEvent.handlers;
    }
    
    public CommandSource getRequester() {
        return this.requester;
    }
    
    public IUser getTarget() {
        return this.target;
    }
    
    public boolean isTeleportHere() {
        return this.requestToTPAHere;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public HandlerList getHandlers() {
        return TPARequestEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
