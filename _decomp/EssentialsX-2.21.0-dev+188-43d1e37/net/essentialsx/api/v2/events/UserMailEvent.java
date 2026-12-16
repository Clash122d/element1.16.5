// 
// Decompiled by Procyon v0.6.0
// 

package net.essentialsx.api.v2.events;

import org.bukkit.Bukkit;
import net.essentialsx.api.v2.services.mail.MailMessage;
import net.ess3.api.IUser;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class UserMailEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final IUser recipient;
    private final MailMessage message;
    private boolean canceled;
    
    public UserMailEvent(final IUser recipient, final MailMessage message) {
        super(!Bukkit.isPrimaryThread());
        this.recipient = recipient;
        this.message = message;
    }
    
    public IUser getRecipient() {
        return this.recipient;
    }
    
    public MailMessage getMessage() {
        return this.message;
    }
    
    public void setCancelled(final boolean cancel) {
        this.canceled = cancel;
    }
    
    public boolean isCancelled() {
        return this.canceled;
    }
    
    public HandlerList getHandlers() {
        return UserMailEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return UserMailEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
