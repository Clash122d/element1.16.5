// 
// Decompiled by Procyon v0.6.0
// 

package net.essentialsx.api.v2.events;

import org.bukkit.Location;
import net.ess3.api.IUser;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class WarpModifyEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final IUser user;
    private final String warpName;
    private final Location oldLocation;
    private final Location newLocation;
    private final WarpModifyCause cause;
    private boolean cancelled;
    
    public WarpModifyEvent(final IUser user, final String warpName, final Location oldLocation, final Location newLocation, final WarpModifyCause cause) {
        this.user = user;
        this.warpName = warpName;
        this.oldLocation = oldLocation;
        this.newLocation = newLocation;
        this.cause = cause;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public IUser getUser() {
        return this.user;
    }
    
    public WarpModifyCause getCause() {
        return this.cause;
    }
    
    public String getWarpName() {
        return this.warpName;
    }
    
    public Location getOldLocation() {
        return this.oldLocation;
    }
    
    public Location getNewLocation() {
        return this.newLocation;
    }
    
    public HandlerList getHandlers() {
        return WarpModifyEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return WarpModifyEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
    
    public enum WarpModifyCause
    {
        UPDATE, 
        CREATE, 
        DELETE;
    }
}
