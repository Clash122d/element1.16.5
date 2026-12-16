// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions;

import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.queue.IChunk;
import com.fastasyncworldedit.core.queue.IBlocks;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.extent.filter.block.ChunkFilterBlock;
import com.fastasyncworldedit.core.queue.Filter;
import java.util.HashSet;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Set;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import java.math.RoundingMode;
import com.sk89q.worldedit.world.World;
import java.math.BigDecimal;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.BlockVector3;

public class EllipsoidRegion extends AbstractRegion
{
    private BlockVector3 center;
    private Vector3 radius;
    private Vector3 radiusSqr;
    private Vector3 inverseRadiusSqr;
    private int radiusLengthSqr;
    private boolean sphere;
    private static final BigDecimal ELLIPSOID_BASE_MULTIPLIER;
    
    public EllipsoidRegion(final BlockVector3 pos1, final Vector3 pos2) {
        this(null, pos1, pos2);
    }
    
    public EllipsoidRegion(final World world, final BlockVector3 center, final Vector3 radius) {
        super(world);
        this.center = center;
        this.setRadius(radius);
    }
    
    public EllipsoidRegion(final EllipsoidRegion ellipsoidRegion) {
        this(ellipsoidRegion.world, ellipsoidRegion.center, ellipsoidRegion.getRadius());
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return this.center.toVector3().subtract(this.getRadius()).toBlockPoint();
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return this.center.toVector3().add(this.getRadius()).toBlockPoint();
    }
    
    @Override
    public long getVolume() {
        return EllipsoidRegion.ELLIPSOID_BASE_MULTIPLIER.multiply(BigDecimal.valueOf(this.radius.getX())).multiply(BigDecimal.valueOf(this.radius.getY())).multiply(BigDecimal.valueOf(this.radius.getZ())).setScale(0, RoundingMode.FLOOR).longValue();
    }
    
    @Override
    public int getWidth() {
        return (int)(2.0 * this.radius.getX());
    }
    
    @Override
    public int getHeight() {
        return (int)(2.0 * this.radius.getY());
    }
    
    @Override
    public int getLength() {
        return (int)(2.0 * this.radius.getZ());
    }
    
    private BlockVector3 calculateDiff(final BlockVector3... changes) throws RegionOperationException {
        final BlockVector3 diff = BlockVector3.ZERO.add(changes);
        if ((diff.getBlockX() & 0x1) + (diff.getBlockY() & 0x1) + (diff.getBlockZ() & 0x1) != 0) {
            throw new RegionOperationException(Caption.of("worldedit.selection.ellipsoid.error.even-horizontal", new Object[0]));
        }
        return diff.divide(2).floor();
    }
    
    private Vector3 calculateChanges(final BlockVector3... changes) {
        Vector3 total = Vector3.ZERO;
        for (final BlockVector3 change : changes) {
            total = total.add(change.abs().toVector3());
        }
        return total.divide(2.0).floor();
    }
    
    @Override
    public void expand(final BlockVector3... changes) throws RegionOperationException {
        this.center = this.center.add(this.calculateDiff(changes));
        this.setRadius(this.radius.add(this.calculateChanges(changes)));
    }
    
    @Override
    public void contract(final BlockVector3... changes) throws RegionOperationException {
        this.center = this.center.subtract(this.calculateDiff(changes));
        final Vector3 newRadius = this.radius.subtract(this.calculateChanges(changes));
        this.setRadius(Vector3.at(1.5, 1.5, 1.5).getMaximum(newRadius));
    }
    
    @Override
    public void shift(final BlockVector3 change) throws RegionOperationException {
        this.center = this.center.add(change);
    }
    
    @Override
    public Vector3 getCenter() {
        return this.center.toVector3();
    }
    
    public void setCenter(final BlockVector3 center) {
        this.center = center;
    }
    
    public Vector3 getRadius() {
        return this.radius.subtract(0.5, 0.5, 0.5);
    }
    
