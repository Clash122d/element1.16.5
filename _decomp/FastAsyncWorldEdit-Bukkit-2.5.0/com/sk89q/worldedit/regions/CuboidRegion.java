// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions;

import java.util.Objects;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.extent.filter.block.ChunkFilterBlock;
import com.fastasyncworldedit.core.queue.Filter;
import com.fastasyncworldedit.core.queue.IChunk;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.math.BlockVectorSet;
import javax.annotation.Nonnull;
import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.AbstractSet;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Set;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.math.BlockVector3;

public class CuboidRegion extends AbstractRegion implements FlatRegion
{
    private int minX;
    private int minY;
    private int minZ;
    private int maxX;
    private int maxY;
    private int maxZ;
    private BlockVector3 pos1;
    private BlockVector3 pos2;
    
    public CuboidRegion(final BlockVector3 pos1, final BlockVector3 pos2) {
        this(null, pos1, pos2);
    }
    
    public CuboidRegion(final World world, final BlockVector3 pos1, final BlockVector3 pos2) {
        super(world);
        Preconditions.checkNotNull((Object)pos1);
        Preconditions.checkNotNull((Object)pos2);
        this.pos1 = pos1;
        this.pos2 = pos2;
        this.recalculate();
    }
    
    public CuboidRegion(final World world, final BlockVector3 pos1, final BlockVector3 pos2, final boolean clampY) {
        super(world);
        Preconditions.checkNotNull((Object)pos1);
        Preconditions.checkNotNull((Object)pos2);
        this.pos1 = pos1;
        this.pos2 = pos2;
        if (clampY) {
            this.recalculate();
        }
        else {
            this.recalculateNoClamp();
        }
    }
    
    public BlockVector3 getPos1() {
        return this.pos1;
    }
    
    public void setPos1(final BlockVector3 pos1) {
        this.pos1 = pos1;
        this.recalculate();
    }
    
    public BlockVector3 getPos2() {
        return this.pos2;
    }
    
    public void setPos2(final BlockVector3 pos2) {
        this.pos2 = pos2;
        this.recalculate();
    }
    
    protected void recalculate() {
        if (this.pos1 == null || this.pos2 == null) {
            return;
        }
        this.pos1 = this.pos1.clampY(this.getWorldMinY(), this.getWorldMaxY());
        this.pos2 = this.pos2.clampY(this.getWorldMinY(), this.getWorldMaxY());
        this.minX = Math.min(this.pos1.getX(), this.pos2.getX());
        this.minY = Math.min(this.pos1.getY(), this.pos2.getY());
        this.minZ = Math.min(this.pos1.getZ(), this.pos2.getZ());
        this.maxX = Math.max(this.pos1.getX(), this.pos2.getX());
        this.maxY = Math.max(this.pos1.getY(), this.pos2.getY());
        this.maxZ = Math.max(this.pos1.getZ(), this.pos2.getZ());
    }
    
    protected void recalculateNoClamp() {
        if (this.pos1 == null || this.pos2 == null) {
            return;
        }
        this.minX = Math.min(this.pos1.getX(), this.pos2.getX());
        this.minY = Math.min(this.pos1.getY(), this.pos2.getY());
        this.minZ = Math.min(this.pos1.getZ(), this.pos2.getZ());
        this.maxX = Math.max(this.pos1.getX(), this.pos2.getX());
        this.maxY = Math.max(this.pos1.getY(), this.pos2.getY());
        this.maxZ = Math.max(this.pos1.getZ(), this.pos2.getZ());
    }
    
    public Region getFaces() {
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        return new RegionIntersection(new Region[] { new CuboidRegion(this.pos1.withX(min.getX()), this.pos2.withX(min.getX())), new CuboidRegion(this.pos1.withX(max.getX()), this.pos2.withX(max.getX())), new CuboidRegion(this.pos1.withZ(min.getZ()), this.pos2.withZ(min.getZ())), new CuboidRegion(this.pos1.withZ(max.getZ()), this.pos2.withZ(max.getZ())), new CuboidRegion(this.pos1.withY(min.getY()), this.pos2.withY(min.getY())), new CuboidRegion(this.pos1.withY(max.getY()), this.pos2.withY(max.getY())) });
    }
    
