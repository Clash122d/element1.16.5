// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.Spliterator;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import java.io.Serializable;

public class BooleanArraySet extends AbstractBooleanSet implements Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    protected transient boolean[] a;
    protected int size;
    
    public BooleanArraySet(final boolean[] a) {
        this.a = a;
        this.size = a.length;
    }
    
    public BooleanArraySet() {
        this.a = BooleanArrays.EMPTY_ARRAY;
    }
    
    public BooleanArraySet(final int capacity) {
        this.a = new boolean[capacity];
    }
    
    public BooleanArraySet(final BooleanCollection c) {
        this(c.size());
        this.addAll(c);
    }
    
    public BooleanArraySet(final Collection<? extends Boolean> c) {
        this(c.size());
        this.addAll(c);
    }
    
    public BooleanArraySet(final BooleanSet c) {
        this(c.size());
        int i = 0;
        for (final boolean x : c) {
            this.a[i] = x;
            ++i;
        }
        this.size = i;
    }
    
    public BooleanArraySet(final Set<? extends Boolean> c) {
        this(c.size());
        int i = 0;
        for (final Boolean x : c) {
            this.a[i] = x;
            ++i;
        }
        this.size = i;
    }
    
    public BooleanArraySet(final boolean[] a, final int size) {
        this.a = a;
        this.size = size;
        if (size > a.length) {
            throw new IllegalArgumentException("The provided size (" + size + ") is larger than or equal to the array size (" + a.length + ")");
        }
    }
    
    public static BooleanArraySet of() {
        return ofUnchecked();
    }
    
    public static BooleanArraySet of(final boolean e) {
        return ofUnchecked(e);
    }
    
    public static BooleanArraySet of(final boolean... a) {
        if (a.length == 2) {
            if (a[0] == a[1]) {
                throw new IllegalArgumentException("Duplicate element: " + a[1]);
            }
        }
        else if (a.length > 2) {
            BooleanOpenHashSet.of(a);
        }
        return ofUnchecked(a);
    }
    
    public static BooleanArraySet ofUnchecked() {
        return new BooleanArraySet();
    }
    
    public static BooleanArraySet ofUnchecked(final boolean... a) {
        return new BooleanArraySet(a);
    }
    
    private int findKey(final boolean o) {
        int i = this.size;
        while (i-- != 0) {
            if (this.a[i] == o) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public BooleanIterator iterator() {
        return new BooleanIterator() {
            int next = 0;
            
            @Override
            public boolean hasNext() {
                return this.next < BooleanArraySet.this.size;
            }
            
            @Override
            public boolean nextBoolean() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                return BooleanArraySet.this.a[this.next++];
            }
            
            @Override
            public void remove() {
                final int tail = BooleanArraySet.this.size-- - this.next--;
                System.arraycopy(BooleanArraySet.this.a, this.next + 1, BooleanArraySet.this.a, this.next, tail);
            }
            
            @Override
            public int skip(int n) {
                if (n < 0) {
                    throw new IllegalArgumentException("Argument must be nonnegative: " + n);
                }
                final int remaining = BooleanArraySet.this.size - this.next;
                if (n < remaining) {
                    this.next += n;
                    return n;
                }
                n = remaining;
                this.next = BooleanArraySet.this.size;
                return n;
            }
        };
    }
    
    @Override
    public BooleanSpliterator spliterator() {
        return new Spliterator();
    }
    
    @Override
    public boolean contains(final boolean k) {
        return this.findKey(k) != -1;
    }
    
    @Override
    public int size() {
        return this.size;
    }
    
    @Override
    public boolean remove(final boolean k) {
        final int pos = this.findKey(k);
        if (pos == -1) {
            return false;
        }
        for (int tail = this.size - pos - 1, i = 0; i < tail; ++i) {
            this.a[pos + i] = this.a[pos + i + 1];
        }
        --this.size;
        return true;
    }
    
    @Override
    public boolean add(final boolean k) {
        final int pos = this.findKey(k);
        if (pos != -1) {
            return false;
        }
        if (this.size == this.a.length) {
            final boolean[] b = new boolean[(this.size == 0) ? 2 : (this.size * 2)];
            int i = this.size;
            while (i-- != 0) {
                b[i] = this.a[i];
            }
            this.a = b;
        }
        this.a[this.size++] = k;
        return true;
    }
    
    @Override
    public void clear() {
        this.size = 0;
    }
    
    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }
    
    @Override
    public boolean[] toBooleanArray() {
        if (this.size == 0) {
            return BooleanArrays.EMPTY_ARRAY;
        }
        return Arrays.copyOf(this.a, this.size);
    }
    
    @Override
    public boolean[] toArray(boolean[] a) {
        if (a == null || a.length < this.size) {
            a = new boolean[this.size];
        }
        System.arraycopy(this.a, 0, a, 0, this.size);
        return a;
    }
    
    public BooleanArraySet clone() {
        BooleanArraySet c;
        try {
            c = (BooleanArraySet)super.clone();
        }
        catch (final CloneNotSupportedException cantHappen) {
            throw new InternalError();
        }
        c.a = this.a.clone();
        return c;
    }
    
    private void writeObject(final ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        for (int i = 0; i < this.size; ++i) {
            s.writeBoolean(this.a[i]);
        }
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        this.a = new boolean[this.size];
        for (int i = 0; i < this.size; ++i) {
            this.a[i] = s.readBoolean();
        }
    }
    
    private final class Spliterator implements BooleanSpliterator
    {
        boolean hasSplit;
        int pos;
        int max;
        
        public Spliterator(final BooleanArraySet set) {
            this(set, 0, set.size, false);
        }
        
        private Spliterator(final int pos, final int max, final boolean hasSplit) {
            this.hasSplit = false;
            assert pos <= max : "pos " + pos + " must be <= max " + max;
            this.pos = pos;
            this.max = max;
            this.hasSplit = hasSplit;
        }
        
        private int getWorkingMax() {
            return this.hasSplit ? this.max : BooleanArraySet.this.size;
        }
        
        @Override
        public int characteristics() {
            return 16721;
        }
        
        @Override
        public long estimateSize() {
            return this.getWorkingMax() - this.pos;
        }
        
        @Override
        public boolean tryAdvance(final BooleanConsumer action) {
            if (this.pos >= this.getWorkingMax()) {
                return false;
            }
            action.accept(BooleanArraySet.this.a[this.pos++]);
            return true;
        }
        
        @Override
        public void forEachRemaining(final BooleanConsumer action) {
            final int max = this.getWorkingMax();
            while (this.pos < max) {
                action.accept(BooleanArraySet.this.a[this.pos]);
                ++this.pos;
            }
        }
        
        @Override
        public long skip(long n) {
            if (n < 0L) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            final int max = this.getWorkingMax();
            if (this.pos >= max) {
                return 0L;
            }
            final int remaining = max - this.pos;
            if (n < remaining) {
                this.pos = SafeMath.safeLongToInt(this.pos + n);
                return n;
            }
            n = remaining;
            this.pos = max;
            return n;
        }
        
        @Override
        public BooleanSpliterator trySplit() {
            final int max = this.getWorkingMax();
            final int retLen = max - this.pos >> 1;
            if (retLen <= 1) {
                return null;
            }
            this.max = max;
            final int retMax;
            final int myNewPos = retMax = this.pos + retLen;
            final int oldPos = this.pos;
            this.pos = myNewPos;
            this.hasSplit = true;
            return new Spliterator(oldPos, retMax, true);
        }
    }
}
