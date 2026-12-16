// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions;

import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.extent.filter.block.ChunkFilterBlock;
import com.fastasyncworldedit.core.queue.Filter;
import com.fastasyncworldedit.core.queue.IChunk;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.geom.Polygons;
import java.util.List;
import com.sk89q.worldedit.regions.iterator.FlatRegionIterator;
import com.sk89q.worldedit.regions.iterator.FlatRegion3DIterator;
import java.util.Iterator;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import java.math.RoundingMode;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.World;
import java.math.BigDecimal;
import com.sk89q.worldedit.math.Vector2;
import com.sk89q.worldedit.math.BlockVector2;

public class CylinderRegion extends AbstractRegion implements FlatRegion
{
    private BlockVector2 center;
    private Vector2 radius;
    private Vector2 radiusInverse;
    private int minY;
    private int maxY;
    private boolean hasY;
    private static final BigDecimal PI;
    
    public CylinderRegion() {
        this((World)null);
    }
    
    public CylinderRegion(final World world) {
        this(world, BlockVector3.ZERO, Vector2.ZERO, 0, 0);
        this.hasY = false;
    }
    
    public CylinderRegion(final World world, final BlockVector3 center, final Vector2 radius, final int minY, final int maxY) {
        super(world);
        this.hasY = false;
        this.setCenter(center.toBlockVector2());
        this.setRadius(radius);
        this.minY = minY;
        this.maxY = maxY;
        this.hasY = true;
    }
    
    public CylinderRegion(final BlockVector3 center, final Vector2 radius, final int minY, final int maxY) {
        super(null);
        this.hasY = false;
        this.setCenter(center.toBlockVector2());
        this.setRadius(radius);
        this.minY = minY;
        this.maxY = maxY;
        this.hasY = true;
    }
    
    public CylinderRegion(final CylinderRegion region) {
        this(region.world, region.getCenter().toBlockPoint(), region.getRadius(), region.minY, region.maxY);
        this.hasY = region.hasY;
    }
    
    @Override
    public Vector3 getCenter() {
        return this.center.toVector3((this.maxY + this.minY) / 2);
    }
    
    public void setCenter(final BlockVector2 center) {
        this.center = center;
    }
    
    public Vector2 getRadius() {
        return this.radius.subtract(0.5, 0.5);
    }
    
    public void setRadius(final Vector2 radius) {
        this.radius = radius.add(0.5, 0.5);
        this.radiusInverse = Vector2.ONE.divide(radius);
    }
    
    public void extendRadius(final Vector2 minRadius) {
        this.setRadius(minRadius.getMaximum(this.getRadius()));
    }
    
    public void setMinimumY(final int y) {
        this.hasY = true;
        this.minY = y;
    }
    
    public void setMaximumY(final int y) {
        this.hasY = true;
        this.maxY = y;
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return this.center.toVector2().subtract(this.getRadius()).toVector3(this.minY).toBlockPoint();
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return this.center.toVector2().add(this.getRadius()).toVector3(this.maxY).toBlockPoint();
    }
    
    @Override
    public int getMaximumY() {
        return this.maxY;
    }
    
    @Override
    public int getMinimumY() {
        return this.minY;
    }
    
    @Override
    public long getVolume() {
        return BigDecimal.valueOf(this.radius.getX()).multiply(BigDecimal.valueOf(this.radius.getZ())).multiply(CylinderRegion.PI).multiply(BigDecimal.valueOf(this.getHeight())).setScale(0, RoundingMode.FLOOR).longValue();
    }
    
    @Override
    public int getWidth() {
        return (int)(2.0 * this.radius.getX());
    }
    
    @Override
    public int getHeight() {
        return this.maxY - this.minY + 1;
    }
    
    @Override
    public int getLength() {
        return (int)(2.0 * this.radius.getZ());
    }
    
    private BlockVector2 calculateDiff2D(final BlockVector3... changes) throws RegionOperationException {
        BlockVector2 diff = BlockVector2.ZERO;
        for (final BlockVector3 change : changes) {
            diff = diff.add(change.toBlockVector2());
        }
        if ((diff.getBlockX() & 0x1) + (diff.getBlockZ() & 0x1) != 0) {
            throw new RegionOperationException(Caption.of("worldedit.selection.cylinder.error.even-horizontal", new Object[0]));
        }
        return diff.divide(2).floor();
    }
    