    public Region getWalls() {
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        final BlockVector3 dimensions = this.getDimensions();
        if (dimensions.getX() <= 2 || dimensions.getZ() <= 2) {
            return new RegionIntersection(new Region[] { this });
        }
        return new RegionIntersection(new Region[] { new CuboidRegion(this.pos1.withX(min.getX()), this.pos2.withX(min.getX())), new CuboidRegion(this.pos1.withX(max.getX()), this.pos2.withX(max.getX())), new CuboidRegion(this.pos1.withZ(min.getZ()).add(BlockVector3.UNIT_X), this.pos2.withZ(min.getZ()).subtract(BlockVector3.UNIT_X)), new CuboidRegion(this.pos1.withZ(max.getZ()).add(BlockVector3.UNIT_X), this.pos2.withZ(max.getZ()).subtract(BlockVector3.UNIT_X)) });
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return this.pos1.getMinimum(this.pos2);
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return this.pos1.getMaximum(this.pos2);
    }
    
    @Override
    public CuboidRegion getBoundingBox() {
        return this;
    }
    
    @Override
    public int getMinimumY() {
        return this.minY;
    }
    
    @Override
    public int getMaximumY() {
        return this.maxY;
    }
    
    @Override
    public void expand(final BlockVector3... changes) {
        Preconditions.checkNotNull((Object)changes);
        for (final BlockVector3 change : changes) {
            if (change.getX() > 0) {
                if (Math.max(this.pos1.getX(), this.pos2.getX()) == this.pos1.getX()) {
                    this.pos1 = this.pos1.add(change.getX(), 0, 0);
                }
                else {
                    this.pos2 = this.pos2.add(change.getX(), 0, 0);
                }
            }
            else if (Math.min(this.pos1.getX(), this.pos2.getX()) == this.pos1.getX()) {
                this.pos1 = this.pos1.add(change.getX(), 0, 0);
            }
            else {
                this.pos2 = this.pos2.add(change.getX(), 0, 0);
            }
            if (change.getY() > 0) {
                if (Math.max(this.pos1.getY(), this.pos2.getY()) == this.pos1.getY()) {
                    this.pos1 = this.pos1.add(0, change.getY(), 0);
                }
                else {
                    this.pos2 = this.pos2.add(0, change.getY(), 0);
                }
            }
            else if (Math.min(this.pos1.getY(), this.pos2.getY()) == this.pos1.getY()) {
                this.pos1 = this.pos1.add(0, change.getY(), 0);
            }
            else {
                this.pos2 = this.pos2.add(0, change.getY(), 0);
            }
            if (change.getZ() > 0) {
                if (Math.max(this.pos1.getZ(), this.pos2.getZ()) == this.pos1.getZ()) {
                    this.pos1 = this.pos1.add(0, 0, change.getZ());
                }
                else {
                    this.pos2 = this.pos2.add(0, 0, change.getZ());
                }
            }
            else if (Math.min(this.pos1.getZ(), this.pos2.getZ()) == this.pos1.getZ()) {
                this.pos1 = this.pos1.add(0, 0, change.getZ());
            }
            else {
                this.pos2 = this.pos2.add(0, 0, change.getZ());
            }
        }
        this.recalculate();
    }
    
