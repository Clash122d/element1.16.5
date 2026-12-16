// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.function.Supplier;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigListIterator;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigList;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigArrays;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Size64;
import java.util.stream.Collector;
import java.io.Serializable;
import java.util.RandomAccess;

public class ReferenceBigArrayBigList<K> extends AbstractReferenceBigList<K> implements RandomAccess, Cloneable, Serializable
{
    private static final long serialVersionUID = -7046029254386353131L;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected final boolean wrapped;
    protected transient K[][] a;
    protected long size;
    private static final Collector<Object, ?, ReferenceBigArrayBigList<Object>> TO_LIST_COLLECTOR;
    
    protected ReferenceBigArrayBigList(final K[][] a, final boolean dummy) {
        this.a = a;
        this.wrapped = true;
    }
    
    public ReferenceBigArrayBigList(final long capacity) {
        if (capacity < 0L) {
            throw new IllegalArgumentException("Initial capacity (" + capacity + ") is negative");
        }
        if (capacity == 0L) {
            this.a = (K[][])ObjectBigArrays.EMPTY_BIG_ARRAY;
        }
        else {
            this.a = (K[][])ObjectBigArrays.newBigArray(capacity);
        }
        this.wrapped = false;
    }
    
    public ReferenceBigArrayBigList() {
        this.a = (K[][])ObjectBigArrays.DEFAULT_EMPTY_BIG_ARRAY;
        this.wrapped = false;
    }
    
    public ReferenceBigArrayBigList(final ReferenceCollection<? extends K> c) {
        this(Size64.sizeOf(c));
        if (c instanceof ReferenceBigList) {
            ((ReferenceBigList)c).getElements(0L, this.a, 0L, this.size = Size64.sizeOf(c));
        }
        else {
            final ObjectIterator<? extends K> i = c.iterator();
            while (i.hasNext()) {
                this.add(i.next());
            }
        }
    }
    
    public ReferenceBigArrayBigList(final Collection<? extends K> c) {
        this(Size64.sizeOf(c));
        if (c instanceof ReferenceBigList) {
            ((ReferenceBigList)c).getElements(0L, this.a, 0L, this.size = Size64.sizeOf(c));
        }
        else {
            final Iterator<? extends K> i = c.iterator();
            while (i.hasNext()) {
                this.add(i.next());
            }
        }
    }
    
    public ReferenceBigArrayBigList(final ReferenceBigList<? extends K> l) {
        this(l.size64());
        l.getElements(0L, this.a, 0L, this.size = l.size64());
    }
    
    public ReferenceBigArrayBigList(final K[][] a) {
        this(a, 0L, BigArrays.length(a));
    }
    
    public ReferenceBigArrayBigList(final K[][] a, final long offset, final long length) {
        this(length);
        BigArrays.copy(a, offset, this.a, 0L, length);
        this.size = length;
    }
    
    public ReferenceBigArrayBigList(final Iterator<? extends K> i) {
        this();
        while (i.hasNext()) {
            this.add(i.next());
        }
    }
    
    public ReferenceBigArrayBigList(final ObjectIterator<? extends K> i) {
        this();
        while (i.hasNext()) {
            this.add(i.next());
        }
    }
    
    public K[][] elements() {
        return this.a;
    }
    
    public static <K> ReferenceBigArrayBigList<K> wrap(final K[][] a, final long length) {
        if (length > BigArrays.length(a)) {
            throw new IllegalArgumentException("The specified length (" + length + ") is greater than the array size (" + BigArrays.length(a) + ")");
        }
        final ReferenceBigArrayBigList<K> l = new ReferenceBigArrayBigList<K>(a, false);
        l.size = length;
        return l;
    }
    
    public static <K> ReferenceBigArrayBigList<K> wrap(final K[][] a) {
        return wrap(a, BigArrays.length(a));
    }
    
    public static <K> ReferenceBigArrayBigList<K> of() {
        return new ReferenceBigArrayBigList<K>();
    }
    
    @SafeVarargs
    public static <K> ReferenceBigArrayBigList<K> of(final K... init) {
        return wrap((K[][])BigArrays.wrap((K[])init));
    }
    
    private ReferenceBigArrayBigList<K> combine(final ReferenceBigArrayBigList<? extends K> toAddFrom) {
        this.addAll(toAddFrom);
        return this;
    }
    
