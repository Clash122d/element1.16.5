// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api.events;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import net.ess3.api.IUser;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class UserRandomTeleportEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final IUser user;
    private String name;
    private Location center;
    private double minRange;
    private double maxRange;
    private boolean cancelled;
    private boolean modified;
    
    public UserRandomTeleportEvent(final IUser user, final String name, final Location center, final double minRange, final double maxRange) {
        super(!Bukkit.isPrimaryThread());
        this.cancelled = false;
        this.modified = false;
        this.user = user;
        this.name = name;
        this.center = center;
        this.minRange = minRange;
        this.maxRange = maxRange;
    }
    
    public static HandlerList getHandlerList() {
        return UserRandomTeleportEvent.handlers;
    }
    
    public IUser getUser() {
        return this.user;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Location getCenter() {
        return this.center;
    }
    
    public void setCenter(final Location center) {
        if (!this.center.equals((Object)center)) {
            this.modified = true;
        }
        this.center = center;
    }
    
    public double getMinRange() {
        return this.minRange;
    }
    
    public void setMinRange(final double minRange) {
        if (this.minRange != minRange) {
            this.modified = true;
        }
        this.minRange = minRange;
    }
    
    public double getMaxRange() {
        return this.maxRange;
    }
    
    public void setMaxRange(final double maxRange) {
        if (this.maxRange != maxRange) {
            this.modified = true;
        }
        this.maxRange = maxRange;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean b) {
        this.cancelled = b;
    }
    
    public boolean isModified() {
        return this.modified;
    }
    
    public HandlerList getHandlers() {
        return UserRandomTeleportEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
