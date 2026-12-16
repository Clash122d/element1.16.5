// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.collection;

import java.util.Objects;
import com.fastasyncworldedit.core.FaweCache;
import java.util.Arrays;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.AbstractSet;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Set;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;

public final class MemBlockSet extends BlockSet
{
    public static final int BITS_PER_WORD = 6;
    public static final int WORDS;
    public static final IRow NULL_ROW_X;
    public static final IRow NULL_ROW_Z;
    public static final IRow NULL_ROW_Y;
    public final IRow[] rows;
    public final MutableBlockVector3 mutable;
    private final int minSectionPosition;
    private final int maxSectionPosition;
    
    public MemBlockSet(final int size, final int offsetX, final int offsetZ, final int minSectionPosition, final int maxSectionPosition) {
        super(offsetX, offsetZ);
        this.rows = new IRow[size];
        for (int i = 0; i < size; ++i) {
            this.rows[i] = MemBlockSet.NULL_ROW_X;
        }
        this.minSectionPosition = minSectionPosition;
        this.maxSectionPosition = maxSectionPosition;
        this.mutable = new MutableBlockVector3();
    }
    
    @Override
    public boolean contains(int x, final int y, int z) {
        x -= this.getBlockOffsetX();
        z -= this.getBlockOffsetZ();
        return this.rows[x >> 4].get(this.rows, x, y, z - this.getBlockOffsetZ());
    }
    
    @Override
    public boolean add(int x, final int y, int z) {
        x -= this.getBlockOffsetX();
        z -= this.getBlockOffsetZ();
        return this.rows[x >> 4].add(this.rows, x, y, z - this.getBlockOffsetZ(), this.minSectionPosition, this.maxSectionPosition);
    }
    
    @Override
    public void set(int x, final int y, int z) {
        x -= this.getBlockOffsetX();
        z -= this.getBlockOffsetZ();
        this.rows[x >> 4].set(this.rows, x, y, z - this.getBlockOffsetZ(), this.minSectionPosition, this.maxSectionPosition);
    }
    
    @Override
    public void clear(int x, final int y, int z) {
        x -= this.getBlockOffsetX();
        z -= this.getBlockOffsetZ();
        this.rows[x >> 4].clear(this.rows, x, y, z - this.getBlockOffsetZ());
    }
    
    @Override
    public boolean remove(int x, final int y, int z) {
        x -= this.getBlockOffsetX();
        z -= this.getBlockOffsetZ();
        return this.rows[x >> 4].remove(this.rows, x, y, z - this.getBlockOffsetZ());
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return BlockVector3.at(this.getMinX(), this.getMinimumY(), this.getMinZ());
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return BlockVector3.at(this.getMaxX(), this.getMaximumY(), this.getMaxZ());
    }
    
