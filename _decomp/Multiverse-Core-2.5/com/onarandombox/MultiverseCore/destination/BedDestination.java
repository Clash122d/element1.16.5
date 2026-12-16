// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.destination;

import org.bukkit.util.Vector;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import org.bukkit.OfflinePlayer;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import com.onarandombox.MultiverseCore.MultiverseCore;
import org.bukkit.Location;
import com.onarandombox.MultiverseCore.api.MVDestination;

public class BedDestination implements MVDestination
{
    public static final String OLD_BED_STRING = "b:playerbed";
    private String playername;
    private boolean isValid;
    private Location knownBedLoc;
    private MultiverseCore plugin;
    
    public BedDestination() {
        this.playername = "";
    }
    
    @Override
    public String getIdentifier() {
        return "b";
    }
    
    @Override
    public boolean isThisType(final JavaPlugin plugin, final String destination) {
        final String[] split = destination.split(":");
        final boolean validFormat = split.length >= 1 && split.length <= 2 && split[0].equals(this.getIdentifier());
        final OfflinePlayer p = Bukkit.getOfflinePlayer(split[1]);
        final boolean validPlayer = p != null;
        if (validFormat && validPlayer) {
            this.playername = p.getName();
        }
        return this.isValid = (destination.equals("b:playerbed") || (validFormat && validPlayer));
    }
    
    @Override
    public Location getLocation(final Entity entity) {
        if (entity instanceof Player) {
            if (this.playername.isEmpty()) {
                this.knownBedLoc = this.plugin.getBlockSafety().getSafeBedSpawn(((Player)entity).getBedSpawnLocation());
            }
            else {
                this.knownBedLoc = this.plugin.getBlockSafety().getSafeBedSpawn(Bukkit.getOfflinePlayer(this.playername).getBedSpawnLocation());
            }
            if (this.knownBedLoc == null) {
                ((Player)entity).sendMessage("The bed was " + ChatColor.RED + "invalid or blocked" + ChatColor.RESET + ". Sorry.");
            }
            return this.knownBedLoc;
        }
        return null;
    }
    
    @Override
    public Vector getVelocity() {
        return new Vector();
    }
    
    @Override
    public void setDestination(final JavaPlugin plugin, final String destination) {
        this.plugin = (MultiverseCore)plugin;
    }
    
    @Override
    public boolean isValid() {
        return this.isValid;
    }
    
    @Override
    public String getType() {
        return "Bed";
    }
    
    @Override
    public String getName() {
        return "Bed";
    }
    
    @Override
    public String getRequiredPermission() {
        if (this.knownBedLoc != null) {
            return "multiverse.access." + this.knownBedLoc.getWorld().getName();
        }
        return "";
    }
    
    @Override
    public boolean useSafeTeleporter() {
        return false;
    }
    
    @Override
    public String toString() {
        return this.playername.isEmpty() ? "b:playerbed" : ("b:" + this.playername);
    }
}
