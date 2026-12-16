// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions;

import com.sk89q.worldedit.regions.iterator.FlatRegionIterator;
import com.sk89q.worldedit.regions.iterator.FlatRegion3DIterator;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import java.math.RoundingMode;
import java.math.BigDecimal;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.List;

public class Polygonal2DRegion extends AbstractRegion implements FlatRegion
{
    private List<BlockVector2> points;
    private BlockVector2 min;
    private BlockVector2 max;
    private int minY;
    private int maxY;
    private boolean hasY;
    
    public Polygonal2DRegion() {
        this((World)null);
    }
    
    public Polygonal2DRegion(final World world) {
        this(world, Collections.emptyList(), 0, 0);
        this.hasY = false;
    }
    
    public Polygonal2DRegion(final World world, final List<BlockVector2> points, final int minY, final int maxY) {
        super(world);
        this.hasY = false;
        this.points = new ArrayList<BlockVector2>(points);
        this.minY = minY;
        this.maxY = maxY;
        this.hasY = true;
        this.recalculate();
    }
    
    public Polygonal2DRegion(final Polygonal2DRegion region) {
        this(region.world, region.points, region.minY, region.maxY);
        this.hasY = region.hasY;
    }
    
    public List<BlockVector2> getPoints() {
        return Collections.unmodifiableList((List<? extends BlockVector2>)this.points);
    }
    
    protected void recalculate() {
        if (this.points.isEmpty()) {
            this.min = BlockVector2.ZERO;
            this.minY = 0;
            this.max = BlockVector2.ZERO;
            this.maxY = 0;
            return;
        }
        int minX = this.points.get(0).getBlockX();
        int minZ = this.points.get(0).getBlockZ();
        int maxX = this.points.get(0).getBlockX();
        int maxZ = this.points.get(0).getBlockZ();
        for (final BlockVector2 v : this.points) {
            final int x = v.getBlockX();
            final int z = v.getBlockZ();
            if (x < minX) {
                minX = x;
            }
            if (z < minZ) {
                minZ = z;
            }
            if (x > maxX) {
                maxX = x;
            }
            if (z > maxZ) {
                maxZ = z;
            }
        }
        final int oldMinY = this.minY;
        final int oldMaxY = this.maxY;
        this.minY = Math.min(oldMinY, oldMaxY);
        this.maxY = Math.max(oldMinY, oldMaxY);
        this.minY = Math.min(Math.max(this.getWorldMinY(), this.minY), this.getWorldMaxY());
        this.maxY = Math.min(Math.max(this.getWorldMinY(), this.maxY), this.getWorldMaxY());
        this.min = BlockVector2.at(minX, minZ);
        this.max = BlockVector2.at(maxX, maxZ);
    }
    
    public void addPoint(final BlockVector2 position) {
        this.points.add(position);
        this.recalculate();
    }
    
    public void addPoint(final BlockVector3 position) {
        this.points.add(BlockVector2.at(position.getBlockX(), position.getBlockZ()));
        this.recalculate();
    }
    
    @Override
    public int getMinimumY() {
        return this.minY;
    }
    
    public void setMinimumY(final int y) {
        this.hasY = true;
        this.minY = y;
        this.recalculate();
    }
    
    @Override
    public int getMaximumY() {
        return this.maxY;
    }
    
    public void setMaximumY(final int y) {
        this.hasY = true;
        this.maxY = y;
        this.recalculate();
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return this.min.toBlockVector3(this.minY);
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return this.max.toBlockVector3(this.maxY);
    }
    
    @Override
    public long getVolume() {
        long area = 0L;
        int j = this.points.size() - 1;
        for (int i = 0; i < this.points.size(); ++i) {
            final long x = this.points.get(j).getBlockX() + this.points.get(i).getBlockX();
            final long z = this.points.get(j).getBlockZ() - this.points.get(i).getBlockZ();
            area += x * z;
            j = i;
        }
        return BigDecimal.valueOf(area).multiply(BigDecimal.valueOf(0.5)).abs().setScale(0, RoundingMode.FLOOR).longValue() * (this.maxY - this.minY + 1);
    }
    
    @Override
    public int getWidth() {
        return this.max.getBlockX() - this.min.getBlockX() + 1;
    }
    
    @Override
    public int getHeight() {
        return this.maxY - this.minY + 1;
    }
    
    @Override
    public int getLength() {
        return this.max.getBlockZ() - this.min.getBlockZ() + 1;
    }
    
    @Override
    public void expand(final BlockVector3... changes) throws RegionOperationException {
        for (final BlockVector3 change : changes) {
            if (change.getBlockX() != 0 || change.getBlockZ() != 0) {
                throw new RegionOperationException(Caption.of("worldedit.selection.polygon2d.error.expand-only-vertical", new Object[0]));
            }
            final int changeY = change.getBlockY();
            if (changeY > 0) {
                this.maxY += changeY;
            }
            else {
                this.minY += changeY;
            }
        }
        this.recalculate();
    }
    