    @Override
    public void contract(final BlockVector3... changes) {
        Preconditions.checkNotNull((Object)changes);
        for (final BlockVector3 change : changes) {
            if (change.getX() < 0) {
                if (Math.max(this.pos1.getX(), this.pos2.getX()) == this.pos1.getX()) {
                    this.pos1 = this.pos1.add(change.getX(), 0, 0);
                }
                else {
                    this.pos2 = this.pos2.add(change.getX(), 0, 0);
                }
            }
            else if (Math.min(this.pos1.getX(), this.pos2.getX()) == this.pos1.getX()) {
                this.pos1 = this.pos1.add(change.getX(), 0, 0);
            }
            else {
                this.pos2 = this.pos2.add(change.getX(), 0, 0);
            }
            if (change.getY() < 0) {
                if (Math.max(this.pos1.getY(), this.pos2.getY()) == this.pos1.getY()) {
                    this.pos1 = this.pos1.add(0, change.getY(), 0);
                }
                else {
                    this.pos2 = this.pos2.add(0, change.getY(), 0);
                }
            }
            else if (Math.min(this.pos1.getY(), this.pos2.getY()) == this.pos1.getY()) {
                this.pos1 = this.pos1.add(0, change.getY(), 0);
            }
            else {
                this.pos2 = this.pos2.add(0, change.getY(), 0);
            }
            if (change.getZ() < 0) {
                if (Math.max(this.pos1.getZ(), this.pos2.getZ()) == this.pos1.getZ()) {
                    this.pos1 = this.pos1.add(0, 0, change.getZ());
                }
                else {
                    this.pos2 = this.pos2.add(0, 0, change.getZ());
                }
            }
            else if (Math.min(this.pos1.getZ(), this.pos2.getZ()) == this.pos1.getZ()) {
                this.pos1 = this.pos1.add(0, 0, change.getZ());
            }
            else {
                this.pos2 = this.pos2.add(0, 0, change.getZ());
            }
        }
        this.recalculate();
    }
    
    @Override
    public void shift(final BlockVector3 change) throws RegionOperationException {
        this.pos1 = this.pos1.add(change);
        this.pos2 = this.pos2.add(change);
        this.recalculate();
    }
    
    @Override
    public Set<BlockVector2> getChunks() {
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        final int maxX = max.getBlockX() >> 4;
        final int minX = min.getBlockX() >> 4;
        final int maxZ = max.getBlockZ() >> 4;
        final int minZ = min.getBlockZ() >> 4;
        final int size = (maxX - minX + 1) * (maxZ - minZ + 1);
        return new AbstractSet<BlockVector2>() {
            @Nonnull
            @Override
            public Iterator<BlockVector2> iterator() {
                return new Iterator<BlockVector2>() {
                    final int bx = minX;
                    final int bz = minZ;
                    final int tx = maxX;
                    final int tz = maxZ;
                    private int x = minX;
                    private int z = minZ;
                    int regionX = this.x >> 5;
                    int regionZ = this.z >> 5;
                    int rbx = Math.max(this.bx, this.regionX << 5);
                    int rbz = Math.max(this.bz, this.regionZ << 5);
                    int rtx = Math.min(this.tx, 31 + (this.regionX << 5));
                    int rtz = Math.min(this.tz, 31 + (this.regionZ << 5));
                    boolean hasNext = true;
                    
                    @Override
                    public boolean hasNext() {
                        return this.hasNext;
                    }
                    
                    @Override
                    public BlockVector2 next() {
                        final int curX = this.x;
                        final int curZ = this.z;
                        if (++this.x > this.rtx) {
                            if (++this.z > this.rtz) {
                                if (this.x > this.tx) {
                                    this.x = this.bx;
                                    if (this.z > this.tz) {
                                        if (!this.hasNext) {
                                            throw new NoSuchElementException("End of iterator") {
                                                @Override
                                                public Throwable fillInStackTrace() {
                                                    return this;
                                                }
                                            };
                                        }
                                        this.x = this.tx;
                                        this.hasNext = false;
                                        return BlockVector2.at(curX, curZ);
                                    }
                                }
                                else {
                                    this.z = this.rbz;
                                }
                                this.regionX = this.x >> 5;
                                this.regionZ = this.z >> 5;
                                this.rbx = Math.max(this.bx, this.regionX << 5);
                                this.rbz = Math.max(this.bz, this.regionZ << 5);
                                this.rtx = Math.min(this.tx, 31 + (this.regionX << 5));
                                this.rtz = Math.min(this.tz, 31 + (this.regionZ << 5));
                            }
                            else {
                                this.x = this.rbx;
                            }
                        }
                        return BlockVector2.at(curX, curZ);
                    }
                };
            }
            
            @Override
            public int size() {
                return size;
            }
            
            @Override
            public boolean contains(final Object o) {
                if (o instanceof final BlockVector2 cv) {
                    return cv.getX() >= minX && cv.getX() <= maxX && cv.getZ() >= minZ && cv.getZ() <= maxZ;
                }
                return false;
            }
        };
    }
    