    @Override
    public Set<BlockVector2> getChunks() {
        return new AbstractSet<BlockVector2>() {
            @Nonnull
            @Override
            public Iterator<BlockVector2> iterator() {
                return new Iterator<BlockVector2>() {
                    private boolean hasNext;
                    private int X;
                    private int Z;
                    private int setX;
                    private int setZ;
                    
                    {
                        this.init();
                    }
                    
                    private void init() {
                        while (this.X < MemBlockSet.this.rows.length) {
                            final IRow nullRowX = MemBlockSet.this.rows[this.X];
                            if (nullRowX instanceof final RowX rowx) {
                                while (this.Z < rowx.rows.length) {
                                    final IRow nullRowZ = rowx.rows[this.Z];
                                    if (nullRowZ instanceof RowZ) {
                                        this.setX = this.X;
                                        this.setZ = this.Z;
                                        ++this.Z;
                                        this.hasNext = true;
                                        return;
                                    }
                                    ++this.Z;
                                }
                                this.Z = 0;
                            }
                            ++this.X;
                        }
                        this.hasNext = false;
                    }
                    
                    @Override
                    public boolean hasNext() {
                        return this.hasNext;
                    }
                    
                    @Override
                    public BlockVector2 next() {
                        final BlockVector2 result = BlockVector2.at(this.setX + MemBlockSet.this.getBlockOffsetX(), this.setZ + MemBlockSet.this.getBlockOffsetZ());
                        this.init();
                        return result;
                    }
                    
                    @Override
                    public void remove() {
                        throw new UnsupportedOperationException("This set is immutable.");
                    }
                };
            }
            
            @Override
            public int size() {
                int size = 0;
                for (final IRow nullRowX : MemBlockSet.this.rows) {
                    if (nullRowX instanceof final RowX rowx) {
                        for (int Z = 0; Z < rowx.rows.length; ++Z) {
                            final IRow nullRowZ = rowx.rows[Z];
                            if (nullRowZ instanceof RowZ) {
                                ++size;
                            }
                        }
                    }
                }
                return size;
            }
            
            @Override
            public boolean isEmpty() {
                return MemBlockSet.this.isEmpty();
            }
            
            @Override
            public boolean contains(final Object o) {
                if (o instanceof final BlockVector2 other) {
                    final IRow rowx = MemBlockSet.this.rows[other.getX() - MemBlockSet.this.getChunkOffsetX()];
                    if (rowx instanceof final RowX rowX) {
                        return rowX.rows[other.getZ() - MemBlockSet.this.getChunkOffsetZ()] instanceof RowZ;
                    }
                }
                return false;
            }
        };
    }
    
    @Override
    public Set<BlockVector3> getChunkCubes() {
        return new AbstractSet<BlockVector3>() {
            @Override
            public Iterator<BlockVector3> iterator() {
                return new Iterator<BlockVector3>() {
                    private final MutableBlockVector3 mutable = new MutableBlockVector3();
                    private boolean hasNext;
                    private int X;
                    private int Z;
                    private int Y;
                    private int setX;
                    private int setY;
                    private int setZ;
                    
                    {
                        this.init();
                    }
                    
                    private void init() {
                        while (this.X < MemBlockSet.this.rows.length) {
                            final IRow nullRowX = MemBlockSet.this.rows[this.X];
                            if (nullRowX instanceof final RowX rowx) {
                                while (this.Z < rowx.rows.length) {
                                    final IRow nullRowZ = rowx.rows[this.Z];
                                    if (nullRowZ instanceof final RowZ rowz) {
                                        while (this.Y < rowz.rows.length) {
                                            final IRow nullRowY = rowz.rows[this.Y];
                                            if (nullRowY instanceof RowY) {
                                                this.setX = this.X;
                                                this.setY = this.Y;
                                                this.setZ = this.Z;
                                                ++this.Z;
                                            }
                                            ++this.Y;
                                        }
                                        this.Y = 0;
                                    }
                                    ++this.Z;
                                }
                                this.Z = 0;
                            }
                            ++this.X;
                        }
                        this.hasNext = false;
                    }
                    
                    @Override
                    public boolean hasNext() {
                        return this.hasNext;
                    }
                    
                    @Override
                    public BlockVector3 next() {
                        this.mutable.setComponents(this.setX + MemBlockSet.this.getBlockOffsetX(), this.setY - (MemBlockSet.this.minSectionPosition << 4), this.setZ + MemBlockSet.this.getBlockOffsetX());
                        this.init();
                        return this.mutable;
                    }
                    
                    @Override
                    public void remove() {
                        throw new UnsupportedOperationException("This set is immutable.");
                    }
                };
            }
            
            @Override
            public int size() {
                int size = 0;
                for (final IRow nullRowX : MemBlockSet.this.rows) {
                    if (nullRowX instanceof final RowX rowx) {
                        for (int Z = 0; Z < rowx.rows.length; ++Z) {
                            final IRow nullRowZ = rowx.rows[Z];
                            if (nullRowZ instanceof final RowZ rowz) {
                                for (int Y = 0; Y < rowz.rows.length; ++Y) {
                                    final IRow nullRowY = rowz.rows[Y];
                                    if (nullRowY instanceof RowY) {
                                        ++size;
                                    }
                                }
                            }
                        }
                    }
                }
                return size;
            }
            
            @Override
            public boolean isEmpty() {
                return MemBlockSet.this.isEmpty();
            }
            
            @Override
            public boolean contains(final Object o) {
                if (o instanceof final BlockVector3 other) {
                    final IRow rowx = MemBlockSet.this.rows[other.getX() - MemBlockSet.this.getChunkOffsetX()];
                    if (rowx instanceof final RowX rowX) {
                        final IRow rowz = rowX.rows[other.getZ()];
                        if (rowz instanceof final RowZ rowZ) {
                            return rowZ.rows[other.getY() - (MemBlockSet.this.minSectionPosition << 4) - MemBlockSet.this.getChunkOffsetZ()] instanceof RowY;
                        }
                    }
                }
                return false;
            }
        };
    }
    