    public static <K> Collector<K, ?, ReferenceBigArrayBigList<K>> toBigList() {
        return (Collector<K, ?, ReferenceBigArrayBigList<K>>)ReferenceBigArrayBigList.TO_LIST_COLLECTOR;
    }
    
    public static <K> Collector<K, ?, ReferenceBigArrayBigList<K>> toBigListWithExpectedSize(final long expectedSize) {
        return (Collector<K, ?, ReferenceBigArrayBigList<K>>)Collector.of(() -> new ReferenceBigArrayBigList(expectedSize), ReferenceBigArrayBigList::add, ReferenceBigArrayBigList::combine, new Collector.Characteristics[0]);
    }
    
    public void ensureCapacity(final long capacity) {
        if (capacity <= BigArrays.length(this.a) || this.a == ObjectBigArrays.DEFAULT_EMPTY_BIG_ARRAY) {
            return;
        }
        if (this.wrapped) {
            this.a = BigArrays.forceCapacity(this.a, capacity, this.size);
        }
        else if (capacity > BigArrays.length(this.a)) {
            final Object[][] t = ObjectBigArrays.newBigArray(capacity);
            BigArrays.copy(this.a, 0L, t, 0L, this.size);
            this.a = (K[][])t;
        }
        assert this.size <= BigArrays.length(this.a);
    }
    
    private void grow(long capacity) {
        final long oldLength = BigArrays.length(this.a);
        if (capacity <= oldLength) {
            return;
        }
        if (this.a != ObjectBigArrays.DEFAULT_EMPTY_BIG_ARRAY) {
            capacity = Math.max(oldLength + (oldLength >> 1), capacity);
        }
        else if (capacity < 10L) {
            capacity = 10L;
        }
        if (this.wrapped) {
            this.a = BigArrays.forceCapacity(this.a, capacity, this.size);
        }
        else {
            final Object[][] t = ObjectBigArrays.newBigArray(capacity);
            BigArrays.copy(this.a, 0L, t, 0L, this.size);
            this.a = (K[][])t;
        }
        assert this.size <= BigArrays.length(this.a);
    }
    
    @Override
    public void add(final long index, final K k) {
        this.ensureIndex(index);
        this.grow(this.size + 1L);
        if (index != this.size) {
            BigArrays.copy(this.a, index, this.a, index + 1L, this.size - index);
        }
        BigArrays.set(this.a, index, k);
        ++this.size;
        assert this.size <= BigArrays.length(this.a);
    }
    
    @Override
    public boolean add(final K k) {
        this.grow(this.size + 1L);
        BigArrays.set(this.a, this.size++, k);
        assert this.size <= BigArrays.length(this.a);
        return true;
    }
    
