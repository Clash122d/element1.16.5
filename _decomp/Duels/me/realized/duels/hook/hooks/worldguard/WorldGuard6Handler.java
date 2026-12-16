// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks.worldguard;

import java.util.Iterator;
import org.bukkit.Location;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import java.util.Collection;
import org.bukkit.entity.Player;

public class WorldGuard6Handler implements WorldGuardHandler
{
    @Override
    public String findRegion(final Player player, final Collection<String> regions) {
        final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(player.getWorld()));
        if (regionManager == null) {
            throw new NullPointerException();
        }
        final Location location = player.getLocation();
        for (final ProtectedRegion region : regionManager.getApplicableRegions(BlockVector3.at(location.getBlockX(), location.getBlockY(), location.getBlockZ()))) {
            if (regions.contains(region.getId())) {
                return region.getId();
            }
        }
        return null;
    }
}