    private BlockVector2 calculateChanges2D(final BlockVector3... changes) {
        BlockVector2 total = BlockVector2.ZERO;
        for (final BlockVector3 change : changes) {
            total = total.add(change.toBlockVector2().abs());
        }
        return total.divide(2).floor();
    }
    
    @Override
    public void expand(final BlockVector3... changes) throws RegionOperationException {
        this.center = this.center.add(this.calculateDiff2D(changes));
        this.radius = this.radius.add(this.calculateChanges2D(changes).toVector2());
        this.radiusInverse = Vector2.ONE.divide(this.radius);
        for (final BlockVector3 change : changes) {
            final int changeY = change.getBlockY();
            if (changeY > 0) {
                this.maxY += changeY;
            }
            else {
                this.minY += changeY;
            }
        }
    }
    
    @Override
    public void contract(final BlockVector3... changes) throws RegionOperationException {
        this.center = this.center.subtract(this.calculateDiff2D(changes));
        final Vector2 newRadius = this.radius.subtract(this.calculateChanges2D(changes).toVector2());
        this.radius = Vector2.at(1.5, 1.5).getMaximum(newRadius);
        this.radiusInverse = Vector2.ONE.divide(this.radius);
        for (final BlockVector3 change : changes) {
            final int height = this.maxY - this.minY;
            final int changeY = change.getBlockY();
            if (changeY > 0) {
                this.minY += Math.min(height, changeY);
            }
            else {
                this.maxY += Math.max(-height, changeY);
            }
        }
    }
    
    @Override
    public void shift(final BlockVector3 change) throws RegionOperationException {
        this.center = this.center.add(change.toBlockVector2());
        final int changeY = change.getBlockY();
        this.maxY += changeY;
        this.minY += changeY;
    }
    
    @Override
    public boolean contains(final int x, final int y, final int z) {
        return y >= this.minY && y <= this.maxY && this.contains(x, z);
    }
    
    @Override
    public boolean contains(final int x, final int z) {
        final double dx = Math.abs(x - this.center.getBlockX()) * this.radiusInverse.getX();
        final double dz = Math.abs(z - this.center.getBlockZ()) * this.radiusInverse.getZ();
        return dx * dx + dz * dz <= 1.0;
    }
    
    @Override
    public boolean contains(final BlockVector3 position) {
        return this.contains(position.getX(), position.getY(), position.getZ());
    }
    
    public boolean setY(final int y) {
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
        return this.center + " - " + this.radius + "(" + this.minY + ", " + this.maxY;
    }
    
    @Override
    public CylinderRegion clone() {
        return (CylinderRegion)super.clone();
    }
    
    @Override
    public List<BlockVector2> polygonize(final int maxPoints) {
        return Polygons.polygonizeCylinder(this.center, this.radius, maxPoints);
    }
    
    public static CylinderRegion createRadius(final Extent extent, final BlockVector3 center, final double radius) {
        Preconditions.checkNotNull((Object)extent);
        Preconditions.checkNotNull((Object)center);
        final Vector2 radiusVec = Vector2.at(radius, radius);
        final int minY = extent.getMinimumPoint().getBlockY();
        final int maxY = extent.getMaximumPoint().getBlockY();
        return new CylinderRegion(center, radiusVec, minY, maxY);
    }
    
    @Override
    public void filter(final IChunk chunk, final Filter filter, final ChunkFilterBlock block, final IChunkGet get, final IChunkSet set, final boolean full) {
        final int bcx = chunk.getX() >> 4;
        final int bcz = chunk.getZ() >> 4;
        final int tcx = bcx + 15;
        final int tcz = bcz + 15;
        if (this.contains(bcx, bcz) && this.contains(tcx, tcz)) {
            this.filter(chunk, filter, block, get, set, this.minY, this.maxY, full);
            return;
        }
        super.filter(chunk, filter, block, get, set, full);
    }
    
    static {
        PI = BigDecimal.valueOf(3.141592653589793);
    }
}
