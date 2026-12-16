// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.regions;

import com.sk89q.worldedit.regions.AbstractRegion;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.regions.RegionIntersection;
import com.fastasyncworldedit.core.regions.FaweMask;
import com.fastasyncworldedit.core.regions.FaweMaskManager;
import com.sk89q.worldedit.entity.Player;
import java.util.Locale;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import java.util.Iterator;
import java.util.Collection;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.StateFlag;
import java.util.HashSet;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import java.util.Collections;
import com.sk89q.worldguard.WorldGuard;
import java.util.Set;
import org.bukkit.Location;
import com.sk89q.worldguard.LocalPlayer;
import org.bukkit.Bukkit;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.List;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.regions.Polygonal2DRegion;
import com.sk89q.worldguard.protection.regions.ProtectedPolygonalRegion;
import com.fastasyncworldedit.core.regions.RegionWrapper;
import com.sk89q.worldguard.protection.regions.GlobalProtectedRegion;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import org.bukkit.plugin.Plugin;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.apache.logging.log4j.Logger;
import org.bukkit.event.Listener;

public class WorldGuardFeature extends BukkitMaskManager implements Listener
{
    private static final Logger LOGGER;
    private final WorldGuardPlugin worldguard;
    
    public WorldGuardFeature(final Plugin plugin) {
        super(plugin.getName());
        this.worldguard = this.getWorldGuard();
        WorldGuardFeature.LOGGER.info("Plugin 'WorldGuard' found. Using it now.");
    }
    
    private static Region adapt(final ProtectedRegion region) {
        if (region instanceof ProtectedCuboidRegion) {
            return new CuboidRegion(region.getMinimumPoint(), region.getMaximumPoint());
        }
        if (region instanceof GlobalProtectedRegion) {
            return RegionWrapper.GLOBAL();
        }
        if (region instanceof final ProtectedPolygonalRegion casted) {
            final BlockVector3 max = region.getMaximumPoint();
            final BlockVector3 min = region.getMinimumPoint();
            return new Polygonal2DRegion(null, casted.getPoints(), min.getBlockY(), max.getBlockY());
        }
        return new AdaptedRegion(region);
    }
    
    private WorldGuardPlugin getWorldGuard() {
        final Plugin plugin = Bukkit.getPluginManager().getPlugin("WorldGuard");
        if (!(plugin instanceof WorldGuardPlugin)) {
            return null;
        }
        return (WorldGuardPlugin)plugin;
    }
    
    public Set<ProtectedRegion> getRegions(final LocalPlayer player, final Location location, final boolean isWhitelist) {
        final RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
        if (container == null) {
            WorldGuardFeature.LOGGER.info("Region capability is not enabled for WorldGuard.");
            return Collections.emptySet();
        }
        final RegionManager manager = container.get(BukkitAdapter.adapt(location.getWorld()));
        if (manager == null) {
            WorldGuardFeature.LOGGER.info("Region capability is not enabled for that world.");
            return Collections.emptySet();
        }
        if (!isWhitelist) {
            final Collection<ProtectedRegion> regions = manager.getRegions().values();
            final Set<ProtectedRegion> protectedRegions = new HashSet<ProtectedRegion>();
            for (final ProtectedRegion region : regions) {
                if (region.getId().equals("__global__")) {
                    continue;
                }
                if (this.isAllowed(player, region)) {
                    continue;
                }
                protectedRegions.add(region);
            }
            return Collections.unmodifiableSet((Set<? extends ProtectedRegion>)protectedRegions);
        }
        final ProtectedRegion global = manager.getRegion("__global__");
        if (global != null && this.isAllowed(player, global)) {
            return Collections.singleton(global);
        }
        final ApplicableRegionSet regions2 = manager.getApplicableRegions(BlockVector3.at(location.getX(), location.getY(), location.getZ()));
        if (player.hasPermission("fawe.worldguardflag") && !regions2.testState((RegionAssociable)player, new StateFlag[] { Flags.BUILD, Flags.BLOCK_PLACE, Flags.BLOCK_BREAK })) {
            return Collections.emptySet();
        }
        final Set<ProtectedRegion> protectedRegions2 = new HashSet<ProtectedRegion>();
        for (final ProtectedRegion region2 : regions2) {
            if (this.isAllowed(player, region2)) {
                protectedRegions2.add(region2);
            }
        }
        return Collections.unmodifiableSet((Set<? extends ProtectedRegion>)protectedRegions2);
    }
    
