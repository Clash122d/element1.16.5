// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems;

import com.sk89q.worldedit.session.ClipboardHolder;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.operation.ForwardExtentCopy;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.regions.Region;
import org.bukkit.World;
import com.sk89q.worldedit.math.BlockVector3;
import ru.cwcode.cwutils.text.nanoid.NanoID;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import org.bukkit.Location;

public class Utils
{
    private static ProtectedCuboidRegion createRegion(final Location pos1, final Location pos2, final String name) {
        if (pos1.getWorld() != pos2.getWorld()) {
            throw new IllegalArgumentException("pos1.world != pos2.world");
        }
        final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(pos1.getWorld()));
        regionManager.removeRegion(name);
        final ProtectedCuboidRegion region = new ProtectedCuboidRegion(name, true, BukkitAdapter.asBlockVector(pos1), BukkitAdapter.asBlockVector(pos2));
        regionManager.addRegion((ProtectedRegion)region);
        return region;
    }
    
    public static ApplicableRegionSet getRegionsAt(final Location location) {
        final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(location.getWorld()));
        return regionManager.getApplicableRegions(BukkitAdapter.asBlockVector(location));
    }
    
    public static boolean hasPVP(final Location location) {
        final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(location.getWorld()));
        return regionManager.getApplicableRegions(BukkitAdapter.asBlockVector(location)).queryState((RegionAssociable)null, new StateFlag[] { Flags.PVP }) != StateFlag.State.DENY;
    }
    
    public static ApplicableRegionSet getRegions(final Location pos1, final Location pos2) {
        final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(pos1.getWorld()));
        final BlockVector3 pos1a = BukkitAdapter.asBlockVector(pos1);
        final BlockVector3 pos2a = BukkitAdapter.asBlockVector(pos2);
        return regionManager.getApplicableRegions((ProtectedRegion)new ProtectedCuboidRegion(NanoID.randomNanoId(), true, pos1a, pos2a));
    }
    
    public static void removeRegion(final World world, final String name) {
        final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(world));
        regionManager.removeRegion(name);
    }
    
    public static Clipboard saveRegion(final World world, final Region region) {
        final BlockArrayClipboard clipboard = new BlockArrayClipboard(region);
        clipboard.setOrigin(BlockVector3.at(clipboard.getMinimumPoint().getX(), clipboard.getMinimumPoint().getY(), clipboard.getMinimumPoint().getZ()));
        try (final EditSession editSession = WorldEdit.getInstance().getEditSessionFactory().getEditSession(BukkitAdapter.adapt(world), -1)) {
            final ForwardExtentCopy forwardExtentCopy = new ForwardExtentCopy((Extent)editSession, region, (Extent)clipboard, region.getMinimumPoint());
            forwardExtentCopy.setCopyingEntities(false);
            Operations.complete((Operation)forwardExtentCopy);
        }
        catch (final WorldEditException e) {
            e.printStackTrace();
        }
        return (Clipboard)clipboard;
    }
    
    public static void pasteClipboard(final Location loc, final Clipboard clipboard, final boolean ignoreAirBlocks) {
        try (final EditSession editSession = WorldEdit.getInstance().newEditSession(BukkitAdapter.adapt(loc.getWorld()))) {
            final ClipboardHolder holder = new ClipboardHolder(clipboard);
            final Operation operation = holder.createPaste((Extent)editSession).ignoreAirBlocks(ignoreAirBlocks).copyEntities(false).to(BukkitAdapter.adapt(loc).toVector().toBlockPoint()).build();
            Operations.complete(operation);
        }
        catch (final Exception e) {
            throw new IllegalStateException("Schematic was not pasted", e);
        }
    }
}
