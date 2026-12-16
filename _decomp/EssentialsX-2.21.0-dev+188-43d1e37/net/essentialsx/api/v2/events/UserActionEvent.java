// 
// Decompiled by Procyon v0.6.0
// 

package net.essentialsx.api.v2.events;

import org.bukkit.entity.Player;
import java.util.Collection;
import net.ess3.api.IUser;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class UserActionEvent extends Event
{
    private static final HandlerList handlers;
    private final IUser user;
    private final String message;
    private final Collection<Player> recipients;
    
    public UserActionEvent(final IUser user, final String message, final Collection<Player> recipients) {
        this.user = user;
        this.message = message;
        this.recipients = recipients;
    }
    
    public IUser getUser() {
        return this.user;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public Collection<Player> getRecipients() {
        return this.recipients;
    }
    
    public HandlerList getHandlers() {
        return UserActionEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return UserActionEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