    public boolean isAllowed(final LocalPlayer localplayer, final ProtectedRegion region) {
        return region.isOwner(localplayer) || region.isOwner(localplayer.getName()) || region.getId().toLowerCase(Locale.ROOT).equals(localplayer.getName().toLowerCase(Locale.ROOT)) || region.getId().toLowerCase(Locale.ROOT).contains(localplayer.getName().toLowerCase(Locale.ROOT) + "//") || region.isOwner("*") || (localplayer.hasPermission("worldguard.region.bypass") || localplayer.hasPermission("worldguard.region.bypass." + localplayer.getWorld().getName().toLowerCase(Locale.ROOT))) || (localplayer.hasPermission("fawe.worldguard.member") && (region.isMember(localplayer) || region.isMember(localplayer.getName()) || region.isMember("*")));
    }
    
    public FaweMask getMask(final Player wePlayer, final MaskType type, final boolean isWhitelist) {
        final org.bukkit.entity.Player player = BukkitAdapter.adapt(wePlayer);
        final LocalPlayer localplayer = this.worldguard.wrapPlayer(player);
        final Location location = player.getLocation();
        final Set<ProtectedRegion> regions = this.getRegions(localplayer, location, isWhitelist);
        if (!regions.isEmpty()) {
            final Set<Region> result = new HashSet<Region>();
            for (final ProtectedRegion myRegion : regions) {
                if (myRegion.getId().equals("__global__")) {
                    return new FaweMask(RegionWrapper.GLOBAL()) {
                        @Override
                        public boolean isValid(final Player player, final MaskType type) {
                            return WorldGuardFeature.this.isAllowed(WorldGuardFeature.this.worldguard.wrapPlayer(BukkitAdapter.adapt(player)), myRegion);
                        }
                    };
                }
                if (myRegion instanceof ProtectedCuboidRegion) {
                    result.add(new CuboidRegion(myRegion.getMinimumPoint(), myRegion.getMaximumPoint()));
                }
                else {
                    result.add(adapt(myRegion));
                }
            }
            return new FaweMask(new RegionIntersection(wePlayer.getWorld(), result)) {
                @Override
                public boolean isValid(final Player player, final MaskType type) {
                    final LocalPlayer localplayer = WorldGuardFeature.this.worldguard.wrapPlayer(BukkitAdapter.adapt(player));
                    for (final ProtectedRegion myRegion : regions) {
                        if (!WorldGuardFeature.this.isAllowed(localplayer, myRegion)) {
                            return false;
                        }
                    }
                    return true;
                }
            };
        }
        return null;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
    
    private static class AdaptedRegion extends AbstractRegion
    {
        private final ProtectedRegion region;
        
        public AdaptedRegion(final ProtectedRegion region) {
            super(null);
            this.region = region;
        }
        
        @Override
        public BlockVector3 getMinimumPoint() {
            return this.region.getMinimumPoint();
        }
        
        @Override
        public BlockVector3 getMaximumPoint() {
            return this.region.getMaximumPoint();
        }
        
        @Override
        public void expand(final BlockVector3... changes) {
            throw new UnsupportedOperationException("Region is immutable");
        }
        
        @Override
        public void contract(final BlockVector3... changes) {
            throw new UnsupportedOperationException("Region is immutable");
        }
        
        @Override
        public boolean contains(final BlockVector3 position) {
            return this.region.contains(position);
        }
    }
}
