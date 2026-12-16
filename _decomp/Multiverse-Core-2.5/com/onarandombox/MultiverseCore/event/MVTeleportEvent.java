// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.event;

import org.bukkit.Location;
import org.bukkit.event.HandlerList;
import com.onarandombox.MultiverseCore.api.MVDestination;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class MVTeleportEvent extends Event implements Cancellable
{
    private Player teleportee;
    private CommandSender teleporter;
    private MVDestination dest;
    private boolean useSafeTeleport;
    private boolean isCancelled;
    private static final HandlerList HANDLERS;
    
    static {
        HANDLERS = new HandlerList();
    }
    
    public MVTeleportEvent(final MVDestination dest, final Player teleportee, final CommandSender teleporter, final boolean safeTeleport) {
        this.teleportee = teleportee;
        this.teleporter = teleporter;
        this.dest = dest;
        this.useSafeTeleport = safeTeleport;
    }
    
    public HandlerList getHandlers() {
        return MVTeleportEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return MVTeleportEvent.HANDLERS;
    }
    
    public Player getTeleportee() {
        return this.teleportee;
    }
    
    public Location getFrom() {
        return this.teleportee.getLocation();
    }
    
    public CommandSender getTeleporter() {
        return this.teleporter;
    }
    
    public MVDestination getDestination() {
        return this.dest;
    }
    
    public boolean isUsingSafeTTeleporter() {
        return this.useSafeTeleport;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.isCancelled = cancel;
    }
}
