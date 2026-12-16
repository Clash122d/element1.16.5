// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import java.util.NoSuchElementException;
import java.util.Spliterator;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.function.IntConsumer;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigArrays;
import java.util.stream.IntStream;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Size64;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Hash;
import java.io.Serializable;

public class IntOpenHashBigSet extends AbstractIntSet implements Serializable, Cloneable, Hash, Size64
{
    private static final long serialVersionUID = 0L;
    private static final boolean ASSERTS = false;
    protected transient int[][] key;
    protected transient long mask;
    protected transient int segmentMask;
    protected transient int baseMask;
    protected transient boolean containsNull;
    protected transient long n;
    protected transient long maxFill;
    protected final transient long minN;
    protected final float f;
    protected long size;
    
    private void initMasks() {
        this.mask = this.n - 1L;
        this.segmentMask = this.key[0].length - 1;
        this.baseMask = this.key.length - 1;
    }
    
    public IntOpenHashBigSet(final long expected, final float f) {
        if (f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("Load factor must be greater than 0 and smaller than or equal to 1");
        }
        if (this.n < 0L) {
            throw new IllegalArgumentException("The expected number of elements must be nonnegative");
        }
        this.f = f;
        final long bigArraySize = HashCommon.bigArraySize(expected, f);
        this.n = bigArraySize;
        this.minN = bigArraySize;
        this.maxFill = HashCommon.maxFill(this.n, f);
        this.key = IntBigArrays.newBigArray(this.n);
        this.initMasks();
    }
    
    public IntOpenHashBigSet(final long expected) {
        this(expected, 0.75f);
    }
    
    public IntOpenHashBigSet() {
        this(16L, 0.75f);
    }
    
    public IntOpenHashBigSet(final Collection<? extends Integer> c, final float f) {
        this(Size64.sizeOf(c), f);
        this.addAll(c);
    }
    
    public IntOpenHashBigSet(final Collection<? extends Integer> c) {
        this(c, 0.75f);
    }
    
    public IntOpenHashBigSet(final IntCollection c, final float f) {
        this(Size64.sizeOf(c), f);
        this.addAll(c);
    }
    
    public IntOpenHashBigSet(final IntCollection c) {
        this(c, 0.75f);
    }
    
    public IntOpenHashBigSet(final IntIterator i, final float f) {
        this(16L, f);
        while (i.hasNext()) {
            this.add(i.nextInt());
        }
    }
    
    public IntOpenHashBigSet(final IntIterator i) {
        this(i, 0.75f);
    }
    
    public IntOpenHashBigSet(final Iterator<?> i, final float f) {
        this(IntIterators.asIntIterator(i), f);
    }
    
    public IntOpenHashBigSet(final Iterator<?> i) {
        this(IntIterators.asIntIterator(i));
    }
    
    public IntOpenHashBigSet(final int[] a, final int offset, final int length, final float f) {
        this((length < 0) ? 0L : length, f);
        IntArrays.ensureOffsetLength(a, offset, length);
        for (int i = 0; i < length; ++i) {
            this.add(a[offset + i]);
        }
    }
    
    public IntOpenHashBigSet(final int[] a, final int offset, final int length) {
        this(a, offset, length, 0.75f);
    }
    
    public IntOpenHashBigSet(final int[] a, final float f) {
        this(a, 0, a.length, f);
    }
    
    public IntOpenHashBigSet(final int[] a) {
        this(a, 0.75f);
    }
    
    public static IntOpenHashBigSet toBigSet(final IntStream stream) {
        return stream.collect(IntOpenHashBigSet::new, IntOpenHashBigSet::add, IntOpenHashBigSet::addAll);
    }
    
    public static IntOpenHashBigSet toBigSetWithExpectedSize(final IntStream stream, final long expectedSize) {
        return stream.collect(() -> new IntOpenHashBigSet(expectedSize), IntOpenHashBigSet::add, IntOpenHashBigSet::addAll);
    }
    
    private long realSize() {
        return this.containsNull ? (this.size - 1L) : this.size;
    }
    