    @Override
    public K get(final long index) {
        if (index >= this.size) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is greater than or equal to list size (" + this.size + ")");
        }
        return BigArrays.get(this.a, index);
    }
    
    @Override
    public long indexOf(final Object k) {
        for (long i = 0L; i < this.size; ++i) {
            if (k == BigArrays.get(this.a, i)) {
                return i;
            }
        }
        return -1L;
    }
    
    @Override
    public long lastIndexOf(final Object k) {
        long i = this.size;
        while (i-- != 0L) {
            if (k == BigArrays.get(this.a, i)) {
                return i;
            }
        }
        return -1L;
    }
    
    @Override
    public K remove(final long index) {
        if (index >= this.size) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is greater than or equal to list size (" + this.size + ")");
        }
        final K old = BigArrays.get(this.a, index);
        --this.size;
        if (index != this.size) {
            BigArrays.copy(this.a, index + 1L, this.a, index, this.size - index);
        }
        BigArrays.set(this.a, this.size, (K)null);
        assert this.size <= BigArrays.length(this.a);
        return old;
    }
    
    @Override
    public boolean remove(final Object k) {
        final long index = this.indexOf(k);
        if (index == -1L) {
            return false;
        }
        this.remove(index);
        assert this.size <= BigArrays.length(this.a);
        return true;
    }
    
    @Override
    public K set(final long index, final K k) {
        if (index >= this.size) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is greater than or equal to list size (" + this.size + ")");
        }
        final K old = BigArrays.get(this.a, index);
        BigArrays.set(this.a, index, k);
        return old;
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        K[] s = null;
        K[] d = null;
        int ss = -1;
        int sd = 134217728;
        int ds = -1;
        int dd = 134217728;
        for (long i = 0L; i < this.size; ++i) {
            if (sd == 134217728) {
                sd = 0;
                s = this.a[++ss];
            }
            if (!c.contains(s[sd])) {
                if (dd == 134217728) {
                    d = this.a[++ds];
                    dd = 0;
                }
                d[dd++] = s[sd];
            }
            ++sd;
        }
        final long j = BigArrays.index(ds, dd);
        BigArrays.fill(this.a, j, this.size, (K)null);
        final boolean modified = this.size != j;
        this.size = j;
        return modified;
    }
    
    @Override
    public boolean addAll(long index, final Collection<? extends K> c) {
        if (c instanceof ReferenceList) {
            return this.addAll(index, (ReferenceList)c);
        }
        if (c instanceof ReferenceBigList) {
            return this.addAll(index, (ReferenceBigList)c);
        }
        this.ensureIndex(index);
        int n = c.size();
        if (n == 0) {
            return false;
        }
        this.grow(this.size + n);
        BigArrays.copy(this.a, index, this.a, index + n, this.size - index);
        final Iterator<? extends K> i = c.iterator();
        this.size += n;
        assert this.size <= BigArrays.length(this.a);
        while (n-- != 0) {
            BigArrays.set(this.a, index++, (K)i.next());
        }
        return true;
    }
    
    @Override
    public boolean addAll(final long index, final ReferenceBigList<? extends K> list) {
        this.ensureIndex(index);
        final long n = list.size64();
        if (n == 0L) {
            return false;
        }
        this.grow(this.size + n);
        BigArrays.copy(this.a, index, this.a, index + n, this.size - index);
        list.getElements(0L, this.a, index, n);
        this.size += n;
        assert this.size <= BigArrays.length(this.a);
        return true;
    }
    
    @Override
    public boolean addAll(final long index, final ReferenceList<? extends K> list) {
        this.ensureIndex(index);
        int n = list.size();
        if (n == 0) {
            return false;
        }
        this.grow(this.size + n);
        BigArrays.copy(this.a, index, this.a, index + n, this.size - index);
        this.size += n;
        assert this.size <= BigArrays.length(this.a);
        int segment = BigArrays.segment(index);
        int displ = BigArrays.displacement(index);
        int pos = 0;
        while (n > 0) {
            final int l = Math.min(this.a[segment].length - displ, n);
            list.getElements(pos, this.a[segment], displ, l);
            if ((displ += l) == 134217728) {
                displ = 0;
                ++segment;
            }
            pos += l;
            n -= l;
        }
        return true;
    }
    
    @Override
    public void clear() {
        BigArrays.fill(this.a, 0L, this.size, (K)null);
        this.size = 0L;
        assert this.size <= BigArrays.length(this.a);
    }
    
    @Override
    public long size64() {
        return this.size;
    }
    
    @Override
    public void size(final long size) {
        if (size > BigArrays.length(this.a)) {
            this.a = BigArrays.forceCapacity(this.a, size, this.size);
        }
        if (size > this.size) {
            BigArrays.fill(this.a, this.size, size, (K)null);
        }
        else {
            BigArrays.fill(this.a, size, this.size, (K)null);
        }
        this.size = size;
    }
    
    @Override
    public boolean isEmpty() {
        return this.size == 0L;
    }
    
    public void trim() {
        this.trim(0L);
    }
    
    public void trim(final long n) {
        final long arrayLength = BigArrays.length(this.a);
        if (n >= arrayLength || this.size == arrayLength) {
            return;
        }
        this.a = BigArrays.trim(this.a, Math.max(n, this.size));
        assert this.size <= BigArrays.length(this.a);
    }
    
    @Override
    public ReferenceBigList<K> subList(final long from, final long to) {
        if (from == 0L && to == this.size64()) {
            return this;
        }
        this.ensureIndex(from);
        this.ensureIndex(to);
        if (from > to) {
            throw new IndexOutOfBoundsException("Start index (" + from + ") is greater than end index (" + to + ")");
        }
        return new SubList(from, to);
    }
    
    @Override
    public void getElements(final long from, final Object[][] a, final long offset, final long length) {
        BigArrays.copy(this.a, from, a, offset, length);
    }
    
    @Override
    public void getElements(final long from, final Object[] a, final int offset, final int length) {
        BigArrays.copyFromBig(this.a, from, a, offset, length);
    }
    
    @Override
    public void removeElements(final long from, final long to) {
        BigArrays.ensureFromTo(this.size, from, to);
        BigArrays.copy(this.a, to, this.a, from, this.size - to);
        this.size -= to - from;
        BigArrays.fill(this.a, this.size, this.size + to - from, (K)null);
    }
    
    @Override
    public void addElements(final long index, final K[][] a, final long offset, final long length) {
        this.ensureIndex(index);
        BigArrays.ensureOffsetLength(a, offset, length);
        this.grow(this.size + length);
        BigArrays.copy(this.a, index, this.a, index + length, this.size - index);
        BigArrays.copy(a, offset, this.a, index, length);
        this.size += length;
    }
    
    @Override
    public void setElements(final long index, final Object[][] a, final long offset, final long length) {
        BigArrays.copy(a, offset, this.a, index, length);
    }
    
    @Override
    public void forEach(final Consumer<? super K> action) {
        for (long i = 0L; i < this.size; ++i) {
            action.accept(BigArrays.get(this.a, i));
        }
    }
    
    @Override
    public ObjectBigListIterator<K> listIterator(final long index) {
        this.ensureIndex(index);
        return new ObjectBigListIterator<K>() {
            long pos = index;
            long last = -1L;
            
            @Override
            public boolean hasNext() {
                return this.pos < ReferenceBigArrayBigList.this.size;
            }
            
            @Override
            public boolean hasPrevious() {
                return this.pos > 0L;
            }
            
            @Override
            public K next() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                final K[][] a = ReferenceBigArrayBigList.this.a;
                final long n = this.pos++;
                this.last = n;
                return BigArrays.get(a, n);
            }
            
            @Override
            public K previous() {
                if (!this.hasPrevious()) {
                    throw new NoSuchElementException();
                }
                final K[][] a = ReferenceBigArrayBigList.this.a;
                final long index = this.pos - 1L;
                this.pos = index;
                this.last = index;
                return BigArrays.get(a, index);
            }
            
            @Override
            public long nextIndex() {
                return this.pos;
            }
            
            @Override
            public long previousIndex() {
                return this.pos - 1L;
            }
            
            @Override
            public void add(final K k) {
                ReferenceBigArrayBigList.this.add(this.pos++, k);
                this.last = -1L;
            }
            
            @Override
            public void set(final K k) {
                if (this.last == -1L) {
                    throw new IllegalStateException();
                }
                ReferenceBigArrayBigList.this.set(this.last, k);
            }
            
            @Override
            public void remove() {
                if (this.last == -1L) {
                    throw new IllegalStateException();
                }
                ReferenceBigArrayBigList.this.remove(this.last);
                if (this.last < this.pos) {
                    --this.pos;
                }
                this.last = -1L;
            }
            
            @Override
            public void forEachRemaining(final Consumer<? super K> action) {
                while (this.pos < ReferenceBigArrayBigList.this.size) {
                    final K[][] a = ReferenceBigArrayBigList.this.a;
                    final long n = this.pos++;
                    this.last = n;
                    action.accept(BigArrays.get(a, n));
                }
            }
            
            @Override
            public long back(long n) {
                if (n < 0L) {
                    throw new IllegalArgumentException("Argument must be nonnegative: " + n);
                }
                final long remaining = ReferenceBigArrayBigList.this.size - this.pos;
                if (n < remaining) {
                    this.pos -= n;
                }
                else {
                    n = remaining;
                    this.pos = 0L;
                }
                this.last = this.pos;
                return n;
            }
            
            @Override
            public long skip(long n) {
                if (n < 0L) {
                    throw new IllegalArgumentException("Argument must be nonnegative: " + n);
                }
                final long remaining = ReferenceBigArrayBigList.this.size - this.pos;
                if (n < remaining) {
                    this.pos += n;
                }
                else {
                    n = remaining;
                    this.pos = ReferenceBigArrayBigList.this.size;
                }
                this.last = this.pos - 1L;
                return n;
            }
        };
    }
    
    @Override
    public ObjectSpliterator<K> spliterator() {
        return new Spliterator();
    }
    
    public ReferenceBigArrayBigList<K> clone() {
        ReferenceBigArrayBigList<K> c;
        if (this.getClass() == ReferenceBigArrayBigList.class) {
            c = new ReferenceBigArrayBigList<K>(this.size);
            c.size = this.size;
        }
        else {
            try {
                c = (ReferenceBigArrayBigList)super.clone();
            }
            catch (final CloneNotSupportedException e) {
                throw new InternalError(e);
            }
            c.a = (K[][])ObjectBigArrays.newBigArray(this.size);
        }
        BigArrays.copy(this.a, 0L, c.a, 0L, this.size);
        return c;
    }
    
    public boolean equals(final ReferenceBigArrayBigList<K> l) {
        if (l == this) {
            return true;
        }
        long s = this.size64();
        if (s != l.size64()) {
            return false;
        }
        final K[][] a1 = this.a;
        final K[][] a2 = l.a;
        if (a1 == a2) {
            return true;
        }
        while (s-- != 0L) {
            if (BigArrays.get(a1, s) != BigArrays.get(a2, s)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (!(o instanceof BigList)) {
            return false;
        }
        if (o instanceof ReferenceBigArrayBigList) {
            return this.equals((ReferenceBigArrayBigList)o);
        }
        if (o instanceof SubList) {
            return ((SubList)o).equals(this);
        }
        return super.equals(o);
    }
    
    private void writeObject(final ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        for (int i = 0; i < this.size; ++i) {
            s.writeObject(BigArrays.get(this.a, i));
        }
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        this.a = (K[][])ObjectBigArrays.newBigArray(this.size);
        for (int i = 0; i < this.size; ++i) {
            BigArrays.set(this.a, i, s.readObject());
        }
    }
    
    static {
        TO_LIST_COLLECTOR = Collector.of(ReferenceBigArrayBigList::new, ReferenceBigArrayBigList::add, ReferenceBigArrayBigList::combine, new Collector.Characteristics[0]);
    }
    
    private class SubList extends ReferenceRandomAccessSubList<K>
    {
        private static final long serialVersionUID = -3185226345314976296L;
        
        protected SubList(final long from, final long to) {
            super(ReferenceBigArrayBigList.this, from, to);
        }
        
        private K[][] getParentArray() {
            return ReferenceBigArrayBigList.this.a;
        }
        
        @Override
        public K get(final long i) {
            this.ensureRestrictedIndex(i);
            return BigArrays.get(ReferenceBigArrayBigList.this.a, i + this.from);
        }
        
        @Override
        public ObjectBigListIterator<K> listIterator(final long index) {
            return new SubListIterator(index);
        }
        
        @Override
        public ObjectSpliterator<K> spliterator() {
            return new SubListSpliterator();
        }
        
        boolean contentsEquals(final K[][] otherA, final long otherAFrom, final long otherATo) {
            if (ReferenceBigArrayBigList.this.a == otherA && this.from == otherAFrom && this.to == otherATo) {
                return true;
            }
            if (otherATo - otherAFrom != this.size64()) {
                return false;
            }
            long pos = this.to;
            long otherPos = otherATo;
            while (--pos >= this.from) {
                if (BigArrays.get(ReferenceBigArrayBigList.this.a, pos) != BigArrays.get(otherA, --otherPos)) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (o == null) {
                return false;
            }
            if (!(o instanceof BigList)) {
                return false;
            }
            if (o instanceof ReferenceBigArrayBigList) {
                final ReferenceBigArrayBigList<K> other = (ReferenceBigArrayBigList<K>)o;
                return this.contentsEquals(other.a, 0L, other.size64());
            }
            if (o instanceof SubList) {
                final SubList other2 = (SubList)o;
                return this.contentsEquals(other2.getParentArray(), other2.from, other2.to);
            }
            return super.equals(o);
        }
        
        private final class SubListIterator extends ObjectBigListIterators.AbstractIndexBasedBigListIterator<K>
        {
            SubListIterator(final long index) {
                super(0L, index);
            }
            
            @Override
            protected final K get(final long i) {
                return BigArrays.get(ReferenceBigArrayBigList.this.a, SubList.this.from + i);
            }
            
            @Override
            protected final void add(final long i, final K k) {
                SubList.this.add(i, k);
            }
            
            @Override
            protected final void set(final long i, final K k) {
                SubList.this.set(i, k);
            }
            
            @Override
            protected final void remove(final long i) {
                SubList.this.remove(i);
            }
            
            @Override
            protected final long getMaxPos() {
                return SubList.this.to - SubList.this.from;
            }
            
            @Override
            public K next() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                final K[][] a = ReferenceBigArrayBigList.this.a;
                final long from = SubList.this.from;
                final long lastReturned = this.pos++;
                this.lastReturned = lastReturned;
                return BigArrays.get(a, from + lastReturned);
            }
            
            @Override
            public K previous() {
                if (!this.hasPrevious()) {
                    throw new NoSuchElementException();
                }
                final K[][] a = ReferenceBigArrayBigList.this.a;
                final long from = SubList.this.from;
                final long n = this.pos - 1L;
                this.pos = n;
                this.lastReturned = n;
                return BigArrays.get(a, from + n);
            }
            
            @Override
            public void forEachRemaining(final Consumer<? super K> action) {
                final long max = SubList.this.to - SubList.this.from;
                while (this.pos < max) {
                    final K[][] a = ReferenceBigArrayBigList.this.a;
                    final long from = SubList.this.from;
                    final long lastReturned = this.pos++;
                    this.lastReturned = lastReturned;
                    action.accept(BigArrays.get(a, from + lastReturned));
                }
            }
        }
        
        private final class SubListSpliterator extends ObjectBigSpliterators.LateBindingSizeIndexBasedSpliterator<K>
        {
            SubListSpliterator() {
                super(SubList.this.from);
            }
            
            private SubListSpliterator(final long pos, final long maxPos) {
                super(pos, maxPos);
            }
            
            @Override
            protected final long getMaxPosFromBackingStore() {
                return SubList.this.to;
            }
            
            @Override
            protected final K get(final long i) {
                return BigArrays.get(ReferenceBigArrayBigList.this.a, i);
            }
            
            @Override
            protected final SubListSpliterator makeForSplit(final long pos, final long maxPos) {
                return new SubListSpliterator(pos, maxPos);
            }
            
            @Override
            protected final long computeSplitPoint() {
                final long defaultSplit = super.computeSplitPoint();
                return BigArrays.nearestSegmentStart(defaultSplit, this.pos + 1L, this.getMaxPos() - 1L);
            }
            
            @Override
            public boolean tryAdvance(final Consumer<? super K> action) {
                if (this.pos >= this.getMaxPos()) {
                    return false;
                }
                action.accept(BigArrays.get(ReferenceBigArrayBigList.this.a, this.pos++));
                return true;
            }
            
            @Override
            public void forEachRemaining(final Consumer<? super K> action) {
                final long max = this.getMaxPos();
                while (this.pos < max) {
                    action.accept(BigArrays.get(ReferenceBigArrayBigList.this.a, this.pos++));
                }
            }
        }
    }
    
    private final class Spliterator implements ObjectSpliterator<K>
    {
        boolean hasSplit;
        long pos;
        long max;
        
        public Spliterator(final ReferenceBigArrayBigList list) {
            this(list, 0L, list.size, false);
        }
        
        private Spliterator(final long pos, final long max, final boolean hasSplit) {
            this.hasSplit = false;
            assert pos <= max : "pos " + pos + " must be <= max " + max;
            this.pos = pos;
            this.max = max;
            this.hasSplit = hasSplit;
        }
        
        private long getWorkingMax() {
            return this.hasSplit ? this.max : ReferenceBigArrayBigList.this.size;
        }
        
        @Override
        public int characteristics() {
            return 16464;
        }
        
        @Override
        public long estimateSize() {
            return this.getWorkingMax() - this.pos;
        }
        
        @Override
        public boolean tryAdvance(final Consumer<? super K> action) {
            if (this.pos >= this.getWorkingMax()) {
                return false;
            }
            action.accept(BigArrays.get(ReferenceBigArrayBigList.this.a, this.pos++));
            return true;
        }
        
        @Override
        public void forEachRemaining(final Consumer<? super K> action) {
            final long max = this.getWorkingMax();
            while (this.pos < max) {
                action.accept(BigArrays.get(ReferenceBigArrayBigList.this.a, this.pos));
                ++this.pos;
            }
        }
        
        @Override
        public long skip(long n) {
            if (n < 0L) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            final long max = this.getWorkingMax();
            if (this.pos >= max) {
                return 0L;
            }
            final long remaining = max - this.pos;
            if (n < remaining) {
                this.pos += n;
                return n;
            }
            n = remaining;
            this.pos = max;
            return n;
        }
        
        @Override
        public ObjectSpliterator<K> trySplit() {
            final long max = this.getWorkingMax();
            final long retLen = max - this.pos >> 1;
            if (retLen <= 1L) {
                return null;
            }
            this.max = max;
            long myNewPos = this.pos + retLen;
            final long retMax;
            myNewPos = (retMax = BigArrays.nearestSegmentStart(myNewPos, this.pos + 1L, max - 1L));
            final long oldPos = this.pos;
            this.pos = myNewPos;
            this.hasSplit = true;
            return new Spliterator(oldPos, retMax, true);
        }
    }
}
