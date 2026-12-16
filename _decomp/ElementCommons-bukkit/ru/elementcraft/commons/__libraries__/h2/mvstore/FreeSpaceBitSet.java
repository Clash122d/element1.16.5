// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import java.util.BitSet;

public class FreeSpaceBitSet
{
    private static final boolean DETAILED_INFO = false;
    private final int firstFreeBlock;
    private final int blockSize;
    private final BitSet set;
    private int failureFlags;
    
    public FreeSpaceBitSet(final int firstFreeBlock, final int blockSize) {
        this.set = new BitSet();
        this.firstFreeBlock = firstFreeBlock;
        this.blockSize = blockSize;
        this.clear();
    }
    
    public void clear() {
        this.set.clear();
        this.set.set(0, this.firstFreeBlock);
    }
    
    public boolean isUsed(final long n, final int n2) {
        for (int block = this.getBlock(n), blockCount = this.getBlockCount(n2), i = block; i < block + blockCount; ++i) {
            if (!this.set.get(i)) {
                return false;
            }
        }
        return true;
    }
    
    public boolean isFree(final long n, final int n2) {
        for (int block = this.getBlock(n), blockCount = this.getBlockCount(n2), i = block; i < block + blockCount; ++i) {
            if (this.set.get(i)) {
                return false;
            }
        }
        return true;
    }
    
    public long allocate(final int n) {
        return this.allocate(n, 0L, 0L);
    }
    
    long allocate(final int n, final long n2, final long n3) {
        return this.getPos(this.allocate(this.getBlockCount(n), (int)n2, (int)n3, true));
    }
    
    long predictAllocation(final int n, final long n2, final long n3) {
        return this.allocate(n, (int)n2, (int)n3, false);
    }
    
    boolean isFragmented() {
        return Integer.bitCount(this.failureFlags & 0xF) > 1;
    }
    
    private int allocate(final int i, final int n, final int n2, final boolean b) {
        int n3 = 0;
        int fromIndex = 0;
        int n4;
        int nextSetBit;
        while (true) {
            n4 = this.set.nextClearBit(fromIndex);
            nextSetBit = this.set.nextSetBit(n4 + 1);
            final int n5 = nextSetBit - n4;
            if (nextSetBit < 0 || n5 >= i) {
                if ((n2 >= 0 && n4 >= n2) || n4 + i <= n) {
                    break;
                }
                if (n2 < 0) {
                    n4 = this.getAfterLastBlock();
                    nextSetBit = -1;
                    break;
                }
                fromIndex = n2;
            }
            else {
                n3 += n5;
                fromIndex = nextSetBit;
            }
        }
        assert this.set.nextSetBit(n4) >= n4 + i : "Double alloc: " + Integer.toHexString(n4) + "/" + Integer.toHexString(i) + " " + this;
        if (b) {
            this.set.set(n4, n4 + i);
        }
        else {
            this.failureFlags <<= 1;
            if (nextSetBit < 0 && n3 > 4 * i) {
                this.failureFlags |= 0x1;
            }
        }
        return n4;
    }
    
    public void markUsed(final long n, final int n2) {
        final int block = this.getBlock(n);
        final int blockCount = this.getBlockCount(n2);
        if (this.set.nextSetBit(block) != -1 && this.set.nextSetBit(block) < block + blockCount) {
            throw DataUtils.newMVStoreException(6, "Double mark: " + Integer.toHexString(block) + "/" + Integer.toHexString(blockCount) + " " + this, new Object[0]);
        }
        this.set.set(block, block + blockCount);
    }
    
    public void free(final long n, final int n2) {
        final int block = this.getBlock(n);
        final int blockCount = this.getBlockCount(n2);
        assert this.set.nextClearBit(block) >= block + blockCount : "Double free: " + Integer.toHexString(block) + "/" + Integer.toHexString(blockCount) + " " + this;
        this.set.clear(block, block + blockCount);
    }
    
    private long getPos(final int n) {
        return n * (long)this.blockSize;
    }
    
    private int getBlock(final long n) {
        return (int)(n / this.blockSize);
    }
    
    private int getBlockCount(final int n) {
        return MathUtils.roundUpInt(n, this.blockSize) / this.blockSize;
    }
    
    int getFillRate() {
        return this.getProjectedFillRate(0);
    }
    
    int getProjectedFillRate(final int n) {
        int n2 = 3;
        while (--n2 != 0) {
            final int length = this.set.length();
            final int cardinality = this.set.cardinality();
            if (length == this.set.length() && cardinality <= length) {
                final int n3 = cardinality - (this.firstFreeBlock + n);
                final int n4 = length - this.firstFreeBlock;
                return (n3 == 0) ? 0 : ((int)((100L * n3 + n4 - 1L) / n4));
            }
        }
        return 100;
    }
    
    long getFirstFree() {
        return this.getPos(this.set.nextClearBit(0));
    }
    
    long getLastFree() {
        return this.getPos(this.getAfterLastBlock());
    }
    
    int getAfterLastBlock() {
        return this.set.previousSetBit(this.set.size() - 1) + 1;
    }
    
    int getMovePriority(final int n) {
        int fromIndex = this.set.previousClearBit(n);
        int n2;
        if (fromIndex < 0) {
            fromIndex = this.firstFreeBlock;
            n2 = 0;
        }
        else {
            n2 = fromIndex - this.set.previousSetBit(fromIndex);
        }
        final int nextClearBit = this.set.nextClearBit(n);
        final int nextSetBit = this.set.nextSetBit(nextClearBit);
        if (nextSetBit >= 0) {
            n2 += nextSetBit - nextClearBit;
        }
        return (nextClearBit - fromIndex - 1) * 1000 / (n2 + 1);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append('[');
        int fromIndex = 0;
        while (true) {
            if (fromIndex > 0) {
                sb.append(", ");
            }
            final int nextClearBit = this.set.nextClearBit(fromIndex);
            sb.append(Integer.toHexString(nextClearBit)).append('-');
            final int nextSetBit = this.set.nextSetBit(nextClearBit + 1);
            if (nextSetBit < 0) {
                break;
            }
            sb.append(Integer.toHexString(nextSetBit - 1));
            fromIndex = nextSetBit + 1;
        }
        sb.append(']');
        return sb.toString();
    }
}