    public void ensureCapacity(final long capacity) {
        final long needed = HashCommon.bigArraySize(capacity, this.f);
        if (needed > this.n) {
            this.rehash(needed);
        }
    }
    
    @Override
    public boolean addAll(final Collection<? extends Integer> c) {
        final long size = Size64.sizeOf(c);
        if (this.f <= 0.5) {
            this.ensureCapacity(size);
        }
        else {
            this.ensureCapacity(this.size64() + size);
        }
        return super.addAll(c);
    }
    
    @Override
    public boolean addAll(final IntCollection c) {
        final long size = Size64.sizeOf(c);
        if (this.f <= 0.5) {
            this.ensureCapacity(size);
        }
        else {
            this.ensureCapacity(this.size64() + size);
        }
        return super.addAll(c);
    }
    
    @Override
    public boolean add(final int k) {
        if (k == 0) {
            if (this.containsNull) {
                return false;
            }
            this.containsNull = true;
        }
        else {
            final int[][] key = this.key;
            final long h = HashCommon.mix((long)k);
            int base;
            int displ;
            int curr;
            if ((curr = key[base = (int)((h & this.mask) >>> 27)][displ = (int)(h & (long)this.segmentMask)]) != 0) {
                if (curr == k) {
                    return false;
                }
                while ((curr = key[base = (base + (((displ = (displ + 1 & this.segmentMask)) == 0) ? 1 : 0) & this.baseMask)][displ]) != 0) {
                    if (curr == k) {
                        return false;
                    }
                }
            }
            key[base][displ] = k;
        }
        if (this.size++ >= this.maxFill) {
            this.rehash(2L * this.n);
        }
        return true;
    }
    
    protected final void shiftKeys(long pos) {
        final int[][] key = this.key;
        long last = 0L;
    Label_0006:
        while (true) {
            pos = ((last = pos) + 1L & this.mask);
            while (BigArrays.get(key, pos) != 0) {
                final long slot = HashCommon.mix((long)BigArrays.get(key, pos)) & this.mask;
                Label_0103: {
                    if (last <= pos) {
                        if (last >= slot) {
                            break Label_0103;
                        }
                        if (slot > pos) {
                            break Label_0103;
                        }
                    }
                    else if (last >= slot && slot > pos) {
                        break Label_0103;
                    }
                    pos = (pos + 1L & this.mask);
                    continue;
                }
                BigArrays.set(key, last, BigArrays.get(key, pos));
                continue Label_0006;
            }
            break;
        }
        BigArrays.set(key, last, 0);
    }
    
    private boolean removeEntry(final int base, final int displ) {
        --this.size;
        this.shiftKeys(base * 134217728L + displ);
        if (this.n > this.minN && this.size < this.maxFill / 4L && this.n > 16L) {
            this.rehash(this.n / 2L);
        }
        return true;
    }
    
    private boolean removeNullEntry() {
        this.containsNull = false;
        --this.size;
        if (this.n > this.minN && this.size < this.maxFill / 4L && this.n > 16L) {
            this.rehash(this.n / 2L);
        }
        return true;
    }
    
    @Override
    public boolean remove(final int k) {
        if (k == 0) {
            return this.containsNull && this.removeNullEntry();
        }
        final int[][] key = this.key;
        final long h = HashCommon.mix((long)k);
        int base;
        int displ;
        int curr;
        if ((curr = key[base = (int)((h & this.mask) >>> 27)][displ = (int)(h & (long)this.segmentMask)]) == 0) {
            return false;
        }
        if (curr == k) {
            return this.removeEntry(base, displ);
        }
        while ((curr = key[base = (base + (((displ = (displ + 1 & this.segmentMask)) == 0) ? 1 : 0) & this.baseMask)][displ]) != 0) {
            if (curr == k) {
                return this.removeEntry(base, displ);
            }
        }
        return false;
    }
    
