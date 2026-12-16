// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.destination;

import org.bukkit.util.Vector;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.java.JavaPlugin;
import com.onarandombox.MultiverseCore.api.MVDestination;

public class PlayerDestination implements MVDestination
{
    private String player;
    private boolean isValid;
    private JavaPlugin plugin;
    
    @Override
    public String getIdentifier() {
        return "pl";
    }
    
    @Override
    public boolean isThisType(final JavaPlugin plugin, final String destination) {
        final String[] items = destination.split(":");
        return items.length == 2 && items[0].equalsIgnoreCase("pl");
    }
    
    @Override
    public Location getLocation(final Entity e) {
        final Player p = this.plugin.getServer().getPlayer(this.player);
        Player plLoc = null;
        if (e instanceof Player) {
            plLoc = (Player)e;
        }
        else if (e.getPassenger() instanceof Player) {
            plLoc = (Player)e.getPassenger();
        }
        if (p != null && plLoc != null) {
            return p.getLocation();
        }
        return null;
    }
    
    @Override
    public boolean isValid() {
        return this.isValid;
    }
    
    @Override
    public void setDestination(final JavaPlugin plugin, final String destination) {
        final String[] items = destination.split(":");
        if (items.length != 2) {
            this.isValid = false;
        }
        if (!items[0].equalsIgnoreCase("pl")) {
            this.isValid = false;
        }
        this.isValid = true;
        this.player = items[1];
        this.plugin = plugin;
    }
    
    @Override
    public String getType() {
        return "Player";
    }
    
    @Override
    public String getName() {
        return this.player;
    }
    
    @Override
    public String toString() {
        return "pl:" + this.player;
    }
    
    @Override
    public String getRequiredPermission() {
        return "";
    }
    
    @Override
    public Vector getVelocity() {
        return new Vector(0, 0, 0);
    }
    
    @Override
    public boolean useSafeTeleporter() {
        return true;
    }
}
