// 
// Decompiled by Procyon v0.6.0
// 

package net.essentialsx.api.v2.events;

import net.ess3.api.IUser;
import java.util.List;
import com.earth2me.essentials.messaging.IMessageRecipient;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class HelpopMessageSendEvent extends Event
{
    private static final HandlerList handlers;
    private final IMessageRecipient sender;
    private final List<IUser> recipients;
    private final String message;
    
    public HelpopMessageSendEvent(final IMessageRecipient sender, final List<IUser> recipients, final String message) {
        this.sender = sender;
        this.recipients = recipients;
        this.message = message;
    }
    
    public IMessageRecipient getSender() {
        return this.sender;
    }
    
    public List<IUser> getRecipients() {
        return this.recipients;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public HandlerList getHandlers() {
        return HelpopMessageSendEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return HelpopMessageSendEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
