// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math.heightmap;

import java.util.concurrent.ThreadLocalRandom;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.convolution.Kernel;
import com.sk89q.worldedit.math.convolution.HeightMapFilter;
import com.sk89q.worldedit.math.convolution.GaussianKernel;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.EditSession;

public interface HeightMap
{
    double getHeight(final int x, final int z);
    
    void setSize(final int size);
    
    default void perform(final EditSession session, final Mask mask, final BlockVector3 pos, final int size, final int rotationMode, final double yscale, final boolean smooth, final boolean towards, final boolean layers) throws MaxChangedBlocksException {
        final int[][] data = this.generateHeightData(session, mask, pos, size, rotationMode, yscale, smooth, towards, layers);
        this.applyHeightMapData(data, session, pos, size, yscale, smooth, towards, layers);
    }
    
    default void applyHeightMapData(final int[][] data, final EditSession session, final BlockVector3 pos, final int size, final double yscale, final boolean smooth, final boolean towards, final boolean layers) throws MaxChangedBlocksException {
        final BlockVector3 top = session.getMaximumPoint();
        final int maxY = top.getBlockY();
        final Location min = new Location(session.getWorld(), pos.subtract(size, size, size).toVector3());
        final BlockVector3 max = pos.add(size, maxY, size);
        final Region region = new CuboidRegion(session.getWorld(), min.toBlockPoint(), max);
        final com.sk89q.worldedit.math.convolution.HeightMap heightMap = new com.sk89q.worldedit.math.convolution.HeightMap(session, region, data[0], layers);
        if (smooth) {
            final HeightMapFilter filter = new HeightMapFilter(new GaussianKernel(5, 1.0));
            final int diameter = 2 * size + 1;
            data[1] = filter.filter(data[1], diameter, diameter);
        }
        if (layers) {
            heightMap.applyLayers(data[1]);
        }
        else {
            heightMap.apply(data[1]);
        }
    }
    
    default int[][] generateHeightData(final EditSession session, final Mask mask, final BlockVector3 pos, final int size, final int rotationMode, final double yscale, final boolean smooth, final boolean towards, final boolean layers) {
        int maxY = session.getMaxY();
        final int minY = session.getMinY();
        final int diameter = 2 * size + 1;
        final int centerX = pos.getBlockX();
        final int centerZ = pos.getBlockZ();
        int centerY = pos.getBlockY();
        final int[] oldData = new int[diameter * diameter];
        final int[] newData = new int[oldData.length];
        if (layers) {
            centerY <<= 3;
            maxY <<= 3;
        }
        if (towards) {
            final double sizePowInv = 1.0 / Math.pow(size, yscale);
            int tmpY;
            final int targetY = tmpY = pos.getBlockY();
            for (int x = -size; x <= size; ++x) {
                final int xx = centerX + x;
                for (int z = -size; z <= size; ++z) {
                    final int index = (z + size) * diameter + (x + size);
                    final int zz = centerZ + z;
                    final double raise = switch (rotationMode) {
                        default -> this.getHeight(x, z);
                        case 1 -> this.getHeight(z, x);
                        case 2 -> this.getHeight(-x, -z);
                        case 3 -> this.getHeight(-z, -x);
                    };
                    int height;
                    if (layers) {
                        tmpY = (height = session.getNearestSurfaceLayer(xx, zz, tmpY, minY, maxY));
                    }
                    else {
                        tmpY = (height = session.getNearestSurfaceTerrainBlock(xx, zz, tmpY, minY, maxY));
                        if (height < minY) {
                            continue;
                        }
                    }
                    if ((oldData[index] = height) == minY) {
                        newData[index] = centerY;
                    }
                    else {
                        final double raisePow = Math.pow(raise, yscale);
                        final int diff = targetY - height;
                        final double raiseScaled = diff * (raisePow * sizePowInv);
                        final double raiseScaledAbs = Math.abs(raiseScaled);
                        final int random = (ThreadLocalRandom.current().nextInt(maxY + 1 - minY) - minY < (int)((Math.ceil(raiseScaledAbs) - Math.floor(raiseScaledAbs)) * (maxY + 1 - minY))) ? ((diff > 0) ? 1 : -1) : 0;
                        final int raiseScaledInt = (int)raiseScaled + random;
                        newData[index] = height + raiseScaledInt;
                    }
                }
            }
        }
        else {
            int height2 = pos.getBlockY();
            for (int x2 = -size; x2 <= size; ++x2) {
                final int xx2 = centerX + x2;
                for (int z2 = -size; z2 <= size; ++z2) {
                    final int index2 = (z2 + size) * diameter + (x2 + size);
                    final int zz2 = centerZ + z2;
                    double raise2 = switch (rotationMode) {
                        default -> this.getHeight(x2, z2);
                        case 1 -> this.getHeight(z2, x2);
                        case 2 -> this.getHeight(-x2, -z2);
                        case 3 -> this.getHeight(-z2, -x2);
                    };
                    if (layers) {
                        height2 = session.getNearestSurfaceLayer(xx2, zz2, height2, minY, maxY);
                    }
                    else {
                        height2 = session.getNearestSurfaceTerrainBlock(xx2, zz2, height2, minY, maxY);
                        if (height2 < minY) {
                            continue;
                        }
                    }
                    if ((oldData[index2] = height2) == minY) {
                        newData[index2] = centerY;
                    }
                    else {
                        raise2 *= yscale;
                        final int random2 = (ThreadLocalRandom.current().nextInt(maxY + 1 - minY) - minY < (int)((raise2 - (int)raise2) * (maxY - minY + 1))) ? 1 : 0;
                        final int newHeight = height2 + (int)raise2 + random2;
                        newData[index2] = newHeight;
                    }
                }
            }
        }
        return new int[][] { oldData, newData };
    }
}
