// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.regions;

import com.sk89q.worldguard.util.MathUtils;
import java.awt.Shape;
import java.awt.Rectangle;
import java.awt.geom.Area;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldguard.WorldGuard;
import java.util.List;
import java.util.ArrayList;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.BlockVector3;

public class ProtectedCuboidRegion extends ProtectedRegion
{
    public ProtectedCuboidRegion(final String id, final BlockVector3 pt1, final BlockVector3 pt2) {
        this(id, false, pt1, pt2);
    }
    
    public ProtectedCuboidRegion(final String id, final boolean transientRegion, final BlockVector3 pt1, final BlockVector3 pt2) {
        super(id, transientRegion);
        this.setMinMaxPoints(pt1, pt2);
    }
    
    private void setMinMaxPoints(final BlockVector3 position1, final BlockVector3 position2) {
        Preconditions.checkNotNull((Object)position1);
        Preconditions.checkNotNull((Object)position2);
        final List<BlockVector3> points = new ArrayList<BlockVector3>();
        points.add(position1);
        points.add(position2);
        this.setMinMaxPoints(points);
    }
    
    @Deprecated
    public void setMinimumPoint(final BlockVector3 position) {
        WorldGuard.logger.warning("ProtectedCuboidRegion#setMinimumPoint call ignored. Mutating regions leads to undefined behavior.");
    }
    
    @Deprecated
    public void setMaximumPoint(final BlockVector3 position) {
        WorldGuard.logger.warning("ProtectedCuboidRegion#setMaximumPoint call ignored. Mutating regions leads to undefined behavior.");
    }
    
    @Override
    public boolean isPhysicalArea() {
        return true;
    }
    
    @Override
    public List<BlockVector2> getPoints() {
        final List<BlockVector2> pts = new ArrayList<BlockVector2>();
        final int x1 = this.min.getBlockX();
        final int x2 = this.max.getBlockX();
        final int z1 = this.min.getBlockZ();
        final int z2 = this.max.getBlockZ();
        pts.add(BlockVector2.at(x1, z1));
        pts.add(BlockVector2.at(x2, z1));
        pts.add(BlockVector2.at(x2, z2));
        pts.add(BlockVector2.at(x1, z2));
        return pts;
    }
    
    @Override
    public boolean contains(final BlockVector3 pt) {
        final double x = pt.getX();
        final double y = pt.getY();
        final double z = pt.getZ();
        return x >= this.min.getBlockX() && x < this.max.getBlockX() + 1 && y >= this.min.getBlockY() && y < this.max.getBlockY() + 1 && z >= this.min.getBlockZ() && z < this.max.getBlockZ() + 1;
    }
    
    @Override
    public RegionType getType() {
        return RegionType.CUBOID;
    }
    
    @Override
    Area toArea() {
        final int x = this.getMinimumPoint().getBlockX();
        final int z = this.getMinimumPoint().getBlockZ();
        final int width = this.getMaximumPoint().getBlockX() - x + 1;
        final int height = this.getMaximumPoint().getBlockZ() - z + 1;
        return new Area(new Rectangle(x, z, width, height));
    }
    
    @Override
    protected boolean intersects(final ProtectedRegion region, final Area thisArea) {
        if (region instanceof ProtectedCuboidRegion) {
            return this.intersectsBoundingBox(region);
        }
        return super.intersects(region, thisArea);
    }
    
    @Override
    public int volume() {
        final int xLength = this.max.getBlockX() - this.min.getBlockX() + 1;
        final int yLength = this.max.getBlockY() - this.min.getBlockY() + 1;
        final int zLength = this.max.getBlockZ() - this.min.getBlockZ() + 1;
        try {
            long v = MathUtils.checkedMultiply(xLength, yLength);
            v = MathUtils.checkedMultiply(v, zLength);
            if (v > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int)v;
        }
        catch (final ArithmeticException e) {
            return Integer.MAX_VALUE;
        }
    }
}
