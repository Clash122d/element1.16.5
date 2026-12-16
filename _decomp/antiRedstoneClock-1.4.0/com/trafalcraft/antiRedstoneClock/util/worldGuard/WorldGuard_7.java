// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.util.worldGuard;

import org.bukkit.plugin.Plugin;
import com.sk89q.worldguard.bukkit.BukkitWorldGuardPlatform;
import org.bukkit.World;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import com.sk89q.worldguard.protection.flags.registry.FlagConflictException;
import org.bukkit.Bukkit;
import com.sk89q.worldguard.protection.flags.Flag;
import java.util.Iterator;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.trafalcraft.antiRedstoneClock.Main;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldguard.protection.DelayedRegionOverlapAssociation;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.Location;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.protection.flags.StateFlag;

class WorldGuard_7 implements IWorldGuard
{
    private static StateFlag ANTIREDSTONECLOCK_FLAG;
    private static final WorldGuardPlugin worldGuard;
    
    @Override
    public boolean isAllowedRegion(final Location loc) {
        boolean result = false;
        if (WorldGuard_7.worldGuard != null) {
            final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
            final ApplicableRegionSet set = query.getApplicableRegions(BukkitAdapter.adapt(loc));
            final RegionAssociable associable = (RegionAssociable)new DelayedRegionOverlapAssociation(query, BukkitAdapter.adapt(loc));
            if (!set.testState(associable, new StateFlag[] { WorldGuard_7.ANTIREDSTONECLOCK_FLAG })) {
                return true;
            }
            final RegionManager regionManager = this.getRegionManager(loc.getWorld());
            result = this.checkRegionFromConfigFile(loc, regionManager);
        }
        return result;
    }
    
    private boolean checkRegionFromConfigFile(final Location loc, final RegionManager regionManager) {
        if (regionManager != null) {
            final ApplicableRegionSet regions = regionManager.getApplicableRegions(BlockVector3.at(loc.getX(), loc.getY(), loc.getZ()));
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
        if (WorldGuard_7.worldGuard == null || WorldGuard_7.worldGuard.getDescription().getVersion().length() == 0) {
            return "undefined";
        }
        return WorldGuard_7.worldGuard.getDescription().getVersion().substring(0, 1);
    }
    
    @Override
    public boolean registerFlag() {
        boolean flagLoaded = false;
        final FlagRegistry registry = WorldGuard.getInstance().getFlagRegistry();
        try {
            final StateFlag flag = new StateFlag("anti-redstone-clock", true);
            registry.register((Flag)flag);
            WorldGuard_7.ANTIREDSTONECLOCK_FLAG = flag;
            flagLoaded = true;
        }
        catch (final FlagConflictException e) {
            final Flag<?> existing = (Flag<?>)registry.get("anti-redstone-clock");
            if (existing instanceof StateFlag) {
                WorldGuard_7.ANTIREDSTONECLOCK_FLAG = (StateFlag)existing;
            }
            else {
                Bukkit.getLogger().severe("A plugin already use the flag anti-redstone-clock. WorldGuard flag support will not work");
            }
        }
        return flagLoaded;
    }
    
    private RegionManager getRegionManager(final World world) {
        final BukkitWorldGuardPlatform wgPlatform = (BukkitWorldGuardPlatform)WorldGuard.getInstance().getPlatform();
        final com.sk89q.worldedit.world.World worldEditWorld = wgPlatform.getMatcher().getWorldByName(world.getName());
        return wgPlatform.getRegionContainer().get(worldEditWorld);
    }
    
    private static WorldGuardPlugin getWorldGuard() {
        final Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("WorldGuard");
        if (!(plugin instanceof WorldGuardPlugin)) {
            return null;
        }
        return (WorldGuardPlugin)plugin;
    }
    
    static {
        worldGuard = getWorldGuard();
    }
}
