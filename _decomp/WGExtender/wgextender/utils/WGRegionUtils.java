// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.utils;

import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.BooleanFlag;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import org.bukkit.Location;
import com.sk89q.worldguard.bukkit.BukkitWorldConfiguration;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.protection.managers.RegionManager;
import org.bukkit.World;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.internal.platform.WorldGuardPlatform;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.LocalPlayer;
import org.bukkit.entity.Player;
import com.sk89q.worldguard.protection.regions.RegionQuery;

public class WGRegionUtils
{
    public static final RegionQuery REGION_QUERY;
    
    public static LocalPlayer wrapPlayer(final Player player) {
        return WorldGuardPlugin.inst().wrapPlayer(player);
    }
    
    public static WorldGuardPlatform getPlatform() {
        return WorldGuard.getInstance().getPlatform();
    }
    
    public static RegionContainer getRegionContainer() {
        return getPlatform().getRegionContainer();
    }
    
    public static RegionManager getRegionManager(final World world) {
        return getRegionContainer().get(BukkitAdapter.adapt(world));
    }
    
    public static BukkitWorldConfiguration getWorldConfig(final World world) {
        return (BukkitWorldConfiguration)getPlatform().getGlobalStateManager().get(BukkitAdapter.adapt(world));
    }
    
    public static BukkitWorldConfiguration getWorldConfig(final Player player) {
        return getWorldConfig(player.getWorld());
    }
    
    public static boolean canBypassProtection(final Player player) {
        return getPlatform().getSessionManager().hasBypass(wrapPlayer(player), BukkitAdapter.adapt(player.getWorld()));
    }
    
    public static boolean isInWGRegion(final Location location) {
        return getRegionsAt(location).size() > 0;
    }
    
    public static boolean isInTheSameRegionOrWild(final Location location1, final Location location2) {
        return getRegionsAt(location1).getRegions().equals(getRegionsAt(location2).getRegions());
    }
    
    public static boolean isInTheSameRegion(final Location location1, final Location location2) {
        final ApplicableRegionSet ars1 = getRegionsAt(location1);
        final ApplicableRegionSet ars2 = getRegionsAt(location2);
        return ars1.size() > 0 && ars1.getRegions().equals(ars2.getRegions());
    }
    
    public static boolean canBuild(final Player player, final Location location) {
        return isFlagAllows(player, location, Flags.BUILD);
    }
    
    public static boolean isFlagAllows(final Player player, final Location location, final StateFlag flag) {
        return WGRegionUtils.REGION_QUERY.testState(BukkitAdapter.adapt(location), WorldGuardPlugin.inst().wrapPlayer(player), new StateFlag[] { flag });
    }
    
    public static boolean isFlagTrue(final Location location, final BooleanFlag flag) {
        final Boolean bool = (Boolean)WGRegionUtils.REGION_QUERY.queryValue(BukkitAdapter.adapt(location), (LocalPlayer)null, (Flag)flag);
        return bool != null && bool;
    }
    
    public static ApplicableRegionSet getRegionsAt(final Location location) {
        return WGRegionUtils.REGION_QUERY.getApplicableRegions(BukkitAdapter.adapt(location));
    }
    
    static {
        REGION_QUERY = getRegionContainer().createQuery();
    }
}