    @Override
    public Set<BlockVector3> getChunkCubes() {
        final Set<BlockVector3> chunks = new BlockVectorSet();
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        for (int x = min.getBlockX() >> 4; x <= max.getBlockX() >> 4; ++x) {
            for (int z = min.getBlockZ() >> 4; z <= max.getBlockZ() >> 4; ++z) {
                for (int y = min.getBlockY() >> 4; y <= max.getBlockY() >> 4; ++y) {
                    chunks.add(BlockVector3.at(x, y, z));
                }
            }
        }
        return chunks;
    }
    
    @Override
    public boolean contains(final BlockVector3 position) {
        return this.contains(position.getX(), position.getY(), position.getZ());
    }
    
    @Override
    public boolean contains(final int x, final int y, final int z) {
        return x >= this.minX && x <= this.maxX && z >= this.minZ && z <= this.maxZ && y >= this.minY && y <= this.maxY;
    }
    
    @Override
    public boolean contains(final int x, final int z) {
        return x >= this.minX && x <= this.maxX && z >= this.minZ && z <= this.maxZ;
    }
    
    @Override
    public Iterator<BlockVector3> iterator() {
        if (Settings.settings().HISTORY.COMPRESSION_LEVEL >= 9) {
            return this.iterator_old();
        }
        return new Iterator<BlockVector3>() {
            final MutableBlockVector3 mutable = new MutableBlockVector3(0, 0, 0);
            private final BlockVector3 min = CuboidRegion.this.getMinimumPoint();
            private final BlockVector3 max = CuboidRegion.this.getMaximumPoint();
            final int bx = this.min.getBlockX();
            final int by = this.min.getBlockY();
            final int bz = this.min.getBlockZ();
            final int tx = this.max.getBlockX();
            final int ty = this.max.getBlockY();
            final int tz = this.max.getBlockZ();
            private int x = this.min.getBlockX();
            private int y = this.min.getBlockY();
            private int z = this.min.getBlockZ();
            int cx = this.x >> 4;
            int cz = this.z >> 4;
            int cbx = Math.max(this.bx, this.cx << 4);
            int cbz = Math.max(this.bz, this.cz << 4);
            int ctx = Math.min(this.tx, 15 + (this.cx << 4));
            int ctz = Math.min(this.tz, 15 + (this.cz << 4));
            boolean hasNext = true;
            
            @Override
            public boolean hasNext() {
                return this.hasNext;
            }
            
            @Override
            public BlockVector3 next() {
                this.mutable.mutX(this.x);
                this.mutable.mutY(this.y);
                this.mutable.mutZ(this.z);
                if (++this.x > this.ctx) {
                    if (++this.z > this.ctz) {
                        if (++this.y > this.ty) {
                            this.y = this.by;
                            if (this.x > this.tx) {
                                this.x = this.bx;
                                if (this.z > this.tz) {
                                    if (!this.hasNext) {
                                        throw new NoSuchElementException("End of iterator") {
                                            @Override
                                            public Throwable fillInStackTrace() {
                                                return this;
                                            }
                                        };
                                    }
                                    this.x = this.tx;
                                    this.y = this.ty;
                                    this.hasNext = false;
                                    return this.mutable;
                                }
                            }
                            else {
                                this.z = this.cbz;
                            }
                            this.cx = this.x >> 4;
                            this.cz = this.z >> 4;
                            this.cbx = Math.max(this.bx, this.cx << 4);
                            this.cbz = Math.max(this.bz, this.cz << 4);
                            this.ctx = Math.min(this.tx, 15 + (this.cx << 4));
                            this.ctz = Math.min(this.tz, 15 + (this.cz << 4));
                        }
                        else {
                            this.x = this.cbx;
                            this.z = this.cbz;
                        }
                    }
                    else {
                        this.x = this.cbx;
                    }
                }
                return this.mutable;
            }
        };
    }
    
