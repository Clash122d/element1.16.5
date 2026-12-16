// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api.events;

import org.bukkit.Location;
import net.ess3.api.IUser;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class UserTeleportHomeEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final IUser user;
    private final String homeName;
    private final Location target;
    private final HomeType homeType;
    private boolean cancelled;
    
    public UserTeleportHomeEvent(final IUser user, final String homeName, final Location target, final HomeType homeType) {
        this.cancelled = false;
        this.user = user;
        this.homeName = homeName;
        this.target = target;
        this.homeType = homeType;
    }
    
    public static HandlerList getHandlerList() {
        return UserTeleportHomeEvent.handlers;
    }
    
    public IUser getUser() {
        return this.user;
    }
    
    public String getHomeName() {
        return this.homeName;
    }
    
    public Location getHomeLocation() {
        return this.target;
    }
    
    public HomeType getHomeType() {
        return this.homeType;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public HandlerList getHandlers() {
        return UserTeleportHomeEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
    
    public enum HomeType
    {
        HOME, 
        BED, 
        SPAWN;
    }
}
