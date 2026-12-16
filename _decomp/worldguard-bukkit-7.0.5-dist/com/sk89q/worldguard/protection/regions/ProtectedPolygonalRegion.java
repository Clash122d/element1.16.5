// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.regions;

import java.awt.Shape;
import java.awt.Polygon;
import java.awt.geom.Area;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.ArrayList;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.List;
import com.sk89q.worldedit.math.BlockVector2;
import com.google.common.collect.ImmutableList;

public class ProtectedPolygonalRegion extends ProtectedRegion
{
    private final ImmutableList<BlockVector2> points;
    private final int minY;
    private final int maxY;
    
    public ProtectedPolygonalRegion(final String id, final List<BlockVector2> points, final int minY, final int maxY) {
        this(id, false, points, minY, maxY);
    }
    
    public ProtectedPolygonalRegion(final String id, final boolean transientRegion, final List<BlockVector2> points, final int minY, final int maxY) {
        super(id, transientRegion);
        final ImmutableList<BlockVector2> immutablePoints = (ImmutableList<BlockVector2>)ImmutableList.copyOf((Collection)points);
        this.setMinMaxPoints((List<BlockVector2>)immutablePoints, minY, maxY);
        this.points = immutablePoints;
        this.minY = this.min.getBlockY();
        this.maxY = this.max.getBlockY();
    }
    
    private void setMinMaxPoints(final List<BlockVector2> points2D, final int minY, final int maxY) {
        Preconditions.checkNotNull((Object)points2D);
        final List<BlockVector3> points = new ArrayList<BlockVector3>();
        int y = minY;
        for (final BlockVector2 point2D : points2D) {
            points.add(BlockVector3.at(point2D.getBlockX(), y, point2D.getBlockZ()));
            y = maxY;
        }
        this.setMinMaxPoints(points);
    }
    
    @Override
    public boolean isPhysicalArea() {
        return true;
    }
    
    @Override
    public List<BlockVector2> getPoints() {
        return (List<BlockVector2>)this.points;
    }
    
    @Override
    public boolean contains(final BlockVector3 position) {
        Preconditions.checkNotNull((Object)position);
        final int targetX = position.getBlockX();
        final int targetY = position.getBlockY();
        final int targetZ = position.getBlockZ();
        if (targetY < this.minY || targetY > this.maxY) {
            return false;
        }
        if (targetX < this.min.getBlockX() || targetX > this.max.getBlockX() || targetZ < this.min.getBlockZ() || targetZ > this.max.getBlockZ()) {
            return false;
        }
        boolean inside = false;
        final int npoints = this.points.size();
        int xOld = ((BlockVector2)this.points.get(npoints - 1)).getBlockX();
        int zOld = ((BlockVector2)this.points.get(npoints - 1)).getBlockZ();
        for (int i = 0; i < npoints; ++i) {
            final int xNew = ((BlockVector2)this.points.get(i)).getBlockX();
            final int zNew = ((BlockVector2)this.points.get(i)).getBlockZ();
            if (xNew == targetX && zNew == targetZ) {
                return true;
            }
            int x1;
            int x2;
            int z1;
            int z2;
            if (xNew > xOld) {
                x1 = xOld;
                x2 = xNew;
                z1 = zOld;
                z2 = zNew;
            }
            else {
                x1 = xNew;
                x2 = xOld;
                z1 = zNew;
                z2 = zOld;
            }
            if (x1 <= targetX && targetX <= x2) {
                final long crossproduct = (targetZ - (long)z1) * (x2 - x1) - (z2 - (long)z1) * (targetX - x1);
                if (crossproduct == 0L) {
                    if (z1 <= targetZ == targetZ <= z2) {
                        return true;
                    }
                }
                else if (crossproduct < 0L && x1 != targetX) {
                    inside = !inside;
                }
            }
            xOld = xNew;
            zOld = zNew;
        }
        return inside;
    }
    
    @Override
    public RegionType getType() {
        return RegionType.POLYGON;
    }
    
    @Override
    Area toArea() {
        final List<BlockVector2> points = this.getPoints();
        final int numPoints = points.size();
        final int[] xCoords = new int[numPoints];
        final int[] yCoords = new int[numPoints];
        int i = 0;
        for (final BlockVector2 point : points) {
            xCoords[i] = point.getBlockX();
            yCoords[i] = point.getBlockZ();
            ++i;
        }
        final Polygon polygon = new Polygon(xCoords, yCoords, numPoints);
        return new Area(polygon);
    }
    
    @Override
    public int volume() {
        return 0;
    }
}
