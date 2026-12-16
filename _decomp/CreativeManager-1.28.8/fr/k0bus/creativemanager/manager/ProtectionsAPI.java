// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.manager;

import me.angeschossen.lands.api.land.Land;
import java.util.Iterator;
import java.util.Collection;
import org.bukkit.Material;
import me.ryanhamshire.GriefPrevention.Claim;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import me.ryanhamshire.GriefPrevention.GriefPrevention;
import me.angeschossen.lands.api.integration.LandsIntegration;
import fr.k0bus.creativemanager.CreativeManager;

public class ProtectionsAPI
{
    CreativeManager plugin;
    LandsIntegration lands;
    GriefPrevention griefPrevention;
    
    public ProtectionsAPI(final CreativeManager plugin) {
        this.plugin = plugin;
        this.lands = plugin.getLandsIntegration();
        this.griefPrevention = plugin.getGriefPrevention();
    }
    
    public boolean isMember(final Player player, final Location location) {
        return true;
    }
    
    public boolean WG(final Player player, final Location location) {
        return false;
    }
    
    public boolean GP(final Player player, final Location location) {
        if (this.griefPrevention == null) {
            return false;
        }
        final Collection<Claim> claims = this.griefPrevention.dataStore.getClaims(location.getChunk().getX(), location.getChunk().getZ());
        for (final Claim claim : claims) {
            if (claim.allowBuild(player, (Material)null) != null) {
                return true;
            }
        }
        return false;
    }
    
    public boolean Lands(final Player player, final Location location) {
        final Land land = this.lands.getLand(location);
        return land != null && land.getTrustedPlayer(player.getUniqueId()) != null;
    }
}
