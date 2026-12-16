// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.util.worldGuard;

import org.bukkit.plugin.Plugin;
import com.sk89q.worldedit.Vector;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import com.sk89q.worldguard.protection.flags.registry.FlagConflictException;
import org.bukkit.Bukkit;
import com.sk89q.worldguard.protection.flags.Flag;
import java.util.Iterator;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.trafalcraft.antiRedstoneClock.Main;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.bukkit.RegionQuery;
import com.sk89q.worldguard.bukkit.protection.DelayedRegionOverlapAssociation;
import org.bukkit.Location;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.protection.flags.StateFlag;

class WorldGuard_6 implements IWorldGuard
{
    private static final StateFlag ANTIREDSTONECLOCK_FLAG;
    private static final WorldGuardPlugin worldGuard;
    
    @Override
    public boolean isAllowedRegion(final Location loc) {
        boolean result = false;
        if (WorldGuard_6.worldGuard != null) {
            final RegionQuery query = WorldGuard_6.worldGuard.getRegionContainer().createQuery();
            final ApplicableRegionSet set = query.getApplicableRegions(loc);
            final RegionAssociable associable = (RegionAssociable)new DelayedRegionOverlapAssociation(query, loc);
            if (!set.testState(associable, new StateFlag[] { WorldGuard_6.ANTIREDSTONECLOCK_FLAG })) {
                result = true;
            }
            else {
                final RegionManager regionManager = WorldGuard_6.worldGuard.getRegionManager(loc.getWorld());
                result = this.checkRegionFromConfigFile(loc, regionManager);
            }
        }
        return result;
    }
    
    private boolean checkRegionFromConfigFile(final Location loc, final RegionManager regionManager) {
        if (regionManager != null) {
            final ApplicableRegionSet regions = this.getRegion(regionManager, loc);
            for (final String ignoreRegion : Main.getIgnoredRegions()) {
                for (final ProtectedRegion region : regions.getRegions()) {
                    if (region.getId().equals(ignoreRegion)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    public String getVersion() {
        if (WorldGuard_6.worldGuard == null || WorldGuard_6.worldGuard.getDescription().getVersion().length() == 0) {
            return "undefined";
        }
        return WorldGuard_6.worldGuard.getDescription().getVersion().substring(0, 1);
    }
    
    @Override
    public boolean registerFlag() {
        boolean flagLoaded = false;
        if (WorldGuard_6.worldGuard != null) {
            final FlagRegistry registry = WorldGuard_6.worldGuard.getFlagRegistry();
            try {
                registry.register((Flag)WorldGuard_6.ANTIREDSTONECLOCK_FLAG);
                flagLoaded = true;
            }
            catch (final FlagConflictException e) {
                Bukkit.getLogger().severe("A plugin already use the flag antiredstoneclock. WorldGuard flag support will not work");
            }
        }
        return flagLoaded;
    }
    
    private ApplicableRegionSet getRegion(final RegionManager regionManager, final Location loc) {
        final Vector vector = new Vector(loc.getX(), loc.getY(), loc.getZ());
        return regionManager.getApplicableRegions(vector);
    }
    
    private static WorldGuardPlugin getWorldGuard() {
        final Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("WorldGuard");
        if (!(plugin instanceof WorldGuardPlugin)) {
            return null;
        }
        return (WorldGuardPlugin)plugin;
    }
    
    static {
        ANTIREDSTONECLOCK_FLAG = new StateFlag("anti-redstone-clock", true);
        worldGuard = getWorldGuard();
    }
}
