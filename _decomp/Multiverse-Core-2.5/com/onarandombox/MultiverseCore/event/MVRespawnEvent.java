// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.event;

import org.bukkit.event.HandlerList;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

public class MVRespawnEvent extends Event
{
    private Player player;
    private Location location;
    private String respawnMethod;
    private static final HandlerList HANDLERS;
    
    static {
        HANDLERS = new HandlerList();
    }
    
    public MVRespawnEvent(final Location spawningAt, final Player p, final String respawnMethod) {
        this.player = p;
        this.location = spawningAt;
        this.respawnMethod = respawnMethod;
    }
    
    public HandlerList getHandlers() {
        return MVRespawnEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return MVRespawnEvent.HANDLERS;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public String getRespawnMethod() {
        return this.respawnMethod;
    }
    
    public Location getPlayersRespawnLocation() {
        return this.location;
    }
    
    public void setRespawnLocation(final Location l) {
        this.location = l;
    }
}