    public Iterator<BlockVector3> iterator_old() {
        final MutableBlockVector3 mutable = new MutableBlockVector3(0, 0, 0);
        return new Iterator<BlockVector3>() {
            private final BlockVector3 min = CuboidRegion.this.getMinimumPoint();
            private final BlockVector3 max = CuboidRegion.this.getMaximumPoint();
            private int nextX = this.min.getBlockX();
            private int nextY = this.min.getBlockY();
            private int nextZ = this.min.getBlockZ();
            private boolean hasNext = true;
            
            @Override
            public boolean hasNext() {
                return this.hasNext;
            }
            
            @Override
            public BlockVector3 next() {
                mutable.mutX(this.nextX);
                mutable.mutY(this.nextY);
                mutable.mutZ(this.nextZ);
                if (++this.nextX > this.max.getBlockX()) {
                    this.nextX = this.min.getBlockX();
                    if (++this.nextZ > this.max.getBlockZ()) {
                        this.nextZ = this.min.getBlockZ();
                        if (++this.nextY > this.max.getBlockY()) {
                            if (!this.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            this.nextX = this.max.getBlockX();
                            this.nextZ = this.max.getBlockZ();
                            this.nextY = this.max.getBlockY();
                            this.hasNext = false;
                        }
                    }
                }
                return mutable;
            }
        };
    }
    
    @Override
    public Iterable<BlockVector2> asFlatRegion() {
        return () -> new Iterator<BlockVector2>() {
            private final BlockVector3 min;
            private final BlockVector3 max;
            private int nextX;
            private int nextZ;
            
            {
                this.min = CuboidRegion.this.getMinimumPoint();
                this.max = CuboidRegion.this.getMaximumPoint();
                this.nextX = this.min.getBlockX();
                this.nextZ = this.min.getBlockZ();
            }
            
            @Override
            public boolean hasNext() {
                return this.nextZ != Integer.MAX_VALUE;
            }
            
            @Override
            public BlockVector2 next() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                final BlockVector2 answer = BlockVector2.at(this.nextX, this.nextZ);
                if (++this.nextX > this.max.getBlockX()) {
                    this.nextX = this.min.getBlockX();
                    if (++this.nextZ > this.max.getBlockZ()) {
                        this.nextZ = Integer.MAX_VALUE;
                        this.nextX = Integer.MAX_VALUE;
                    }
                }
                return answer;
            }
        };
    }
    
    @Override
    public String toString() {
        return this.getMinimumPoint() + " - " + this.getMaximumPoint();
    }
    
    @Override
    public CuboidRegion clone() {
        return (CuboidRegion)super.clone();
    }
    
    public static CuboidRegion makeCuboid(final Region region) {
        Preconditions.checkNotNull((Object)region);
        return new CuboidRegion(region.getMinimumPoint(), region.getMaximumPoint());
    }
    
    public static boolean contains(final CuboidRegion region) {
        final BlockVector3 min = region.getMinimumPoint();
        final BlockVector3 max = region.getMaximumPoint();
        return region.contains(min.getBlockX(), min.getBlockY(), min.getBlockZ()) && region.contains(max.getBlockX(), max.getBlockY(), max.getBlockZ());
    }
    
    public static CuboidRegion fromCenter(final BlockVector3 origin, final int apothem) {
        Preconditions.checkNotNull((Object)origin);
        Preconditions.checkArgument(apothem >= 0, (Object)"apothem => 0 required");
        final BlockVector3 size = BlockVector3.ONE.multiply(apothem);
        return new CuboidRegion(origin.subtract(size), origin.add(size));
    }
    
