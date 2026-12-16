// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtpcooldown.utils;

import lombok.Generated;
import java.util.Iterator;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.managers.RegionManager;
import org.bukkit.Location;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.entity.Player;

public final class WorldGuardUtils
{
    public static boolean isPvpAllowed(final Player player) {
        final Location location = player.getLocation();
        final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(location.getWorld()));
        if (regionManager != null) {
            final ApplicableRegionSet set = regionManager.getApplicableRegions(BlockVector3.at(location.getBlockX(), location.getBlockY(), location.getBlockZ()));
            for (final ProtectedRegion region : set) {
                if (region.getFlag((Flag)Flags.PVP) != StateFlag.State.DENY) {
                    continue;
                }
                return false;
            }
        }
        return true;
    }
    
    @Generated
    private WorldGuardUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
