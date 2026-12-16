// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.regions.plotsquared;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.world.World;
import com.plotsquared.core.plot.PlotArea;
import java.util.Set;
import java.util.Collection;
import com.sk89q.worldedit.regions.RegionIntersection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sk89q.worldedit.regions.Region;
import java.util.List;
import com.fastasyncworldedit.core.FaweAPI;
import com.sk89q.worldedit.math.BlockVector3;
import com.plotsquared.core.plot.flag.implementations.DoneFlag;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.plotsquared.core.util.WEManager;
import com.plotsquared.core.player.PlotPlayer;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.fastasyncworldedit.core.regions.FaweMask;
import org.bukkit.Bukkit;
import java.util.UUID;
import java.util.function.Predicate;
import com.plotsquared.core.database.DBFunc;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.plotsquared.core.plot.flag.implementations.NoWorldeditFlag;
import com.plotsquared.core.plot.Plot;
import com.sk89q.worldedit.entity.Player;
import java.util.Locale;
import com.plotsquared.core.configuration.Settings;
import org.apache.logging.log4j.Logger;
import com.fastasyncworldedit.core.regions.FaweMaskManager;

public class PlotSquaredFeature extends FaweMaskManager
{
    private static final Logger LOGGER;
    
    public PlotSquaredFeature() {
        super("PlotSquared");
        PlotSquaredFeature.LOGGER.info("Optimizing PlotSquared");
        if (Settings.FAWE_Components.FAWE_HOOK) {
            Settings.Enabled_Components.WORLDEDIT_RESTRICTIONS = false;
            if (Settings.PLATFORM.toLowerCase(Locale.ROOT).startsWith("bukkit")) {
                new FaweTrim();
            }
        }
    }
    
    public boolean isAllowed(final Player player, final Plot plot, final MaskType type) {
        if (plot == null) {
            return false;
        }
        final UUID uid = player.getUniqueId();
        if (plot.getFlag((Class)NoWorldeditFlag.class)) {
            player.print(Caption.of("fawe.cancel.reason.no.region.reason", Caption.of("fawe.cancel.reason.no.region.plot.noworldeditflag", new Object[0])));
            return false;
        }
        if (plot.isOwner(uid) || player.hasPermission("fawe.plotsquared.admin")) {
            return true;
        }
        if (type != MaskType.MEMBER) {
            player.print(Caption.of("fawe.cancel.reason.no.region.reason", Caption.of("fawe.cancel.reason.no.region.plot.owner.only", new Object[0])));
            return false;
        }
        if (plot.getTrusted().contains(uid) || plot.getTrusted().contains(DBFunc.EVERYONE)) {
            return true;
        }
        if (!plot.getMembers().contains(uid) && !plot.getMembers().contains(DBFunc.EVERYONE)) {
            player.print(Caption.of("fawe.cancel.reason.no.region.reason", Caption.of("fawe.cancel.reason.no.region.not.added", new Object[0])));
            return false;
        }
        if (!player.hasPermission("fawe.plotsquared.member")) {
            player.print(Caption.of("fawe.cancel.reason.no.region.reason", Caption.of("fawe.error.no-perm", "fawe.plotsquared.member")));
            return false;
        }
        if (!plot.getOwners().isEmpty() && plot.getOwners().stream().anyMatch(this::playerOnline)) {
            return true;
        }
        player.print(Caption.of("fawe.cancel.reason.no.region.reason", Caption.of("fawe.cancel.reason.no.region.plot.owner.offline", new Object[0])));
        return false;
    }
    
    private boolean playerOnline(final UUID uuid) {
        if (uuid == null) {
            return false;
        }
        final org.bukkit.entity.Player player = Bukkit.getPlayer(uuid);
        return player != null && player.isOnline();
    }
    
    @Override
    public FaweMask getMask(final Player player, final MaskType type, final boolean isWhitelist) {
        final PlotPlayer<org.bukkit.entity.Player> pp = (PlotPlayer<org.bukkit.entity.Player>)PlotPlayer.from((Object)BukkitAdapter.adapt(player));
        if (pp == null) {
            return null;
        }
        Plot plot = pp.getCurrentPlot();
        Set<CuboidRegion> regions;
        if (this.isAllowed(player, plot, type)) {
            regions = plot.getRegions();
        }
        else {
            plot = null;
            regions = WEManager.getMask((PlotPlayer)pp);
            if (regions.size() == 1) {
                final CuboidRegion region = regions.iterator().next();
                if (region.getMinimumPoint().getX() == Integer.MIN_VALUE && region.getMaximumPoint().getX() == Integer.MAX_VALUE) {
                    regions.clear();
                }
            }
        }
        if (regions.isEmpty()) {
            return null;
        }
        final PlotArea area = pp.getApplicablePlotArea();
        final Plot finalPlot = plot;
        if ((Settings.Done.RESTRICT_BUILDING && DoneFlag.isDone(finalPlot)) || regions.isEmpty()) {
            return null;
        }
        Region maskedRegion;
        if (regions.size() == 1) {
            final int min = (area != null) ? area.getMinBuildHeight() : player.getWorld().getMinY();
            final int max = (area != null) ? Math.min(player.getWorld().getMaxY(), area.getMaxBuildHeight()) : player.getWorld().getMaxY();
            final CuboidRegion region2 = regions.iterator().next();
            final BlockVector3 pos1 = BlockVector3.at(region2.getMinimumX(), min, region2.getMinimumZ());
            final BlockVector3 pos2 = BlockVector3.at(region2.getMaximumX(), max, region2.getMaximumZ());
            maskedRegion = new CuboidRegion(pos1, pos2);
        }
        else {
            final World world = FaweAPI.getWorld(area.getWorldName());
            final List<Region> weRegions = regions.stream().map(r -> new CuboidRegion(world, BlockVector3.at(r.getMinimumX(), r.getMinimumY(), r.getMinimumZ()), BlockVector3.at(r.getMaximumX(), r.getMaximumY(), r.getMaximumZ()))).collect((Collector<? super Object, ?, List<Region>>)Collectors.toList());
            maskedRegion = new RegionIntersection(world, weRegions);
        }
        return new FaweMask(maskedRegion) {
            @Override
            public boolean isValid(final Player player, final MaskType type) {
                return (!Settings.Done.RESTRICT_BUILDING || !DoneFlag.isDone(finalPlot)) && PlotSquaredFeature.this.isAllowed(player, finalPlot, type);
            }
        };
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
