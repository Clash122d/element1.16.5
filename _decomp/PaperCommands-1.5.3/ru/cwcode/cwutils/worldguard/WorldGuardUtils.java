// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.worldguard;

import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.FlagContext;
import com.sk89q.worldguard.protection.flags.Flags;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.World;
import com.sk89q.worldguard.protection.managers.RegionManager;
import java.util.Collections;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;
import org.bukkit.Location;
import java.util.logging.Logger;

public class WorldGuardUtils
{
    private static final Logger log;
    
    public static Set<ProtectedRegion> getRegionsAt(final Location location) {
        final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(location.getWorld()));
        return (regionManager == null) ? Collections.emptySet() : regionManager.getApplicableRegions(BukkitAdapter.asBlockVector(location)).getRegions();
    }
    
    @Deprecated
    public static boolean isInRegion(final Location location, final String region, final String world) {
        return isInRegion(location, region, location.getWorld());
    }
    
    @Deprecated
    public static boolean isInRegion(final Location location, final String region, final World world) {
        return isInRegion(location, region);
    }
    
    public static boolean isInRegion(final Location location, final String region) {
        if (location == null || region == null) {
            return false;
        }
        final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(location.getWorld()));
        final ProtectedRegion reg;
        return regionManager != null && (reg = regionManager.getRegion(region)) != null && reg.contains(BukkitAdapter.asBlockVector(location));
    }
    
    @Nullable
    public static ProtectedRegion getRegion(final String region, final String world) {
        return getRegion(region, Bukkit.getWorld(world));
    }
    
    @Nullable
    public static ProtectedRegion getRegion(final String region, final World world) {
        if (region == null || world == null) {
            return null;
        }
        final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(world));
        if (regionManager == null) {
            return null;
        }
        return regionManager.getRegion(region);
    }
    
    public static int setFlags(final ProtectedRegion region, final Map<String, String> flags) {
        final AtomicInteger applied = new AtomicInteger();
        flags.forEach((flag, value) -> {
            try {
                final Flag flagInstance = Flags.fuzzyMatchFlag(WorldGuard.getInstance().getFlagRegistry(), flag);
                final Object flagValue = flagInstance.parseInput(FlagContext.create().setInput(value).build());
                region.setFlag(flagInstance, flagValue);
                applied.getAndIncrement();
            }
            catch (final Exception e) {
                WorldGuardUtils.log.warning("Cannot parse flag %s with value %s".formatted(flag, value));
            }
            return;
        });
        return applied.get();
    }
    
    public static ProtectedCuboidRegion createRegion(final Location pos1, final Location pos2, final String name) {
        if (pos1.getWorld() != pos2.getWorld()) {
            throw new IllegalArgumentException("pos1.world != pos2.world");
        }
        final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(pos1.getWorld()));
        regionManager.removeRegion(name);
        final ProtectedCuboidRegion region = new ProtectedCuboidRegion(name, BukkitAdapter.asBlockVector(pos1), BukkitAdapter.asBlockVector(pos2));
        regionManager.addRegion((ProtectedRegion)region);
        return region;
    }
    
    static {
        log = Logger.getLogger(WorldGuardUtils.class.getName());
    }
}