    @Override
    public boolean contains(final int k) {
        if (k == 0) {
            return this.containsNull;
        }
        final int[][] key = this.key;
        final long h = HashCommon.mix((long)k);
        int base;
        int displ;
        int curr;
        if ((curr = key[base = (int)((h & this.mask) >>> 27)][displ = (int)(h & (long)this.segmentMask)]) == 0) {
            return false;
        }
        if (curr == k) {
            return true;
        }
        while ((curr = key[base = (base + (((displ = (displ + 1 & this.segmentMask)) == 0) ? 1 : 0) & this.baseMask)][displ]) != 0) {
            if (curr == k) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void clear() {
        if (this.size == 0L) {
            return;
        }
        this.size = 0L;
        this.containsNull = false;
        BigArrays.fill(this.key, 0);
    }
    
    @Override
    public IntIterator iterator() {
        return new SetIterator();
    }
    
    @Override
    public IntSpliterator spliterator() {
        return new SetSpliterator();
    }
    
    @Override
    public void forEach(final IntConsumer action) {
        if (this.containsNull) {
            action.accept(0);
        }
        long pos = 0L;
        final long max = this.n;
        final int[][] key = this.key;
        while (pos < max) {
            final int gotten = BigArrays.get(key, pos++);
            if (gotten != 0) {
                action.accept(gotten);
            }
        }
    }
    
    public boolean trim() {
        return this.trim(this.size);
    }
    
    public boolean trim(final long n) {
        final long l = HashCommon.bigArraySize(n, this.f);
        if (l >= this.n || this.size > HashCommon.maxFill(l, this.f)) {
            return true;
        }
        try {
            this.rehash(l);
        }
        catch (final OutOfMemoryError cantDoIt) {
            return false;
        }
        return true;
    }
    
    protected void rehash(final long newN) {
        final int[][] key = this.key;
        final int[][] newKey = IntBigArrays.newBigArray(newN);
        final long mask = newN - 1L;
        final int newSegmentMask = newKey[0].length - 1;
        final int newBaseMask = newKey.length - 1;
        int base = 0;
        int displ = 0;
        long i = this.realSize();
        while (i-- != 0L) {
            while (key[base][displ] == 0) {
                base += (((displ = (displ + 1 & this.segmentMask)) == 0) ? 1 : 0);
            }
            final int k = key[base][displ];
            final long h = HashCommon.mix((long)k);
            int b;
            int d;
            if (newKey[b = (int)((h & mask) >>> 27)][d = (int)(h & (long)newSegmentMask)] != 0) {
                while (newKey[b = (b + (((d = (d + 1 & newSegmentMask)) == 0) ? 1 : 0) & newBaseMask)][d] != 0) {}
            }
            newKey[b][d] = k;
            base += (((displ = (displ + 1 & this.segmentMask)) == 0) ? 1 : 0);
        }
        this.n = newN;
        this.key = newKey;
        this.initMasks();
        this.maxFill = HashCommon.maxFill(this.n, this.f);
    }
    
    @Deprecated
    @Override
    public int size() {
        return (int)Math.min(2147483647L, this.size);
    }
    
    @Override
    public long size64() {
        return this.size;
    }
    
    @Override
    public boolean isEmpty() {
        return this.size == 0L;
    }
    
    public IntOpenHashBigSet clone() {
        IntOpenHashBigSet c;
        try {
            c = (IntOpenHashBigSet)super.clone();
        }
        catch (final CloneNotSupportedException cantHappen) {
            throw new InternalError();
        }
        c.key = BigArrays.copy(this.key);
        c.containsNull = this.containsNull;
        return c;
    }
    
    @Override
    public int hashCode() {
        final int[][] key = this.key;
        int h = 0;
        int base = 0;
        int displ = 0;
        long j = this.realSize();
        while (j-- != 0L) {
            while (key[base][displ] == 0) {
                base += (((displ = (displ + 1 & this.segmentMask)) == 0) ? 1 : 0);
            }
            h += key[base][displ];
            base += (((displ = (displ + 1 & this.segmentMask)) == 0) ? 1 : 0);
        }
        return h;
    }
    
    private void writeObject(final ObjectOutputStream s) throws IOException {
        final IntIterator i = this.iterator();
        s.defaultWriteObject();
        long j = this.size;
        while (j-- != 0L) {
            s.writeInt(i.nextInt());
        }
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        this.n = HashCommon.bigArraySize(this.size, this.f);
        this.maxFill = HashCommon.maxFill(this.n, this.f);
        final int[][] bigArray = IntBigArrays.newBigArray(this.n);
        this.key = bigArray;
        final int[][] key = bigArray;
        this.initMasks();
        long i = this.size;
        while (i-- != 0L) {
            final int k = s.readInt();
            if (k == 0) {
                this.containsNull = true;
            }
            else {
                final long h = HashCommon.mix((long)k);
                int base;
                int displ;
                if (key[base = (int)((h & this.mask) >>> 27)][displ = (int)(h & (long)this.segmentMask)] != 0) {
                    while (key[base = (base + (((displ = (displ + 1 & this.segmentMask)) == 0) ? 1 : 0) & this.baseMask)][displ] != 0) {}
                }
                key[base][displ] = k;
            }
        }
    }
    
    private void checkTable() {
    }
    
    private class SetIterator implements IntIterator
    {
        int base;
        int displ;
        long last;
        long c;
        boolean mustReturnNull;
        IntArrayList wrapped;
        
        private SetIterator() {
            this.base = IntOpenHashBigSet.this.key.length;
            this.last = -1L;
            this.c = IntOpenHashBigSet.this.size;
            this.mustReturnNull = IntOpenHashBigSet.this.containsNull;
        }
        
        @Override
        public boolean hasNext() {
            return this.c != 0L;
        }
        
        @Override
        public int nextInt() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            --this.c;
            if (this.mustReturnNull) {
                this.mustReturnNull = false;
                this.last = IntOpenHashBigSet.this.n;
                return 0;
            }
            final int[][] key = IntOpenHashBigSet.this.key;
            while (this.displ != 0 || this.base > 0) {
                if (this.displ-- == 0) {
                    final int[][] array = key;
                    final int base = this.base - 1;
                    this.base = base;
                    this.displ = array[base].length - 1;
                }
                final int k = key[this.base][this.displ];
                if (k != 0) {
                    this.last = this.base * 134217728L + this.displ;
                    return k;
                }
            }
            this.last = Long.MIN_VALUE;
            final IntArrayList wrapped = this.wrapped;
            final int base2 = this.base - 1;
            this.base = base2;
            return wrapped.getInt(-base2 - 1);
        }
        
        private final void shiftKeys(long pos) {
            final int[][] key = IntOpenHashBigSet.this.key;
            long last = 0L;
        Label_0009:
            while (true) {
                pos = ((last = pos) + 1L & IntOpenHashBigSet.this.mask);
                int curr;
                while ((curr = BigArrays.get(key, pos)) != 0) {
                    final long slot = HashCommon.mix((long)curr) & IntOpenHashBigSet.this.mask;
                    Label_0114: {
                        if (last <= pos) {
                            if (last >= slot) {
                                break Label_0114;
                            }
                            if (slot > pos) {
                                break Label_0114;
                            }
                        }
                        else if (last >= slot && slot > pos) {
                            break Label_0114;
                        }
                        pos = (pos + 1L & IntOpenHashBigSet.this.mask);
                        continue;
                    }
                    if (pos < last) {
                        if (this.wrapped == null) {
                            this.wrapped = new IntArrayList();
                        }
                        this.wrapped.add(BigArrays.get(key, pos));
                    }
                    BigArrays.set(key, last, curr);
                    continue Label_0009;
                }
                break;
            }
            BigArrays.set(key, last, 0);
        }
        
        @Override
        public void remove() {
            if (this.last == -1L) {
                throw new IllegalStateException();
            }
            if (this.last == IntOpenHashBigSet.this.n) {
                IntOpenHashBigSet.this.containsNull = false;
            }
            else {
                if (this.base < 0) {
                    IntOpenHashBigSet.this.remove(this.wrapped.getInt(-this.base - 1));
                    this.last = -1L;
                    return;
                }
                this.shiftKeys(this.last);
            }
            final IntOpenHashBigSet this$0 = IntOpenHashBigSet.this;
            --this$0.size;
            this.last = -1L;
        }
    }
    
    private class SetSpliterator implements IntSpliterator
    {
        private static final int POST_SPLIT_CHARACTERISTICS = 257;
        long pos;
        long max;
        long c;
        boolean mustReturnNull;
        boolean hasSplit;
        
        SetSpliterator() {
            this.pos = 0L;
            this.max = IntOpenHashBigSet.this.n;
            this.c = 0L;
            this.mustReturnNull = IntOpenHashBigSet.this.containsNull;
            this.hasSplit = false;
        }
        
        SetSpliterator(final long pos, final long max, final boolean mustReturnNull, final boolean hasSplit) {
            this.pos = 0L;
            this.max = IntOpenHashBigSet.this.n;
            this.c = 0L;
            this.mustReturnNull = IntOpenHashBigSet.this.containsNull;
            this.hasSplit = false;
            this.pos = pos;
            this.max = max;
            this.mustReturnNull = mustReturnNull;
            this.hasSplit = hasSplit;
        }
        
        @Override
        public boolean tryAdvance(final IntConsumer action) {
            if (this.mustReturnNull) {
                this.mustReturnNull = false;
                ++this.c;
                action.accept(0);
                return true;
            }
            final int[][] key = IntOpenHashBigSet.this.key;
            while (this.pos < this.max) {
                final int gotten = BigArrays.get(key, this.pos);
                if (gotten != 0) {
                    ++this.c;
                    ++this.pos;
                    action.accept(gotten);
                    return true;
                }
                ++this.pos;
            }
            return false;
        }
        
        @Override
        public void forEachRemaining(final IntConsumer action) {
            if (this.mustReturnNull) {
                this.mustReturnNull = false;
                action.accept(0);
                ++this.c;
            }
            final int[][] key = IntOpenHashBigSet.this.key;
            while (this.pos < this.max) {
                final int gotten = BigArrays.get(key, this.pos);
                if (gotten != 0) {
                    action.accept(gotten);
                    ++this.c;
                }
                ++this.pos;
            }
        }
        
        @Override
        public int characteristics() {
            return this.hasSplit ? 257 : 321;
        }
        
        @Override
        public long estimateSize() {
            if (!this.hasSplit) {
                return IntOpenHashBigSet.this.size - this.c;
            }
            return Math.min(IntOpenHashBigSet.this.size - this.c, (long)(IntOpenHashBigSet.this.realSize() / (double)IntOpenHashBigSet.this.n * (this.max - this.pos)) + (long)(this.mustReturnNull ? 1 : 0));
        }
        
        @Override
        public SetSpliterator trySplit() {
            if (this.pos >= this.max - 1L) {
                return null;
            }
            final long retLen = this.max - this.pos >> 1;
            if (retLen <= 1L) {
                return null;
            }
            long myNewPos = this.pos + retLen;
            myNewPos = BigArrays.nearestSegmentStart(myNewPos, this.pos + 1L, this.max - 1L);
            final long retPos = this.pos;
            final long retMax = myNewPos;
            final SetSpliterator split = new SetSpliterator(retPos, retMax, this.mustReturnNull, true);
            this.pos = myNewPos;
            this.mustReturnNull = false;
            this.hasSplit = true;
            return split;
        }
        
        @Override
        public long skip(long n) {
            if (n < 0L) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            if (n == 0L) {
                return 0L;
            }
            long skipped = 0L;
            if (this.mustReturnNull) {
                this.mustReturnNull = false;
                ++skipped;
                --n;
            }
            final int[][] key = IntOpenHashBigSet.this.key;
            while (this.pos < this.max && n > 0L) {
                if (BigArrays.get(key, this.pos++) != 0) {
                    ++skipped;
                    --n;
                }
            }
            return skipped;
        }
    }
}