    @Override
    public int getMinimumY() {
        int maxY = this.maxSectionPosition;
        int maxy = 16;
        int by = Integer.MAX_VALUE;
        for (final IRow nullRowX : this.rows) {
            if (nullRowX instanceof final RowX rowx) {
            Label_0237:
                for (int Z = 0; Z < rowx.rows.length; ++Z) {
                    final IRow nullRowZ = rowx.rows[Z];
                    if (nullRowZ instanceof final RowZ rowz) {
                        for (int Y = 0; Y <= maxY; ++Y) {
                            final IRow nullRowY = rowz.rows[Y];
                            if (nullRowY instanceof final RowY rowY) {
                                final int localMaxy = (Y == maxY) ? maxy : 15;
                                int y = 0;
                                int i = 0;
                                while (y < localMaxy) {
                                    int xz = 0;
                                    while (xz < 4) {
                                        final long val = rowY.bits[i];
                                        if (val != 0L) {
                                            if (y == 0) {
                                                maxY = Y - 1;
                                                maxy = 16;
                                            }
                                            else {
                                                maxY = Y;
                                                maxy = y;
                                            }
                                            by = (Y << 4) + y;
                                            if (by == 0) {
                                                return 0;
                                            }
                                            continue Label_0237;
                                        }
                                        else {
                                            ++xz;
                                            ++i;
                                        }
                                    }
                                    ++y;
                                }
                            }
                        }
                    }
                }
            }
        }
        return by;
    }
    
    @Override
    public int getMaximumY() {
        int maxY = 0;
        int maxy = 0;
        int by = Integer.MIN_VALUE;
        for (final IRow nullRowX : this.rows) {
            if (nullRowX instanceof final RowX rowx) {
            Label_0256:
                for (int Z = 0; Z < rowx.rows.length; ++Z) {
                    final IRow nullRowZ = rowx.rows[Z];
                    if (nullRowZ instanceof final RowZ rowz) {
                        for (int Y = this.maxSectionPosition; Y >= maxY; --Y) {
                            final IRow nullRowY = rowz.rows[Y];
                            if (nullRowY instanceof final RowY rowY) {
                                final int localMaxy = (Y == maxY) ? maxy : 0;
                                int y = 15;
                                int i = 63;
                                while (y >= localMaxy) {
                                    int xz = 3;
                                    while (xz >= 0) {
                                        final long val = rowY.bits[i];
                                        if (val != 0L) {
                                            if (y == 15) {
                                                maxY = Y + 1;
                                                maxy = 0;
                                            }
                                            else {
                                                maxY = Y;
                                                maxy = y + 1;
                                            }
                                            by = (Y << 4) + y;
                                            if (by == (this.maxSectionPosition << 4) + 15) {
                                                return (this.maxSectionPosition << 4) + 15;
                                            }
                                            continue Label_0256;
                                        }
                                        else {
                                            --xz;
                                            --i;
                                        }
                                    }
                                    --y;
                                }
                            }
                        }
                    }
                }
            }
        }
        return by;
    }
    
