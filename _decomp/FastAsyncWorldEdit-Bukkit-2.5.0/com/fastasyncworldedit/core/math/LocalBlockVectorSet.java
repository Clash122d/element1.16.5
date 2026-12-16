// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math;

import java.util.Collection;
import javax.annotation.Nonnull;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.math.sparsebits.SparseBitSet;
import com.fastasyncworldedit.core.util.collection.BlockVector3Set;

public class LocalBlockVectorSet implements BlockVector3Set
{
    private final SparseBitSet set;
    private int offsetX;
    private int offsetZ;
    private int offsetY;
    
    public LocalBlockVectorSet() {
        this.offsetY = 128;
        final int n = Integer.MAX_VALUE;
        this.offsetZ = n;
        this.offsetX = n;
        this.set = new SparseBitSet();
    }
    
    public LocalBlockVectorSet(final int x, final int z) {
        this.offsetY = 128;
        this.offsetX = x;
        this.offsetZ = z;
        this.set = new SparseBitSet();
    }
    
    public LocalBlockVectorSet(final int x, final int y, final int z) {
        this.offsetY = 128;
        this.offsetX = x;
        this.offsetY = y;
        this.offsetZ = z;
        this.set = new SparseBitSet();
    }
    
    private LocalBlockVectorSet(final int x, final int y, final int z, final SparseBitSet set) {
        this.offsetY = 128;
        this.offsetX = x;
        this.offsetY = y;
        this.offsetZ = z;
        this.set = set;
    }
    
    @Override
    public int size() {
        return this.set.cardinality();
    }
    
    @Override
    public boolean isEmpty() {
        return this.set.isEmpty();
    }
    
    @Override
    public boolean contains(final int x, final int y, final int z) {
        return this.set.get(MathMan.tripleSearchCoords(x - this.offsetX, y - this.offsetY, z - this.offsetZ));
    }
    
    @Override
    public boolean contains(final Object o) {
        if (o instanceof final BlockVector3 v) {
            return this.contains(v.getBlockX(), v.getBlockY(), v.getBlockZ());
        }
        return false;
    }
    
    public LocalBlockVectorSet clone() {
        return new LocalBlockVectorSet(this.offsetX, this.offsetY, this.offsetZ, this.set.clone());
    }
    
