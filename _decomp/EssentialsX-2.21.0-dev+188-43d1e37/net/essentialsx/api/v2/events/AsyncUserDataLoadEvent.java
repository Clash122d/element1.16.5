// 
// Decompiled by Procyon v0.6.0
// 

package net.essentialsx.api.v2.events;

import net.ess3.api.IUser;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class AsyncUserDataLoadEvent extends Event
{
    private static final HandlerList handlers;
    private final IUser user;
    private final String joinMessage;
    
    public AsyncUserDataLoadEvent(final IUser user, final String joinMessage) {
        super(true);
        this.user = user;
        this.joinMessage = joinMessage;
    }
    
    public IUser getUser() {
        return this.user;
    }
    
    public String getJoinMessage() {
        return this.joinMessage;
    }
    
    public HandlerList getHandlers() {
        return AsyncUserDataLoadEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return AsyncUserDataLoadEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
