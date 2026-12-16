// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigListIterator;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.DataOutputStream;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectBigListIterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigArrays;
import java.util.Iterator;
import java.util.RandomAccess;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.AbstractObjectBigList;

public class LongArrayFrontCodedBigList extends AbstractObjectBigList<long[]> implements Serializable, Cloneable, RandomAccess
{
    private static final long serialVersionUID = 1L;
    protected final long n;
    protected final int ratio;
    protected final long[][] array;
    protected transient long[][] p;
    
    public LongArrayFrontCodedBigList(final Iterator<long[]> arrays, final int ratio) {
        if (ratio < 1) {
            throw new IllegalArgumentException("Illegal ratio (" + ratio + ")");
        }
        long[][] array = LongBigArrays.EMPTY_BIG_ARRAY;
        long[][] p = LongBigArrays.EMPTY_BIG_ARRAY;
        final long[][] a = new long[2][];
        long curSize = 0L;
        long n = 0L;
        int b = 0;
        while (arrays.hasNext()) {
            a[b] = arrays.next();
            int length = a[b].length;
            if (n % ratio == 0L) {
                p = BigArrays.grow(p, n / ratio + 1L);
                BigArrays.set(p, n / ratio, curSize);
                array = BigArrays.grow(array, curSize + LongArrayFrontCodedList.count(length) + length, curSize);
                curSize += LongArrayFrontCodedList.writeInt(array, length, curSize);
                BigArrays.copyToBig(a[b], 0, array, curSize, length);
                curSize += length;
            }
            else {
                int minLength;
                int common;
                for (minLength = Math.min(a[1 - b].length, length), common = 0; common < minLength && a[0][common] == a[1][common]; ++common) {}
                length -= common;
                array = BigArrays.grow(array, curSize + LongArrayFrontCodedList.count(length) + LongArrayFrontCodedList.count(common) + length, curSize);
                curSize += LongArrayFrontCodedList.writeInt(array, length, curSize);
                curSize += LongArrayFrontCodedList.writeInt(array, common, curSize);
                BigArrays.copyToBig(a[b], common, array, curSize, length);
                curSize += length;
            }
            b = 1 - b;
            ++n;
        }
        this.n = n;
        this.ratio = ratio;
        this.array = BigArrays.trim(array, curSize);
        this.p = BigArrays.trim(p, (n + ratio - 1L) / ratio);
    }
    
    public LongArrayFrontCodedBigList(final Collection<long[]> c, final int ratio) {
        this(c.iterator(), ratio);
    }
    
    public int ratio() {
        return this.ratio;
    }
    
    private int length(final long index) {
        final long[][] array = this.array;
        final int delta = (int)(index % this.ratio);
        long pos = BigArrays.get(this.p, index / this.ratio);
        int length = LongArrayFrontCodedList.readInt(array, pos);
        if (delta == 0) {
            return length;
        }
        pos += LongArrayFrontCodedList.count(length) + length;
        length = LongArrayFrontCodedList.readInt(array, pos);
        int common = LongArrayFrontCodedList.readInt(array, pos + LongArrayFrontCodedList.count(length));
        for (int i = 0; i < delta - 1; ++i) {
            pos += LongArrayFrontCodedList.count(length) + LongArrayFrontCodedList.count(common) + length;
            length = LongArrayFrontCodedList.readInt(array, pos);
            common = LongArrayFrontCodedList.readInt(array, pos + LongArrayFrontCodedList.count(length));
        }
        return length + common;
    }
    
    public int arrayLength(final long index) {
        this.ensureRestrictedIndex(index);
        return this.length(index);
    }
    
    private int extract(final long index, final long[] a, final int offset, final int length) {
        final int delta = (int)(index % this.ratio);
        final long startPos = BigArrays.get(this.p, index / this.ratio);
        long pos;
        int arrayLength = LongArrayFrontCodedList.readInt(this.array, pos = startPos);
        int currLen = 0;
        if (delta == 0) {
            pos = BigArrays.get(this.p, index / this.ratio) + LongArrayFrontCodedList.count(arrayLength);
            BigArrays.copyFromBig(this.array, pos, a, offset, Math.min(length, arrayLength));
            return arrayLength;
        }
        int common = 0;
        for (int i = 0; i < delta; ++i) {
            final long prevArrayPos = pos + LongArrayFrontCodedList.count(arrayLength) + ((i != 0) ? LongArrayFrontCodedList.count(common) : 0);
            pos = prevArrayPos + arrayLength;
            arrayLength = LongArrayFrontCodedList.readInt(this.array, pos);
            common = LongArrayFrontCodedList.readInt(this.array, pos + LongArrayFrontCodedList.count(arrayLength));
            final int actualCommon = Math.min(common, length);
            if (actualCommon <= currLen) {
                currLen = actualCommon;
            }
            else {
                BigArrays.copyFromBig(this.array, prevArrayPos, a, currLen + offset, actualCommon - currLen);
                currLen = actualCommon;
            }
        }
        if (currLen < length) {
            BigArrays.copyFromBig(this.array, pos + LongArrayFrontCodedList.count(arrayLength) + LongArrayFrontCodedList.count(common), a, currLen + offset, Math.min(arrayLength, length - currLen));
        }
        return arrayLength + common;
    }
    
    @Override
    public long[] get(final long index) {
        return this.getArray(index);
    }
    
    public long[] getArray(final long index) {
        this.ensureRestrictedIndex(index);
        final int length = this.length(index);
        final long[] a = new long[length];
        this.extract(index, a, 0, length);
        return a;
    }
    