    public boolean containsRadius(final int x, final int y, final int z, final int radius) {
        if (radius <= 0) {
            return this.contains(x, y, z);
        }
        final int length = radius * 2;
        if (this.size() < length * length * length) {
            int index = -1;
            while ((index = this.set.nextSetBit(index + 1)) != -1) {
                final int b1 = index & 0xFF;
                final int b2 = index >> 8 & 0xFF;
                final int b3 = index >> 15 & 0xFF;
                final int b4 = index >> 23 & 0xFF;
                final int ix = this.offsetX + (b3 + ((b2 & 0x7) << 8) << 21 >> 21);
                final int iy = this.offsetY + b1 * (((b2 >> 6 & 0x1) == 0x0) ? 1 : -1);
                final int iz = this.offsetZ + (b4 + ((b2 >> 3 & 0x7) << 8) << 21 >> 21);
                if (Math.abs(ix - x) <= radius && Math.abs(iz - z) <= radius && Math.abs(iy - y) <= radius) {
                    return true;
                }
            }
            return false;
        }
        for (int xx = -radius; xx <= radius; ++xx) {
            for (int yy = -radius; yy <= radius; ++yy) {
                for (int zz = -radius; zz <= radius; ++zz) {
                    if (this.contains(x + xx, y + yy, z + zz)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public void setOffset(final int x, final int z) {
        this.offsetX = x;
        this.offsetZ = z;
    }
    
    public void setOffset(final int x, final int y, final int z) {
        this.offsetX = x;
        this.offsetY = y;
        this.offsetZ = z;
    }
    
    protected MutableBlockVector3 getIndex(final int getIndex) {
        final int size = this.size();
        if (getIndex > size) {
            return null;
        }
        int index = -1;
        for (int i = 0; i <= getIndex; ++i) {
            index = this.set.nextSetBit(index + 1);
        }
        if (index != -1) {
            final int b1 = index & 0xFF;
            final int b2 = index >> 8 & 0xFF;
            final int b3 = index >> 15 & 0xFF;
            final int b4 = index >> 23 & 0xFF;
            final int x = this.offsetX + (b3 + ((b2 & 0x7) << 8) << 21 >> 21);
            final int y = this.offsetY + b1 * (((b2 >> 6 & 0x1) == 0x0) ? 1 : -1);
            final int z = this.offsetZ + (b4 + ((b2 >> 3 & 0x7) << 8) << 21 >> 21);
            return MutableBlockVector3.get(x, y, z);
        }
        return null;
    }
    
    @Nonnull
    @Override
    public Iterator<BlockVector3> iterator() {
        return new Iterator<BlockVector3>() {
            final MutableBlockVector3 mutable = new MutableBlockVector3(0, 0, 0);
            int index = LocalBlockVectorSet.this.set.nextSetBit(0);
            int previous = -1;
            
            @Override
            public void remove() {
                LocalBlockVectorSet.this.set.clear(this.previous);
            }
            
            @Override
            public boolean hasNext() {
                return this.index != -1;
            }
            
            @Override
            public BlockVector3 next() {
                if (this.index != -1) {
                    final int b1 = this.index & 0xFF;
                    final int b2 = this.index >> 8 & 0xFF;
                    final int b3 = this.index >> 15 & 0xFF;
                    final int b4 = this.index >> 23 & 0xFF;
                    final int x = LocalBlockVectorSet.this.offsetX + (b3 + ((b2 & 0x7) << 8) << 21 >> 21);
                    final int y = LocalBlockVectorSet.this.offsetY + b1 * (((b2 >> 6 & 0x1) == 0x0) ? 1 : -1);
                    final int z = LocalBlockVectorSet.this.offsetZ + (b4 + ((b2 >> 3 & 0x7) << 8) << 21 >> 21);
                    this.mutable.mutX(x);
                    this.mutable.mutY(y);
                    this.mutable.mutZ(z);
                    this.previous = this.index;
                    this.index = LocalBlockVectorSet.this.set.nextSetBit(this.index + 1);
                    return this.mutable;
                }
                return null;
            }
        };
    }
    
    @Nonnull
    @Override
    public Object[] toArray() {
        return this.toArray((Object[])null);
    }
    
    @Nonnull
    @Override
    public <T> T[] toArray(T[] array) {
        final int size = this.size();
        if (array == null || array.length < size) {
            array = (T[])new BlockVector3[size];
        }
        int index = 0;
        for (int i = 0; i < size; ++i) {
            index = this.set.nextSetBit(index);
            final int b1 = index & 0xFF;
            final int b2 = index >> 8 & 0xFF;
            final int b3 = index >> 15 & 0xFF;
            final int b4 = index >> 23 & 0xFF;
            final int x = this.offsetX + (b3 + ((b2 & 0x7) << 8) << 21 >> 21);
            final int y = this.offsetY + b1 * (((b2 >> 6 & 0x1) == 0x0) ? 1 : -1);
            final int z = this.offsetZ + (b4 + ((b2 >> 3 & 0x7) << 8) << 21 >> 21);
            array[i] = (T)BlockVector3.at(x, y, z);
            ++index;
        }
        return array;
    }
    
    public boolean canAdd(final int x, final int y, final int z) {
        if (this.offsetX == Integer.MAX_VALUE) {
            return false;
        }
        final int relX = x - this.offsetX;
        final int relZ = z - this.offsetZ;
        if (relX > 1023 || relX < -1024 || relZ > 1023 || relZ < -1024) {
            return false;
        }
        final int relY = y - this.offsetY;
        return relY >= -256 && relY <= 255;
    }
    
    @Override
    public boolean add(final int x, final int y, final int z) {
        if (this.offsetX == Integer.MAX_VALUE) {
            this.offsetX = x;
            this.offsetZ = z;
        }
        final int relX = x - this.offsetX;
        final int relZ = z - this.offsetZ;
        final int relY = y - this.offsetY;
        if (relX > 1023 || relX < -1024 || relZ > 1023 || relZ < -1024 || relY < -256 || relY > 255) {
            throw new UnsupportedOperationException("LocalVectorSet can only contain vectors within 1024 blocks (cuboid) of the first entry. Attempted to set block at " + x + ", " + y + ", " + z + ". With origin " + this.offsetX + " " + this.offsetY + " " + this.offsetZ);
        }
        final int index = this.getIndex(x, y, z);
        if (this.set.get(index)) {
            return false;
        }
        this.set.set(index);
        return true;
    }
    
    @Override
    public boolean add(final BlockVector3 vector) {
        return this.add(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ());
    }
    
    private int getIndex(final BlockVector3 vector) {
        return MathMan.tripleSearchCoords(vector.getBlockX() - this.offsetX, vector.getBlockY() - this.offsetY, vector.getBlockZ() - this.offsetZ);
    }
    
    private int getIndex(final int x, final int y, final int z) {
        return MathMan.tripleSearchCoords(x - this.offsetX, y - this.offsetY, z - this.offsetZ);
    }
    
    public boolean remove(final int x, final int y, final int z) {
        final int relX = x - this.offsetX;
        final int relZ = z - this.offsetZ;
        final int relY = y - this.offsetY;
        if (relX > 1023 || relX < -1024 || relZ > 1023 || relZ < -1024 || relY < -256 || relY > 255) {
            return false;
        }
        final int index = MathMan.tripleSearchCoords(relX, relY, relZ);
        final boolean value = this.set.get(index);
        this.set.clear(index);
        return value;
    }
    
    @Override
    public boolean remove(final Object o) {
        if (o instanceof final BlockVector3 v) {
            return this.remove(v.getBlockX(), v.getBlockY(), v.getBlockZ());
        }
        return false;
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        for (final Object o : c) {
            if (!this.contains(o)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean addAll(final Collection<? extends BlockVector3> c) {
        boolean result = false;
        for (final BlockVector3 v : c) {
            result |= this.add(v);
        }
        return result;
    }
    
    @Override
    public boolean retainAll(@Nonnull final Collection<?> c) {
        boolean result = false;
        final int size = this.size();
        int index = -1;
        final MutableBlockVector3 mVec = MutableBlockVector3.get(0, 0, 0);
        for (int i = 0; i < size; ++i) {
            index = this.set.nextSetBit(index + 1);
            final int b1 = index & 0xFF;
            final int b2 = index >> 8 & 0xFF;
            final int b3 = index >> 15 & 0xFF;
            final int b4 = index >> 23 & 0xFF;
            final int x = this.offsetX + (b3 + ((b2 & 0x7) << 8) << 21 >> 21);
            final int y = this.offsetY + b1 * (((b2 >> 6 & 0x1) == 0x0) ? 1 : -1);
            final int z = this.offsetZ + (b4 + ((b2 >> 3 & 0x7) << 8) << 21 >> 21);
            mVec.mutX(x);
            mVec.mutY(y);
            mVec.mutZ(z);
            if (!c.contains(mVec)) {
                result = true;
                this.set.clear(index);
            }
        }
        return result;
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        boolean result = false;
        for (final Object o : c) {
            result |= this.remove(o);
        }
        return result;
    }
    
    public void forEach(final BlockVectorSetVisitor visitor) {
        final int size = this.size();
        int index = -1;
        for (int i = 0; i < size; ++i) {
            index = this.set.nextSetBit(index + 1);
            final int b1 = index & 0xFF;
            final int b2 = index >> 8 & 0xFF;
            final int b3 = index >> 15 & 0xFF;
            final int b4 = index >> 23 & 0xFF;
            final int x = this.offsetX + (b3 + ((b2 & 0x7) << 8) << 21 >> 21);
            final int y = this.offsetY + b1 * (((b2 >> 6 & 0x1) == 0x0) ? 1 : -1);
            final int z = this.offsetZ + (b4 + ((b2 >> 3 & 0x7) << 8) << 21 >> 21);
            visitor.run(x, y, z, index);
        }
    }
    
    @Override
    public void clear() {
        this.offsetZ = Integer.MAX_VALUE;
        this.offsetX = Integer.MAX_VALUE;
        this.set.clear();
    }
    
    public interface BlockVectorSetVisitor
    {
        void run(final int x, final int y, final int z, final int index);
    }
}
