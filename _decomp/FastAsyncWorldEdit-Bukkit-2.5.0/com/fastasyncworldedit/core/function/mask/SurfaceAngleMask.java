// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.mask.Mask;
import java.util.Iterator;
import java.util.ArrayList;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.AbstractExtentMask;

public class SurfaceAngleMask extends AbstractExtentMask
{
    private final double min;
    private final double max;
    private final int size;
    
    public SurfaceAngleMask(final Extent extent, final double min, final double max, final int size) {
        super(extent);
        this.min = min;
        this.max = max;
        this.size = size;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        if (!vector.getBlock(this.getExtent()).isAir() && this.nextToAir(vector)) {
            final double angle = 1.0 - this.getAverageAirDirection(vector.toVector3(), this.size).getY();
            return angle >= this.min / 90.0 && angle <= this.max / 90.0;
        }
        return false;
    }
    
    @Override
    public boolean test(final Extent extent, final BlockVector3 vector) {
        if (!vector.getBlock(this.getExtent()).isAir() && this.nextToAir(vector)) {
            final double angle = 1.0 - this.getAverageAirDirection(vector.toVector3(), this.size).getY();
            return angle >= this.min / 90.0 && angle <= this.max / 90.0;
        }
        return false;
    }
    
    private Vector3 getAverageAirDirection(final Vector3 currentLocation, final int size) {
        final ArrayList<Vector3> airDirections = new ArrayList<Vector3>();
        for (int i = -size; i <= size; ++i) {
            for (int j = -size; j <= size; ++j) {
                for (int k = -size; k <= size; ++k) {
                    final Vector3 block = Vector3.at(currentLocation.getX(), currentLocation.getY(), currentLocation.getZ()).add(0.5, 0.5, 0.5).add(i, j, k);
                    if (block.toBlockPoint().clampY(this.getExtent().getMinY(), this.getExtent().getMaxY()).getBlock(this.getExtent()).getMaterial().isAir()) {
                        airDirections.add(block.subtract(currentLocation.add(0.5, 0.5, 0.5)));
                    }
                }
            }
        }
        double x = 0.0;
        double y = 0.0;
        double z = 0.0;
        for (final Vector3 vector3 : airDirections) {
            x += vector3.getX();
            y += vector3.getY();
            z += vector3.getZ();
        }
        final Vector3 averageAirDirection = Vector3.at(x / airDirections.size(), y / airDirections.size(), z / airDirections.size());
        return Double.isNaN(averageAirDirection.getY()) ? Vector3.ZERO : averageAirDirection.normalize();
    }
    
    @Override
    public Mask copy() {
        return new SurfaceAngleMask(super.getExtent(), this.min, this.max, this.size);
    }
    
    private boolean nextToAir(final BlockVector3 blockVector3) {
        return this.getExtent().getBlock(blockVector3.add(1, 0, 0)).toBaseBlock().getMaterial().isAir() || this.getExtent().getBlock(blockVector3.add(-1, 0, 0)).toBaseBlock().getMaterial().isAir() || this.getExtent().getBlock(blockVector3.add(0, 1, 0)).toBaseBlock().getMaterial().isAir() || this.getExtent().getBlock(blockVector3.add(0, -1, 0)).toBaseBlock().getMaterial().isAir() || this.getExtent().getBlock(blockVector3.add(0, 0, 1)).toBaseBlock().getMaterial().isAir() || this.getExtent().getBlock(blockVector3.add(0, 0, -1)).toBaseBlock().getMaterial().isAir();
    }
}