    public void setRadius(final Vector3 radius) {
        this.radius = radius.add(0.5, 0.5, 0.5);
        this.radiusSqr = radius.multiply(radius);
        this.radiusLengthSqr = (int)this.radiusSqr.getX();
        this.sphere = (radius.getY() == radius.getX() && radius.getX() == radius.getZ());
        this.inverseRadiusSqr = Vector3.ONE.divide(this.radiusSqr);
    }
    
    @Override
    public Set<BlockVector2> getChunks() {
        final Set<BlockVector2> chunks = new HashSet<BlockVector2>();
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        final int centerY = this.center.getBlockY();
        for (int x = min.getBlockX(); x <= max.getBlockX(); ++x) {
            for (int z = min.getBlockZ(); z <= max.getBlockZ(); ++z) {
                if (this.contains(x, centerY, z)) {
                    chunks.add(BlockVector2.at(x >> 4, z >> 4));
                }
            }
        }
        return chunks;
    }
    
    @Override
    public boolean contains(final int x, final int y, final int z) {
        final int cx = x - this.center.getBlockX();
        final int cx2 = cx * cx;
        if (cx2 > this.radiusSqr.getBlockX()) {
            return false;
        }
        final int cz = z - this.center.getBlockZ();
        final int cz2 = cz * cz;
        if (cz2 > this.radiusSqr.getBlockZ()) {
            return false;
        }
        final int cy = y - this.center.getBlockY();
        final int cy2 = cy * cy;
        if (this.radiusSqr.getBlockY() < this.getWorldMaxY() && cy2 > this.radiusSqr.getBlockY()) {
            return false;
        }
        if (this.sphere) {
            return cx2 + cy2 + cz2 <= this.radiusLengthSqr;
        }
        final double cxd = cx2 * this.inverseRadiusSqr.getX();
        final double cyd = cy2 * this.inverseRadiusSqr.getY();
        final double czd = cz2 * this.inverseRadiusSqr.getZ();
        return cxd + cyd + czd <= 1.0;
    }
    
    @Override
    public boolean contains(final BlockVector3 position) {
        return this.contains(position.getX(), position.getY(), position.getZ());
    }
    
    @Override
    public boolean contains(final int x, final int z) {
        final int cx = x - this.center.getBlockX();
        final int cx2 = cx * cx;
        if (cx2 > this.radiusSqr.getBlockX()) {
            return false;
        }
        final int cz = z - this.center.getBlockZ();
        final int cz2 = cz * cz;
        if (cz2 > this.radiusSqr.getBlockZ()) {
            return false;
        }
        final double cxd = cx2 * this.inverseRadiusSqr.getX();
        final double czd = cz2 * this.inverseRadiusSqr.getZ();
        return cxd + czd <= 1.0;
    }
    
    @Override
    public String toString() {
        return this.center + " - " + this.getRadius();
    }
    
    public void extendRadius(final Vector3 minRadius) {
        this.setRadius(minRadius.getMaximum(this.getRadius()));
    }
    
    @Override
    public EllipsoidRegion clone() {
        return (EllipsoidRegion)super.clone();
    }
    
    private void filterSpherePartial(final int y1, final int y2, final int bx, final int bz, final Filter filter, final ChunkFilterBlock block, final IChunkGet get, final IChunkSet set) {
        int minSection = y1 >> 4;
        int maxSection = y2 >> 4;
        final int yStart = y1 & 0xF;
        final int yEnd = y2 & 0xF;
        if (minSection == maxSection) {
            this.filterSpherePartial(minSection, 0, 15, bx, bz, filter, block, get, set);
        }
        if (yStart != this.getWorldMinY()) {
            this.filterSpherePartial(minSection, yStart, 15, bx, bz, filter, block, get, set);
            ++minSection;
        }
        if (yEnd != 15) {
            this.filterSpherePartial(maxSection, 0, yEnd, bx, bz, filter, block, get, set);
            --maxSection;
        }
        for (int layer = minSection; layer <= maxSection; ++layer) {
            this.filterSpherePartial(layer, 0, 15, bx, bz, filter, block, get, set);
        }
    }
    
