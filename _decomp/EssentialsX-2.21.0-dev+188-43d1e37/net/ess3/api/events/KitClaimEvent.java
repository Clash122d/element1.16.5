// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api.events;

import org.bukkit.Bukkit;
import net.ess3.api.IUser;
import com.earth2me.essentials.Kit;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KitClaimEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Kit kit;
    private final IUser user;
    private boolean cancelled;
    
    public KitClaimEvent(final IUser user, final Kit kit) {
        super(!Bukkit.getServer().isPrimaryThread());
        this.user = user;
        this.kit = kit;
    }
    
    public static HandlerList getHandlerList() {
        return KitClaimEvent.handlers;
    }
    
    public IUser getUser() {
        return this.user;
    }
    
    public Kit getKit() {
        return this.kit;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public HandlerList getHandlers() {
        return KitClaimEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
