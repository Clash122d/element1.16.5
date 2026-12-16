// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.event;

import org.bukkit.event.HandlerList;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class MVPlayerTouchedPortalEvent extends Event implements Cancellable
{
    private Player p;
    private Location l;
    private boolean isCancelled;
    private boolean canUse;
    private static final HandlerList HANDLERS;
    
    static {
        HANDLERS = new HandlerList();
    }
    
    public MVPlayerTouchedPortalEvent(final Player p, final Location l) {
        this.canUse = true;
        this.p = p;
        this.l = l;
    }
    
    public HandlerList getHandlers() {
        return MVPlayerTouchedPortalEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return MVPlayerTouchedPortalEvent.HANDLERS;
    }
    
    public Location getBlockTouched() {
        return this.l;
    }
    
    public Player getPlayer() {
        return this.p;
    }
    
    public boolean canUseThisPortal() {
        return this.canUse;
    }
    
    public void setCanUseThisPortal(final boolean canUse) {
        this.canUse = canUse;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean b) {
        this.isCancelled = b;
    }
}