    private void filterSpherePartial(final int layer, final int y1, final int y2, final int bx, final int bz, final Filter filter, final ChunkFilterBlock block, final IChunkGet get, final IChunkSet set) {
        final int cx = this.center.getBlockX();
        final int cy = this.center.getBlockY();
        final int cz = this.center.getBlockZ();
        block.initLayer(get, set, layer);
        final int by = layer << 4;
        for (int y3 = y1, yy = by + y1; y3 <= y2; ++y3, ++yy) {
            final int diffY = cy - yy;
            final int remainderY = this.radiusLengthSqr - diffY * diffY;
            if (remainderY >= 0) {
                for (int z = 0; z < 16; ++z) {
                    final int zz = z + bz;
                    final int diffZ = cz - zz;
                    final int remainderZ = remainderY - diffZ * diffZ;
                    if (remainderZ >= 0) {
                        final int diffX = (int)Math.floor(Math.sqrt(remainderZ));
                        final int minX = Math.max(0, cx - diffX - bx);
                        final int maxX = Math.min(15, cx + diffX - bx);
                        block.filter(filter, minX, y3, z, maxX, y3, z);
                    }
                }
            }
        }
    }
    
    @Override
    public void filter(final IChunk chunk, final Filter filter, ChunkFilterBlock block, final IChunkGet get, final IChunkSet set, final boolean full) {
        final int cx = this.center.getBlockX();
        final int cz = this.center.getBlockZ();
        final int bx = chunk.getX() << 4;
        final int bz = chunk.getZ() << 4;
        final int tx = bx + 15;
        final int tz = bz + 15;
        final int cx2 = Math.abs(bx - cx);
        final int cx3 = Math.abs(tx - cx);
        final int cxMin = Math.min(cx2, cx3);
        final int cxMax = Math.max(cx2, cx3);
        final int cxMin2 = cxMin * cxMin;
        final int cxMax2 = cxMax * cxMax;
        final int cz2 = Math.abs(bz - cz);
        final int cz3 = Math.abs(tz - cz);
        final int czMin = Math.min(cz2, cz3);
        final int czMax = Math.max(cz2, cz3);
        final int czMin2 = czMin * czMin;
        final int czMax2 = czMax * czMax;
        if (this.sphere) {
            if (cxMin2 + czMin2 >= this.radiusLengthSqr) {
                super.filter(chunk, filter, block, get, set, full);
                return;
            }
            final int diffY2 = this.radiusLengthSqr - cxMax2 - czMax2;
            if (diffY2 < 0) {
                super.filter(chunk, filter, block, get, set, full);
                return;
            }
            block = block.initChunk(chunk.getX(), chunk.getZ());
            final int cy = this.center.getBlockY();
            final int diffYFull = MathMan.usqrt(diffY2);
            final int yBotFull = Math.max(this.getWorldMinY(), cy - diffYFull);
            final int yTopFull = Math.min(this.getWorldMaxY(), cy + diffYFull);
            if (yBotFull == yTopFull || yBotFull > yTopFull) {}
            this.filter(chunk, filter, block, get, set, yBotFull, yTopFull, full);
            if (yBotFull == this.getWorldMinY() && yTopFull == this.getWorldMaxY()) {
                return;
            }
            final int diffYPartial = MathMan.usqrt(this.radiusLengthSqr - cxMin * cxMin - czMin * czMin);
            if (yBotFull != this.getWorldMinY()) {
                final int yBotPartial = Math.max(this.getWorldMinY(), cy - diffYPartial);
                this.filterSpherePartial(yBotPartial, yBotFull - 1, bx, bz, filter, block, get, set);
            }
            if (yTopFull != this.getWorldMaxY()) {
                final int yTopPartial = Math.min(this.getWorldMaxY(), cy + diffYPartial);
                this.filterSpherePartial(yTopFull + 1, yTopPartial, bx, bz, filter, block, get, set);
            }
        }
        else {
            super.filter(chunk, filter, block, get, set, full);
        }
    }
    
    static {
        ELLIPSOID_BASE_MULTIPLIER = BigDecimal.valueOf(4.1887902047863905);
    }
}