    public int getMaxZ() {
        int maxChunkZ = 0;
        int maxz = -1;
        int tz = Integer.MIN_VALUE;
    Label_0264:
        for (int X = this.rows.length - 1; X >= 0; --X) {
            final IRow nullRowX = this.rows[X];
            if (nullRowX instanceof final RowX rowx) {
                for (int Z = rowx.rows.length - 1; Z >= maxChunkZ; --Z) {
                    final IRow nullRowZ = rowx.rows[Z];
                    if (nullRowZ instanceof final RowZ rowz) {
                        if (Z != maxChunkZ) {
                            maxChunkZ = Z;
                            maxz = -1;
                        }
                        for (int Y = rowz.rows.length - 1; Y >= 0; --Y) {
                            final IRow nullRowY = rowz.rows[Y];
                            if (nullRowY instanceof final RowY rowY) {
                                for (int y = 15, i1 = 63; y >= 0; --y, i1 -= 4) {
                                    int z = 12;
                                    int j = i1;
                                    while (z > maxz - 3) {
                                        final long bitBuffer = rowY.bits[j];
                                        if (bitBuffer != 0L) {
                                            final int highest = this.highestBit(bitBuffer);
                                            maxz = z + (highest >> 4);
                                            if (maxz == 15) {
                                                tz = (maxChunkZ << 4) + 15;
                                                ++maxChunkZ;
                                                continue Label_0264;
                                            }
                                            tz = Math.max(tz, (maxChunkZ << 4) + maxz);
                                            break;
                                        }
                                        else {
                                            z -= 4;
                                            --j;
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    }
                }
            }
        }
        return tz + this.getBlockOffsetZ();
    }
    
    public int getMaxX() {
        for (int X = this.rows.length - 1; X >= 0; --X) {
            final IRow nullRowX = this.rows[X];
            if (nullRowX instanceof final RowX rowx) {
                final int tx = X << 4;
                long or = 0L;
                for (int Z = rowx.rows.length - 1; Z >= 0; --Z) {
                    final IRow nullRowZ = rowx.rows[Z];
                    if (nullRowZ instanceof final RowZ rowz) {
                        for (int Y = rowz.rows.length - 1; Y >= 0; --Y) {
                            final IRow nullRowY = rowz.rows[Y];
                            if (nullRowY instanceof final RowY rowY) {
                                or |= Arrays.stream(rowY.bits).reduce(0L, (a, b) -> a | b);
                                or = ((or & 0xFFFFL) | (or >> 16 & 0xFFFFL) | (or >> 32 & 0xFFFFL) | (or >> 48 & 0xFFFFL));
                                if (this.highestBit(or) == 15) {
                                    return tx + 15;
                                }
                            }
                        }
                    }
                }
                final int highest = this.highestBit(or);
                if (highest != 64) {
                    return tx + highest + this.getBlockOffsetX();
                }
            }
        }
        return Integer.MAX_VALUE;
    }
    
    public int getMinZ() {
        int maxChunkZ = this.rows.length - 1;
        int maxz = 16;
        int bz = Integer.MAX_VALUE;
        for (final IRow nullRowX : this.rows) {
            Label_0261: {
                if (nullRowX instanceof final RowX rowx) {
                    for (int Z = 0; Z <= maxChunkZ; ++Z) {
                        final IRow nullRowZ = rowx.rows[Z];
                        if (nullRowZ instanceof final RowZ rowz) {
                            if (Z != maxChunkZ) {
                                maxChunkZ = Z;
                                maxz = 16;
                            }
                            for (int Y = 0; Y < rowz.rows.length; ++Y) {
                                final IRow nullRowY = rowz.rows[Y];
                                if (nullRowY instanceof final RowY rowY) {
                                    for (int y = 0, i1 = 0; y < 16; ++y, i1 += 4) {
                                        int z = 0;
                                        int j = i1;
                                        while (z < maxz) {
                                            final long bitBuffer = rowY.bits[j];
                                            if (bitBuffer != 0L) {
                                                final int lowest = this.lowestBit(bitBuffer);
                                                maxz = z + (lowest >> 4);
                                                if (maxz == 0) {
                                                    bz = maxChunkZ << 4;
                                                    --maxChunkZ;
                                                    break Label_0261;
                                                }
                                                bz = Math.min(bz, (maxChunkZ << 4) + maxz);
                                                break;
                                            }
                                            else {
                                                z += 4;
                                                ++j;
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                        }
                    }
                }
            }
        }
        return bz + this.getBlockOffsetZ();
    }
    
    public int getMinX() {
        for (int X = 0; X < this.rows.length; ++X) {
            final IRow nullRowX = this.rows[X];
            if (nullRowX instanceof final RowX rowx) {
                final int bx = X << 4;
                long or = 0L;
                for (int Z = 0; Z < rowx.rows.length; ++Z) {
                    final IRow nullRowZ = rowx.rows[Z];
                    if (nullRowZ instanceof final RowZ rowz) {
                        for (int Y = 0; Y < rowz.rows.length; ++Y) {
                            final IRow nullRowY = rowz.rows[Y];
                            if (nullRowY instanceof final RowY rowY) {
                                or |= Arrays.stream(rowY.bits).reduce(0L, (a, b) -> a | b);
                                or = ((or & 0xFFFFL) | (or >> 16 & 0xFFFFL) | (or >> 32 & 0xFFFFL) | (or >> 48 & 0xFFFFL));
                                if (this.lowestBit(or) == 0) {
                                    return bx;
                                }
                            }
                        }
                    }
                }
                final int lowest = this.lowestBit(or);
                if (lowest != 64) {
                    return bx + lowest + this.getBlockOffsetX();
                }
            }
        }
        return Integer.MAX_VALUE;
    }
    
    public void iterate(final BlockIterator iterator) {
        for (int X = 0; X < this.rows.length; ++X) {
            final IRow nullRowX = this.rows[X];
            if (nullRowX instanceof final RowX rowx) {
                final int bx = this.getBlockOffsetX() + (X << 4);
                for (int Z = 0; Z < rowx.rows.length; ++Z) {
                    final IRow nullRowZ = rowx.rows[Z];
                    if (nullRowZ instanceof final RowZ rowz) {
                        final int bz = this.getBlockOffsetZ() + (Z << 4);
                        for (int Y = 0; Y < rowz.rows.length; ++Y) {
                            final IRow nullRowY = rowz.rows[Y];
                            if (nullRowY instanceof final RowY rowY) {
                                final int by = Y - this.minSectionPosition << 4;
                                int y = 0;
                                int i = 0;
                                while (y < 16) {
                                    for (int z = 0; z < 16; z += 4, ++i) {
                                        long bitBuffer = rowY.bits[i];
                                        if (bitBuffer != 0L) {
                                            if (bitBuffer == -1L) {
                                                for (int zz = z; zz < z + 4; ++zz) {
                                                    for (int x = 0; x < 16; ++x) {
                                                        iterator.apply(bx + x, by + y, bz + zz);
                                                    }
                                                }
                                            }
                                            else {
                                                do {
                                                    final long lowBit = Long.lowestOneBit(bitBuffer);
                                                    final int bitIndex = Long.bitCount(lowBit - 1L);
                                                    final int x2 = bitIndex & 0xF;
                                                    final int zz2 = z + (bitIndex >> 4);
                                                    iterator.apply(bx + x2, by + y, bz + zz2);
                                                    bitBuffer ^= lowBit;
                                                } while (bitBuffer != 0L);
                                            }
                                        }
                                    }
                                    ++y;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public Iterator<BlockVector3> iterator() {
        return new Iterator<BlockVector3>() {
            private int bx;
            private int by;
            private int bz;
            private int zz;
            private int yy;
            private RowX rowX;
            private RowZ rowZ;
            private long[] bits;
            private int bitsIndex = 0;
            private int yIndex = 0;
            private int zIndex = 0;
            private int xIndex = 0;
            private long bitBuffer = 0L;
            private boolean next;
            
            {
                if (this.nextRowX() && this.nextRowZ() && this.nextRowY()) {
                    this.next = this.nextLong();
                }
            }
            
            private boolean nextRowX() {
                while (this.xIndex < MemBlockSet.this.rows.length) {
                    this.bx = MemBlockSet.this.getBlockOffsetX() + (this.xIndex << 4);
                    final IRow nullRowX = MemBlockSet.this.rows[this.xIndex++];
                    if (nullRowX instanceof final RowX rowX) {
                        this.rowX = rowX;
                        return true;
                    }
                }
                return false;
            }
            
            private boolean nextRowZ() {
                while (this.zIndex < this.rowX.rows.length) {
                    this.bz = MemBlockSet.this.getBlockOffsetZ() + (this.zIndex << 4);
                    final IRow nullRowZ = this.rowX.rows[this.zIndex++];
                    if (nullRowZ instanceof final RowZ rowZ) {
                        this.rowZ = rowZ;
                        return true;
                    }
                }
                if (this.nextRowX()) {
                    this.zIndex = 0;
                    return this.nextRowZ();
                }
                return false;
            }
            
            private boolean nextRowY() {
                while (this.yIndex < this.rowZ.rows.length) {
                    this.by = this.yIndex << 4;
                    final IRow nullRowY = this.rowZ.rows[this.yIndex++];
                    if (nullRowY instanceof final RowY rowY) {
                        this.bits = rowY.bits;
                        return true;
                    }
                }
                if (this.nextRowZ()) {
                    this.yIndex = 0;
                    return this.nextRowY();
                }
                return false;
            }
            
            private boolean nextLong() {
                if (this.bitBuffer == 0L) {
                    do {
                        this.bitBuffer = this.bits[this.bitsIndex++];
                        if (this.bitsIndex == this.bits.length) {
                            this.bitsIndex = 0;
                            if (!this.nextRowY()) {
                                return this.next = false;
                            }
                            continue;
                        }
                    } while (this.bitBuffer == 0L);
                    this.zz = this.bz + (this.bitsIndex - 1 << 2 & 0xF);
                    this.yy = this.by + (this.bitsIndex - 1 >> 2);
                }
                return true;
            }
            
            @Override
            public boolean hasNext() {
                return this.next;
            }
            
            @Override
            public BlockVector3 next() {
                final long lowBit = Long.lowestOneBit(this.bitBuffer);
                final int bitIndex = Long.bitCount(lowBit - 1L);
                MemBlockSet.this.mutable.setComponents(this.bx + (bitIndex & 0xF), this.yy, this.zz + bitIndex);
                this.bitBuffer ^= lowBit;
                this.nextLong();
                return MemBlockSet.this.mutable;
            }
            
            @Override
            public void remove() {
                MemBlockSet.this.remove(MemBlockSet.this.mutable);
            }
        };
    }
    
    @Override
    public boolean isEmpty() {
        for (final IRow nullRowX : this.rows) {
            if (nullRowX instanceof final RowX rowx) {
                for (int Z = 0; Z < rowx.rows.length; ++Z) {
                    final IRow nullRowZ = rowx.rows[Z];
                    if (nullRowZ instanceof final RowZ rowz) {
                        for (int Y = 0; Y < 16; ++Y) {
                            final IRow nullRowY = rowz.rows[Y];
                            if (nullRowY instanceof final RowY rowY) {
                                for (final long bit : rowY.bits) {
                                    if (bit != 0L) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    public int size() {
        return (int)this.sizeLong();
    }
    
    public long sizeLong() {
        long total = 0L;
        long lastBit = 0L;
        int lastCount = 0;
        for (final IRow nullRowX : this.rows) {
            if (nullRowX instanceof final RowX rowx) {
                for (int z = 0; z < rowx.rows.length; ++z) {
                    final IRow nullRowZ = rowx.rows[z];
                    if (nullRowZ instanceof final RowZ rowz) {
                        for (int y = 0; y < 16; ++y) {
                            final IRow nullRowY = rowz.rows[y];
                            if (nullRowY instanceof final RowY rowY) {
                                for (final long bit : rowY.bits) {
                                    if (bit != 0L) {
                                        if (bit == -1L) {
                                            total += 64L;
                                        }
                                        else if (bit == lastBit) {
                                            total += lastCount;
                                        }
                                        else {
                                            lastBit = bit;
                                            total += (lastCount = Long.bitCount(bit));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return total;
    }
    
    @Override
    public void clear() {
        Arrays.fill(this.rows, MemBlockSet.NULL_ROW_X);
    }
    
    private static IRow[] resize(final IRow[] arr, final IRow def) {
        final int len = arr.length;
        final int newLen = (len == 1) ? 1 : (Integer.highestOneBit(len - 1) * 2);
        final IRow[] copy = Arrays.copyOf(arr, newLen, (Class<? extends IRow[]>)IRow[].class);
        for (int i = len; i < newLen; ++i) {
            copy[i] = def;
        }
        return copy;
    }
    
    static {
        Objects.requireNonNull(FaweCache.INSTANCE);
        WORDS = 4096 >> 6;
        NULL_ROW_X = new NullRowX();
        NULL_ROW_Z = new NullRowZ();
        NULL_ROW_Y = new NullRowY();
    }
    
    public interface IRow
    {
        default boolean get(final IRow[] rows, final int x, final int y, final int z) {
            return false;
        }
        
        void set(final IRow[] rows, final int x, final int y, final int z, final int minSectionPosition, final int maxSectionPosition);
        
        default boolean add(final IRow[] rows, final int x, final int y, final int z, final int minSectionPosition, final int maxSectionPosition) {
            this.set(rows, x, y, z, minSectionPosition, maxSectionPosition);
            return true;
        }
        
        default boolean remove(final IRow[] rows, final int x, final int y, final int z) {
            this.remove(rows, x, y, z);
            return false;
        }
        
        default void clear(final IRow[] rows, final int x, final int y, final int z) {
        }
    }
    
    public static final class NullRowX implements IRow
    {
        @Override
        public void set(final IRow[] parent, final int x, final int y, final int z, final int minSectionPosition, final int maxSectionPosition) {
            final IRow row = new RowX(parent.length);
            (parent[x >> 4] = row).set(parent, x, y, z, minSectionPosition, maxSectionPosition);
        }
    }
    
    public static final class NullRowZ implements IRow
    {
        @Override
        public void set(final IRow[] parent, final int x, final int y, final int z, final int minSectionPosition, final int maxSectionPosition) {
            final IRow row = new RowZ(minSectionPosition, maxSectionPosition);
            (parent[z >> 4] = row).set(parent, x, y, z, minSectionPosition, maxSectionPosition);
        }
    }
    
    public static final class NullRowY implements IRow
    {
        @Override
        public void set(final IRow[] parent, final int x, final int y, final int z, final int minSectionPosition, final int maxSectionPosition) {
            final IRow row = new RowY();
            (parent[y >> 4] = row).set(parent, x, y, z, minSectionPosition, maxSectionPosition);
        }
    }
    
    public static final class RowX implements IRow
    {
        private final IRow[] rows;
        
        public RowX(final int size) {
            this.rows = new IRow[size];
            for (int i = 0; i < size; ++i) {
                this.rows[i] = MemBlockSet.NULL_ROW_Z;
            }
        }
        
        @Override
        public boolean get(final IRow[] parent, final int x, final int y, final int z) {
            return this.rows[z >> 4].get(this.rows, x, y, z);
        }
        
        @Override
        public void set(final IRow[] parent, final int x, final int y, final int z, final int minSectionPosition, final int maxSectionPosition) {
            this.rows[z >> 4].set(this.rows, x, y, z, minSectionPosition, maxSectionPosition);
        }
        
        @Override
        public boolean add(final IRow[] parent, final int x, final int y, final int z, final int minSectionPosition, final int maxSectionPosition) {
            return this.rows[z >> 4].add(this.rows, x, y, z, minSectionPosition, maxSectionPosition);
        }
        
        @Override
        public void clear(final IRow[] parent, final int x, final int y, final int z) {
            this.rows[z >> 4].clear(this.rows, x, y, z);
        }
        
        @Override
        public boolean remove(final IRow[] parent, final int x, final int y, final int z) {
            return this.rows[z >> 4].remove(this.rows, x, y, z);
        }
    }
    
    public static final class RowZ implements IRow
    {
        public final IRow[] rows;
        
        public RowZ(final int minSectionPosition, final int maxSectionPosition) {
            this.rows = new IRow[maxSectionPosition - minSectionPosition + 1];
            this.reset();
        }
        
        public IRow getRow(final int i) {
            return this.rows[i];
        }
        
        @Override
        public boolean get(final IRow[] parent, final int x, final int y, final int z) {
            return this.rows[y >> 4].get(this.rows, x, y, z);
        }
        
        @Override
        public void set(final IRow[] parent, final int x, final int y, final int z, final int minSectionPosition, final int maxSectionPosition) {
            this.rows[y >> 4].set(this.rows, x, y, z, minSectionPosition, maxSectionPosition);
        }
        
        @Override
        public boolean add(final IRow[] parent, final int x, final int y, final int z, final int minSectionPosition, final int maxSectionPosition) {
            return this.rows[y >> 4].add(this.rows, x, y, z, minSectionPosition, maxSectionPosition);
        }
        
        @Override
        public void clear(final IRow[] parent, final int x, final int y, final int z) {
            this.rows[y >> 4].set(this.rows, x, y, z, 0, 0);
        }
        
        @Override
        public boolean remove(final IRow[] parent, final int x, final int y, final int z) {
            return this.rows[y >> 4].remove(this.rows, x, y, z);
        }
        
        public boolean isEmpty() {
            for (final IRow row : this.rows) {
                if (row instanceof RowY) {
                    return false;
                }
            }
            return true;
        }
        
        public void reset(final int layer) {
            this.rows[layer] = MemBlockSet.NULL_ROW_Y;
        }
        
        public void reset() {
            Arrays.fill(this.rows, MemBlockSet.NULL_ROW_Y);
        }
    }
    
    public static final class RowY implements IRow
    {
        private final long[] bits;
        
        public RowY() {
            this.bits = new long[MemBlockSet.WORDS];
        }
        
        public long[] getBits() {
            return this.bits;
        }
        
        @Override
        public boolean get(final IRow[] parent, final int x, final int y, final int z) {
            final int i = (y & 0xF) << 8 | (z & 0xF) << 4 | (x & 0xF);
            return (this.bits[i >> 6] & 1L << (i & 0x3F)) != 0x0L;
        }
        
        @Override
        public void set(final IRow[] parent, final int x, final int y, final int z, final int minSectionPosition, final int maxSectionPosition) {
            final int i = (y & 0xF) << 8 | (z & 0xF) << 4 | (x & 0xF);
            final long[] bits = this.bits;
            final int n = i >> 6;
            bits[n] |= 1L << (i & 0x3F);
        }
        
        @Override
        public boolean add(final IRow[] parent, final int x, final int y, final int z, final int minSectionPosition, final int maxSectionPosition) {
            final int i = (y & 0xF) << 8 | (z & 0xF) << 4 | (x & 0xF);
            final int offset = i >> 6;
            final long value = this.bits[offset];
            final long mask = 1L << (i & 0x3F);
            if ((value & mask) == 0x0L) {
                this.bits[offset] = (value | mask);
                return true;
            }
            return false;
        }
        
        @Override
        public void clear(final IRow[] parent, final int x, final int y, final int z) {
            final int i = (y & 0xF) << 8 | (z & 0xF) << 4 | (x & 0xF);
            final long[] bits = this.bits;
            final int n = i >> 6;
            bits[n] &= ~(1L << (i & 0x3F));
        }
        
        @Override
        public boolean remove(final IRow[] rows, final int x, final int y, final int z) {
            final int i = (y & 0xF) << 8 | (z & 0xF) << 4 | (x & 0xF);
            final int offset = i >> 6;
            final long value = this.bits[offset];
            final long mask = 1L << (i & 0x3F);
            if ((value & mask) != 0x0L) {
                this.bits[offset] = (value & ~mask);
                return true;
            }
            return false;
        }
    }
    
    public interface BlockIterator
    {
        void apply(final int x, final int y, final int z);
    }
}
