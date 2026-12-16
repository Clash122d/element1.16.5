// 
// Decompiled by Procyon v0.6.0
// 

package net.essentialsx.api.v2.events;

import org.bukkit.Location;
import net.ess3.api.IUser;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class UserTeleportSpawnEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final IUser user;
    private final IUser controller;
    private final String spawnGroup;
    private final Location target;
    private boolean cancelled;
    
    public UserTeleportSpawnEvent(final IUser user, final IUser controller, final String spawnGroup, final Location target) {
        this.cancelled = false;
        this.user = user;
        this.controller = controller;
        this.spawnGroup = spawnGroup;
        this.target = target;
    }
    
    public IUser getUser() {
        return this.user;
    }
    
    public IUser getController() {
        return this.controller;
    }
    
    public String getSpawnGroup() {
        return this.spawnGroup;
    }
    
    public Location getSpawnLocation() {
        return this.target;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public HandlerList getHandlers() {
        return UserTeleportSpawnEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return UserTeleportSpawnEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
