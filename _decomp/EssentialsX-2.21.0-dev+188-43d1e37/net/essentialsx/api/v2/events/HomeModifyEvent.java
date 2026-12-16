// 
// Decompiled by Procyon v0.6.0
// 

package net.essentialsx.api.v2.events;

import org.bukkit.Location;
import net.ess3.api.IUser;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class HomeModifyEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final IUser user;
    private final IUser homeOwner;
    private final Location newLocation;
    private final Location oldLocation;
    private final String newName;
    private final String oldName;
    private final HomeModifyCause cause;
    private boolean canceled;
    
    public HomeModifyEvent(final IUser user, final IUser homeOwner, final String name, final Location location, final boolean create) {
        this(user, homeOwner, create ? location : null, create ? null : location, create ? name : null, create ? null : name, create ? HomeModifyCause.CREATE : HomeModifyCause.DELETE);
    }
    
    public HomeModifyEvent(final IUser user, final IUser homeOwner, final String oldName, final String newName, final Location location) {
        this(user, homeOwner, location, location, newName, oldName, HomeModifyCause.RENAME);
    }
    
    public HomeModifyEvent(final IUser user, final IUser homeOwner, final String name, final Location oldLocation, final Location newLocation) {
        this(user, homeOwner, newLocation, oldLocation, name, name, HomeModifyCause.UPDATE);
    }
    
    public HomeModifyEvent(final IUser user, final IUser homeOwner, final Location newLocation, final Location oldLocation, final String newName, final String oldName, final HomeModifyCause cause) {
        this.canceled = false;
        this.user = user;
        this.homeOwner = homeOwner;
        this.newLocation = newLocation;
        this.oldLocation = oldLocation;
        this.newName = newName;
        this.oldName = oldName;
        this.cause = cause;
    }
    
    public IUser getUser() {
        return this.user;
    }
    
    public IUser getHomeOwner() {
        return this.homeOwner;
    }
    
    public Location getNewLocation() {
        return this.newLocation;
    }
    
    public Location getOldLocation() {
        return this.oldLocation;
    }
    
    public String getNewName() {
        return this.newName;
    }
    
    public String getOldName() {
        return this.oldName;
    }
    
    public HomeModifyCause getCause() {
        return this.cause;
    }
    
    public void setCancelled(final boolean cancel) {
        this.canceled = cancel;
    }
    
    public boolean isCancelled() {
        return this.canceled;
    }
    
    public HandlerList getHandlers() {
        return HomeModifyEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return HomeModifyEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
    
    public enum HomeModifyCause
    {
        CREATE, 
        DELETE, 
        RENAME, 
        UPDATE;
    }
}
