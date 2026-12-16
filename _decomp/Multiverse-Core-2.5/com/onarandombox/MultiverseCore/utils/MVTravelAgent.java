// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import com.onarandombox.MultiverseCore.api.SafeTTeleporter;
import org.bukkit.entity.Entity;
import java.util.logging.Level;
import com.onarandombox.MultiverseCore.destination.CannonDestination;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import com.onarandombox.MultiverseCore.MultiverseCore;
import com.onarandombox.MultiverseCore.api.MVDestination;
import org.bukkit.TravelAgent;

public class MVTravelAgent implements TravelAgent
{
    private MVDestination destination;
    private MultiverseCore core;
    private Player player;
    
    public MVTravelAgent(final MultiverseCore multiverseCore, final MVDestination d, final Player p) {
        this.destination = d;
        this.core = multiverseCore;
        this.player = p;
    }
    
    public TravelAgent setSearchRadius(final int radius) {
        return (TravelAgent)this;
    }
    
    public int getSearchRadius() {
        return 0;
    }
    
    public TravelAgent setCreationRadius(final int radius) {
        return (TravelAgent)this;
    }
    
    public int getCreationRadius() {
        return 0;
    }
    
    public boolean getCanCreatePortal() {
        return false;
    }
    
    public void setCanCreatePortal(final boolean create) {
    }
    
    public Location findOrCreate(final Location location) {
        return this.getSafeLocation();
    }
    
    public Location findPortal(final Location location) {
        return this.getSafeLocation();
    }
    
    public boolean createPortal(final Location location) {
        return false;
    }
    
    private Location getSafeLocation() {
        if (this.destination instanceof CannonDestination) {
            this.core.log(Level.FINE, "Using Stock TP method. This cannon will have 0 velocity");
        }
        final SafeTTeleporter teleporter = this.core.getSafeTTeleporter();
        Location newLoc = this.destination.getLocation((Entity)this.player);
        if (this.destination.useSafeTeleporter()) {
            newLoc = teleporter.getSafeLocation((Entity)this.player, this.destination);
        }
        if (newLoc == null) {
            return this.player.getLocation();
        }
        return newLoc;
    }
}