    public int get(final long index, final long[] a, final int offset, final int length) {
        this.ensureRestrictedIndex(index);
        LongArrays.ensureOffsetLength(a, offset, length);
        final int arrayLength = this.extract(index, a, offset, length);
        if (length >= arrayLength) {
            return arrayLength;
        }
        return length - arrayLength;
    }
    
    public int get(final long index, final long[] a) {
        return this.get(index, a, 0, a.length);
    }
    
    @Override
    public long size64() {
        return this.n;
    }
    
    @Override
    public ObjectBigListIterator<long[]> listIterator(final long start) {
        this.ensureIndex(start);
        return new ObjectBigListIterator<long[]>() {
            long[] s = LongArrays.EMPTY_ARRAY;
            long i = start;
            long pos = 0L;
            boolean inSync;
            
            {
                this.i = 0L;
                if (start != 0L) {
                    if (start != LongArrayFrontCodedBigList.this.n) {
                        this.pos = BigArrays.get(LongArrayFrontCodedBigList.this.p, start / LongArrayFrontCodedBigList.this.ratio);
                        int j = (int)(start % LongArrayFrontCodedBigList.this.ratio);
                        this.i = start - j;
                        while (j-- != 0) {
                            this.next();
                        }
                    }
                }
            }
            
            @Override
            public boolean hasNext() {
                return this.i < LongArrayFrontCodedBigList.this.n;
            }
            
            @Override
            public boolean hasPrevious() {
                return this.i > 0L;
            }
            
            @Override
            public long previousIndex() {
                return this.i - 1L;
            }
            
            @Override
            public long nextIndex() {
                return this.i;
            }
            
            @Override
            public long[] next() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                int length;
                if (this.i % LongArrayFrontCodedBigList.this.ratio == 0L) {
                    this.pos = BigArrays.get(LongArrayFrontCodedBigList.this.p, this.i / LongArrayFrontCodedBigList.this.ratio);
                    length = LongArrayFrontCodedList.readInt(LongArrayFrontCodedBigList.this.array, this.pos);
                    this.s = LongArrays.ensureCapacity(this.s, length, 0);
                    BigArrays.copyFromBig(LongArrayFrontCodedBigList.this.array, this.pos + LongArrayFrontCodedList.count(length), this.s, 0, length);
                    this.pos += length + LongArrayFrontCodedList.count(length);
                    this.inSync = true;
                }
                else if (this.inSync) {
                    length = LongArrayFrontCodedList.readInt(LongArrayFrontCodedBigList.this.array, this.pos);
                    final int common = LongArrayFrontCodedList.readInt(LongArrayFrontCodedBigList.this.array, this.pos + LongArrayFrontCodedList.count(length));
                    this.s = LongArrays.ensureCapacity(this.s, length + common, common);
                    BigArrays.copyFromBig(LongArrayFrontCodedBigList.this.array, this.pos + LongArrayFrontCodedList.count(length) + LongArrayFrontCodedList.count(common), this.s, common, length);
                    this.pos += LongArrayFrontCodedList.count(length) + LongArrayFrontCodedList.count(common) + length;
                    length += common;
                }
                else {
                    this.s = LongArrays.ensureCapacity(this.s, length = LongArrayFrontCodedBigList.this.length(this.i), 0);
                    LongArrayFrontCodedBigList.this.extract(this.i, this.s, 0, length);
                }
                ++this.i;
                return LongArrays.copy(this.s, 0, length);
            }
            
            @Override
            public long[] previous() {
                if (!this.hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.inSync = false;
                final LongArrayFrontCodedBigList this$0 = LongArrayFrontCodedBigList.this;
                final long n = this.i - 1L;
                this.i = n;
                return this$0.getArray(n);
            }
        };
    }
    
    public LongArrayFrontCodedBigList clone() {
        return this;
    }
    
    @Override
    public String toString() {
        final StringBuffer s = new StringBuffer();
        s.append("[");
        for (long i = 0L; i < this.n; ++i) {
            if (i != 0L) {
                s.append(", ");
            }
            s.append(LongArrayList.wrap(this.getArray(i)).toString());
        }
        s.append("]");
        return s.toString();
    }
    
    protected long[][] rebuildPointerArray() {
        final long[][] p = LongBigArrays.newBigArray((this.n + this.ratio - 1L) / this.ratio);
        final long[][] a = this.array;
        long pos = 0L;
        int skip = this.ratio - 1;
        long i = 0L;
        long j = 0L;
        while (i < this.n) {
            final int length = LongArrayFrontCodedList.readInt(a, pos);
            final int count = LongArrayFrontCodedList.count(length);
            if (++skip == this.ratio) {
                skip = 0;
                BigArrays.set(p, j++, pos);
                pos += count + length;
            }
            else {
                pos += count + LongArrayFrontCodedList.count(LongArrayFrontCodedList.readInt(a, pos + count)) + length;
            }
            ++i;
        }
        return p;
    }
    
    public void dump(final DataOutputStream array, final DataOutputStream pointers) throws IOException {
        for (final long[] array3 : this.array) {
            final long[] s = array3;
            for (final long e : array3) {
                array.writeLong(e);
            }
        }
        for (final long[] array4 : this.p) {
            final long[] s = array4;
            for (final long e : array4) {
                pointers.writeLong(e);
            }
        }
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        this.p = this.rebuildPointerArray();
    }
}
