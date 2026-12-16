// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.cui;

import javax.annotation.Nullable;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.regions.RegionSelector;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.IncompleteRegionException;
import com.sk89q.worldedit.regions.selector.CuboidRegionSelector;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;

public class ServerCUIHandler
{
    private static final int MAX_DISTANCE = 32;
    
    private ServerCUIHandler() {
    }
    
    public static int getMaxServerCuiSize() {
        final int dataVersion = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getDataVersion();
        return (dataVersion >= 2566) ? 48 : 32;
    }
    
    @Nullable
    public static BaseBlock createStructureBlock(final Player player) {
        final LocalSession session = WorldEdit.getInstance().getSessionManager().get(player);
        final RegionSelector regionSelector = session.getRegionSelector(player.getWorld());
        if (!(regionSelector instanceof CuboidRegionSelector)) {
            return null;
        }
        int posX = 0;
        int posY = 0;
        int posZ = 0;
        int width = 0;
        int height = 0;
        int length = 0;
        Label_0190: {
            if (regionSelector.isDefined()) {
                try {
                    final CuboidRegion region = ((CuboidRegionSelector)regionSelector).getRegion();
                    posX = region.getMinimumPoint().getBlockX();
                    posY = region.getMinimumPoint().getBlockY();
                    posZ = region.getMinimumPoint().getBlockZ();
                    width = region.getWidth();
                    height = region.getHeight();
                    length = region.getLength();
                    break Label_0190;
                }
                catch (final IncompleteRegionException e) {
                    e.printStackTrace();
                    return null;
                }
            }
            final CuboidRegion region = ((CuboidRegionSelector)regionSelector).getIncompleteRegion();
            BlockVector3 point;
            if (region.getPos1() != null) {
                point = region.getPos1();
            }
            else {
                if (region.getPos2() == null) {
                    return null;
                }
                point = region.getPos2();
            }
            posX = point.getBlockX();
            posY = point.getBlockY();
            posZ = point.getBlockZ();
            width = 1;
            height = 1;
            length = 1;
        }
        final int maxSize = getMaxServerCuiSize();
        if (width > maxSize || length > maxSize || height > maxSize) {
            return null;
        }
        final Location location = player.getLocation();
        final double rotX = location.getYaw();
        final double rotY = location.getPitch();
        final double xz = Math.cos(Math.toRadians(rotY));
        final int x = (int)(location.getX() - -xz * Math.sin(Math.toRadians(rotX)) * 12.0);
        final int z = (int)(location.getZ() - xz * Math.cos(Math.toRadians(rotX)) * 12.0);
        final int y = Math.max(player.getWorld().getMinY(), Math.min(Math.min(player.getWorld().getMaxY(), posY + 32), posY + 3));
        final CompoundBinaryTag.Builder structureTag = CompoundBinaryTag.builder();
        posX -= x;
        posY -= y;
        posZ -= z;
        if (Math.abs(posX) > 32 || Math.abs(posY) > 32 || Math.abs(posZ) > 32) {
            return null;
        }
        structureTag.putString("name", "worldedit:" + player.getName());
        structureTag.putString("author", player.getName());
        structureTag.putString("metadata", "");
        structureTag.putInt("x", x);
        structureTag.putInt("y", y);
        structureTag.putInt("z", z);
        structureTag.putInt("posX", posX);
        structureTag.putInt("posY", posY);
        structureTag.putInt("posZ", posZ);
        structureTag.putInt("sizeX", width);
        structureTag.putInt("sizeY", height);
        structureTag.putInt("sizeZ", length);
        structureTag.putString("rotation", "NONE");
        structureTag.putString("mirror", "NONE");
        structureTag.putString("mode", "SAVE");
        structureTag.putByte("ignoreEntities", (byte)1);
        structureTag.putByte("showboundingbox", (byte)1);
        structureTag.putString("id", BlockTypes.STRUCTURE_BLOCK.getId());
        return BlockTypes.STRUCTURE_BLOCK.getDefaultState().toBaseBlock(structureTag.build());
    }
}