    public int getMinimumX() {
        return this.minX;
    }
    
    public int getMinimumZ() {
        return this.minZ;
    }
    
    public int getMaximumX() {
        return this.maxX;
    }
    
    public int getMaximumZ() {
        return this.maxZ;
    }
    
    @Override
    public void filter(final IChunk chunk, final Filter filter, ChunkFilterBlock block, final IChunkGet get, final IChunkSet set, final boolean full) {
        final int chunkX = chunk.getX();
        final int chunkZ = chunk.getZ();
        block = block.initChunk(chunkX, chunkZ);
        if (this.minX + 15 >> 4 <= chunkX && this.maxX - 15 >> 4 >= chunkX && this.minZ + 15 >> 4 <= chunkZ && this.maxZ - 15 >> 4 >= chunkZ) {
            this.filter(chunk, filter, block, get, set, this.minY, this.maxY, full);
            return;
        }
        final int localMinX = Math.max(this.minX, chunkX << 4) & 0xF;
        final int localMaxX = Math.min(this.maxX, 15 + (chunkX << 4)) & 0xF;
        final int localMinZ = Math.max(this.minZ, chunkZ << 4) & 0xF;
        final int localMaxZ = Math.min(this.maxZ, 15 + (chunkZ << 4)) & 0xF;
        final int yStart = this.minY & 0xF;
        final int yEnd = this.maxY & 0xF;
        int minSection = this.minY >> 4;
        int maxSection = this.maxY >> 4;
        if (minSection == maxSection) {
            this.filter(chunk, filter, block, get, set, minSection, localMinX, yStart, localMinZ, localMaxX, yEnd, localMaxZ, full);
            return;
        }
        if (yStart != 0) {
            this.filter(chunk, filter, block, get, set, minSection, localMinX, yStart, localMinZ, localMaxX, 15, localMaxZ, full);
            ++minSection;
        }
        if (yEnd != 15) {
            this.filter(chunk, filter, block, get, set, maxSection, localMinX, 0, localMinZ, localMaxX, yEnd, localMaxZ, full);
            --maxSection;
        }
        for (int layer = minSection; layer <= maxSection; ++layer) {
            this.filter(chunk, filter, block, get, set, layer, localMinX, 0, localMinZ, localMaxX, 15, localMaxZ, full);
        }
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        final int bx = chunk.getX() << 4;
        final int bz = chunk.getZ() << 4;
        final int tx = bx + 15;
        final int tz = bz + 15;
        if (bx >= this.minX && tx <= this.maxX && bz >= this.minZ && tz <= this.maxZ) {
            if (this.minY <= set.getMinSectionPosition() << 4 && this.maxY >= (set.getMaxSectionPosition() << 4) + 15) {
                return set;
            }
            this.trimY(set, this.minY, this.maxY, true);
            this.trimNBT(set, this::contains);
            return set;
        }
        else {
            if (tx >= this.minX && bx <= this.maxX && tz >= this.minZ && bz <= this.maxZ) {
                if (this.minY > set.getMinSectionPosition() << 4 || this.maxY < (set.getMaxSectionPosition() << 4) + 15) {
                    this.trimY(set, this.minY, this.maxY, true);
                }
                final int lowerX = Math.max(0, this.minX - bx);
                final int upperX = Math.min(15, 15 + this.maxX - tx);
                final int lowerZ = Math.max(0, this.minZ - bz);
                final int upperZ = Math.min(15, 15 + this.maxZ - tz);
                final int upperZi = upperZ + 1 << 4;
                final int lowerZi = lowerZ << 4;
                final boolean trimX = lowerX != 0 || upperX != 15;
                final boolean trimZ = lowerZ != 0 || upperZ != 15;
                for (int layer = get.getMinSectionPosition(); layer < get.getMaxSectionPosition(); ++layer) {
                    if (set.hasSection(layer)) {
                        final char[] arr = Objects.requireNonNull(set.loadIfPresent(layer));
                        if (trimX || trimZ) {
                            for (int indexY = 0, y = 0; y < 16; ++y, indexY += 256) {
                                if (trimZ) {
                                    int index = indexY;
                                    for (int z = 0; z < lowerZ; ++z) {
                                        for (int x = 0; x < 16; ++x, ++index) {
                                            arr[index] = '\0';
                                        }
                                    }
                                    index = indexY + upperZi;
                                    for (int z = upperZ + 1; z < 16; ++z) {
                                        for (int x = 0; x < 16; ++x, ++index) {
                                            arr[index] = '\0';
                                        }
                                    }
                                }
                                if (trimX) {
                                    for (int index = indexY + lowerZi, z = lowerZ; z <= upperZ; ++z, index += 16) {
                                        for (int x = 0; x < lowerX; ++x) {
                                            arr[index + x] = '\0';
                                        }
                                        for (int x = upperX + 1; x < 16; ++x) {
                                            arr[index + x] = '\0';
                                        }
                                    }
                                }
                            }
                            set.setBlocks(layer, arr);
                        }
                    }
                }
                this.trimNBT(set, this::contains);
                return set;
            }
            return null;
        }
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set, final boolean asBlacklist) {
        if (!asBlacklist) {
            return this.processSet(chunk, get, set);
        }
        final int bx = chunk.getX() << 4;
        final int bz = chunk.getZ() << 4;
        final int tx = bx + 15;
        final int tz = bz + 15;
        if (bx >= this.minX && tx <= this.maxX && bz >= this.minZ && tz <= this.maxZ) {
            final int sMaxY = (set.getMaxSectionPosition() << 4) + 15;
            final int sMinY = set.getMinSectionPosition() << 4;
            if (this.minY <= sMinY && this.maxY >= sMaxY) {
                return null;
            }
            this.trimY(set, this.minY, this.maxY, false);
            this.trimNBT(set, this::contains);
            return set;
        }
        else {
            if (tx >= this.minX && bx <= this.maxX && tz >= this.minZ && bz <= this.maxZ) {
                if (this.minY > set.getMinSectionPosition() << 4 || this.maxY < (set.getMaxSectionPosition() << 4) + 15) {
                    this.trimY(set, this.minY, this.maxY, false);
                }
                final int lowerX = Math.max(0, this.minX - bx);
                final int upperX = Math.min(15, 15 + this.maxX - tx);
                final int lowerZ = Math.max(0, this.minZ - bz);
                final int upperZ = Math.min(15, 15 + this.maxZ - tz);
                final int lowerZi = lowerZ << 4;
                final boolean trimX = lowerX != 0 || upperX != 15;
                final boolean trimZ = lowerZ != 0 || upperZ != 15;
                for (int layer = get.getMinSectionPosition(); layer < get.getMaxSectionPosition(); ++layer) {
                    if (set.hasSection(layer)) {
                        final char[] arr = Objects.requireNonNull(set.loadIfPresent(layer));
                        if (trimX || trimZ) {
                            for (int indexY = 0, y = 0; y < 16; ++y, indexY += 256) {
                                if (trimZ) {
                                    int index = indexY;
                                    for (int z = lowerZ; z <= upperZ; ++z) {
                                        for (int x = 0; x < 16; ++x, ++index) {
                                            arr[index] = '\0';
                                        }
                                    }
                                }
                                if (trimX) {
                                    for (int index = indexY + lowerZi, z = lowerZ; z <= upperZ; ++z, index += 16) {
                                        for (int x = lowerX; x <= upperX; ++x) {
                                            arr[index + x] = '\0';
                                        }
                                    }
                                }
                            }
                            set.setBlocks(layer, arr);
                        }
                    }
                }
                this.trimNBT(set, bv3 -> !this.contains(bv3));
                return set;
            }
            return set;
        }
    }
}
