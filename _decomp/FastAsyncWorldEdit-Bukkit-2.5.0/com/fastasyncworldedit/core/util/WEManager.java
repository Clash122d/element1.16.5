// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import java.util.HashSet;
import com.fastasyncworldedit.core.regions.FaweMask;
import java.util.Set;
import com.fastasyncworldedit.core.regions.RegionWrapper;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.extent.NullExtent;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;
import java.util.Iterator;
import java.util.Collection;
import com.fastasyncworldedit.core.regions.FaweMaskManager;
import java.util.ArrayDeque;
import org.apache.logging.log4j.Logger;

public class WEManager
{
    private static final Logger LOGGER;
    private static WEManager INSTANCE;
    @Deprecated(forRemoval = true, since = "2.0.0")
    public static WEManager IMP;
    private final ArrayDeque<FaweMaskManager> managers;
    
    public WEManager() {
        this.managers = new ArrayDeque<FaweMaskManager>();
    }
    
    public static WEManager weManager() {
        if (WEManager.INSTANCE == null) {
            WEManager.INSTANCE = new WEManager();
        }
        return WEManager.INSTANCE;
    }
    
    public ArrayDeque<FaweMaskManager> getManagers() {
        return this.managers;
    }
    
    public void addManager(final FaweMaskManager manager) {
        if (manager.isExclusive()) {
            this.managers.addFirst(manager);
        }
        else {
            this.managers.add(manager);
        }
    }
    
    public void addManagers(final Collection<FaweMaskManager> managers) {
        for (final FaweMaskManager manager : managers) {
            this.addManager(manager);
        }
    }
    
    public void cancelEditSafe(final AbstractDelegateExtent parent, final FaweException reason) throws FaweException {
        final Extent currentExtent = parent.getExtent();
        if (!(currentExtent instanceof NullExtent)) {
            parent.extent = new NullExtent(parent.extent, reason);
        }
        throw reason;
    }
    
    public void cancelEdit(final AbstractDelegateExtent parent, final FaweException reason) throws WorldEditException {
        this.cancelEditSafe(parent, reason);
    }
    
    public boolean isIn(final int x, final int y, final int z, final Region region) {
        return region.contains(x, y, z);
    }
    
    public Region[] getMask(final Player player) {
        return this.getMask(player, FaweMaskManager.MaskType.getDefaultMaskType(), true);
    }
    
    public Region[] getMask(final Player player, final FaweMaskManager.MaskType type, final boolean isWhitelist) {
        if (!Settings.settings().REGION_RESTRICTIONS || player.hasPermission("fawe.bypass") || player.hasPermission("fawe.bypass.regions")) {
            return new Region[] { RegionWrapper.GLOBAL() };
        }
        final Location loc = player.getLocation();
        final String world = player.getWorld().getName();
        if (!world.equals(player.getMeta("lastMaskWorld"))) {
            player.deleteMeta("lastMaskWorld");
            player.deleteMeta("lastMask");
        }
        player.setMeta("lastMaskWorld", world);
        Set<FaweMask> masks = player.getMeta("lastMask");
        final Set<Region> backupRegions = new HashSet<Region>();
        final Set<Region> regions = new HashSet<Region>();
        if (masks == null || !isWhitelist) {
            masks = new HashSet<FaweMask>();
        }
        else {
            synchronized (masks) {
                boolean removed = false;
                if (!masks.isEmpty()) {
                    final Iterator<FaweMask> iterator = masks.iterator();
                    while (iterator.hasNext()) {
                        final FaweMask mask = iterator.next();
                        if (mask.isValid(player, type)) {
                            final Region region = mask.getRegion();
                            if (region.contains(loc.toBlockPoint())) {
                                regions.add(region);
                            }
                            else {
                                removed = true;
                                backupRegions.add(region);
                            }
                        }
                        else {
                            player.print(Caption.of("fawe.error.region-mask-invalid", mask.getClass().getSimpleName()));
                            removed = true;
                            iterator.remove();
                        }
                    }
                }
                if (!removed) {
                    return regions.toArray(new Region[0]);
                }
                masks.clear();
            }
        }
        for (FaweMaskManager manager : this.managers) {
            if (player.hasPermission("fawe." + manager.getKey())) {
                try {
                    if (manager.isExclusive() && !masks.isEmpty()) {
                        continue;
                    }
                    final FaweMask mask2 = manager.getMask(player, FaweMaskManager.MaskType.getDefaultMaskType(), isWhitelist);
                    if (mask2 == null) {
                        continue;
                    }
                    regions.add(mask2.getRegion());
                    masks.add(mask2);
                    if (manager.isExclusive()) {
                        break;
                    }
                    continue;
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
            else {
                player.printError(TextComponent.of("Missing permission fawe." + manager.getKey()));
            }
        }
        if (isWhitelist) {
            regions.addAll(backupRegions);
            if (!masks.isEmpty()) {
                player.setMeta("lastMask", masks);
            }
            else {
                player.deleteMeta("lastMask");
            }
        }
        return regions.toArray(new Region[0]);
    }
    
    public boolean intersects(final Region region1, final Region region2) {
        final BlockVector3 rg1P1 = region1.getMinimumPoint();
        final BlockVector3 rg1P2 = region1.getMaximumPoint();
        final BlockVector3 rg2P1 = region2.getMinimumPoint();
        final BlockVector3 rg2P2 = region2.getMaximumPoint();
        return rg1P1.getBlockX() <= rg2P2.getBlockX() && rg1P2.getBlockX() >= rg2P1.getBlockX() && rg1P1.getBlockZ() <= rg2P2.getBlockZ() && rg1P2.getBlockZ() >= rg2P1.getBlockZ();
    }
    
    public boolean regionContains(final Region selection, final HashSet<Region> mask) {
        for (final Region region : mask) {
            if (this.intersects(region, selection)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        WEManager.IMP = new WEManager();
    }
}