    @Override
    public void contract(final BlockVector3... changes) throws RegionOperationException {
        for (final BlockVector3 change : changes) {
            if (change.getBlockX() != 0 || change.getBlockZ() != 0) {
                throw new RegionOperationException(Caption.of("worldedit.selection.polygon2d.error.contract-only-vertical", new Object[0]));
            }
            final int changeY = change.getBlockY();
            if (changeY > 0) {
                this.minY += changeY;
            }
            else {
                this.maxY += changeY;
            }
        }
        this.recalculate();
    }
    
    @Override
    public void shift(final BlockVector3 change) throws RegionOperationException {
        final double changeX = change.getX();
        final double changeY = change.getY();
        final double changeZ = change.getZ();
        for (int i = 0; i < this.points.size(); ++i) {
            final BlockVector2 point = this.points.get(i);
            this.points.set(i, BlockVector2.at(point.getX() + changeX, point.getZ() + changeZ));
        }
        this.minY += (int)changeY;
        this.maxY += (int)changeY;
        this.recalculate();
    }
    
    @Override
    public boolean contains(final int targetX, final int targetZ) {
        boolean inside = false;
        final int npoints = this.points.size();
        int xOld = this.points.get(npoints - 1).getBlockX();
        int zOld = this.points.get(npoints - 1).getBlockZ();
        for (int i = 0; i < npoints; ++i) {
            final int xNew = this.points.get(i).getBlockX();
            final int zNew = this.points.get(i).getBlockZ();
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
    public boolean contains(final BlockVector3 position) {
        return contains(this.points, this.minY, this.maxY, position);
    }
    
    public static boolean contains(final List<BlockVector2> points, final int minY, final int maxY, final BlockVector3 pt) {
        if (points.size() < 3) {
            return false;
        }
        final int targetX = pt.getBlockX();
        final int targetY = pt.getBlockY();
        final int targetZ = pt.getBlockZ();
        if (targetY < minY || targetY > maxY) {
            return false;
        }
        boolean inside = false;
        final int npoints = points.size();
        int xOld = points.get(npoints - 1).getBlockX();
        int zOld = points.get(npoints - 1).getBlockZ();
        for (int i = 0; i < npoints; ++i) {
            final int xNew = points.get(i).getBlockX();
            final int zNew = points.get(i).getBlockZ();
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
    public int size() {
        return this.points.size();
    }
    
    public boolean expandY(final int y) {
        if (!this.hasY) {
            this.minY = y;
            this.maxY = y;
            return this.hasY = true;
        }
        if (y < this.minY) {
            this.minY = y;
            return true;
        }
        if (y > this.maxY) {
            this.maxY = y;
            return true;
        }
        return false;
    }
    
    @Override
    public Iterator<BlockVector3> iterator() {
        return new FlatRegion3DIterator(this);
    }
    
    @Override
    public Iterable<BlockVector2> asFlatRegion() {
        return () -> new FlatRegionIterator(this);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        final List<BlockVector2> pts = this.getPoints();
        final Iterator<BlockVector2> it = pts.iterator();
        while (it.hasNext()) {
            final BlockVector2 current = it.next();
            sb.append("(").append(current.getBlockX()).append(", ").append(current.getBlockZ()).append(")");
            if (it.hasNext()) {
                sb.append(" - ");
            }
        }
        sb.append(" * (").append(this.minY).append(" - ").append(this.maxY).append(")");
        return sb.toString();
    }
    
    @Override
    public Polygonal2DRegion clone() {
        final Polygonal2DRegion clone = (Polygonal2DRegion)super.clone();
        clone.points = new ArrayList<BlockVector2>(this.points);
        return clone;
    }
    
    @Override
    public List<BlockVector2> polygonize(final int maxPoints) {
        if (maxPoints >= 0 && maxPoints < this.points.size()) {
            throw new IllegalArgumentException("Cannot polygonize a this Polygonal2DRegion into the amount of points given.");
        }
        return this.points;
    }
    
    @Override
    public boolean containsEntireCuboid(final int bx, final int tx, final int by, final int ty, final int bz, final int tz) {
        for (int x = bx; x <= tx; ++x) {
            if (!this.contains(x, 0, bz)) {
                return false;
            }
        }
        for (int x = bx; x <= tx; ++x) {
            if (!this.contains(x, 0, tz)) {
                return false;
            }
        }
        for (int z = bz; z <= tz; ++z) {
            if (!this.contains(bx, 0, z)) {
                return false;
            }
        }
        for (int z = bz; z <= tz; ++z) {
            if (!this.contains(tx, 0, z)) {
                return false;
            }
        }
        return true;
    }
}
