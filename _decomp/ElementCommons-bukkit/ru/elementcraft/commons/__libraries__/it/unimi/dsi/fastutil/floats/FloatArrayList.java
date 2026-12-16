// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.ListIterator;
import java.util.Spliterator;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import java.io.Serializable;
import java.util.RandomAccess;

public class FloatArrayList extends AbstractFloatList implements RandomAccess, Cloneable, Serializable
{
    private static final long serialVersionUID = -7046029254386353130L;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected transient float[] a;
    protected int size;
    
    private static final float[] copyArraySafe(final float[] a, final int length) {
        if (length == 0) {
            return FloatArrays.EMPTY_ARRAY;
        }
        return Arrays.copyOf(a, length);
    }
    
    private static final float[] copyArrayFromSafe(final FloatArrayList l) {
        return copyArraySafe(l.a, l.size);
    }
    
    protected FloatArrayList(final float[] a, final boolean wrapped) {
        this.a = a;
    }
    
    private void initArrayFromCapacity(final int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Initial capacity (" + capacity + ") is negative");
        }
        if (capacity == 0) {
            this.a = FloatArrays.EMPTY_ARRAY;
        }
        else {
            this.a = new float[capacity];
        }
    }
    
    public FloatArrayList(final int capacity) {
        this.initArrayFromCapacity(capacity);
    }
    
    public FloatArrayList() {
        this.a = FloatArrays.DEFAULT_EMPTY_ARRAY;
    }
    
    public FloatArrayList(final Collection<? extends Float> c) {
        if (c instanceof FloatArrayList) {
            this.a = copyArrayFromSafe((FloatArrayList)c);
            this.size = this.a.length;
        }
        else {
            this.initArrayFromCapacity(c.size());
            if (c instanceof FloatList) {
                ((FloatList)c).getElements(0, this.a, 0, this.size = c.size());
            }
            else {
                this.size = FloatIterators.unwrap(FloatIterators.asFloatIterator(c.iterator()), this.a);
            }
        }
    }
    
    public FloatArrayList(final FloatCollection c) {
        if (c instanceof FloatArrayList) {
            this.a = copyArrayFromSafe((FloatArrayList)c);
            this.size = this.a.length;
        }
        else {
            this.initArrayFromCapacity(c.size());
            if (c instanceof FloatList) {
                ((FloatList)c).getElements(0, this.a, 0, this.size = c.size());
            }
            else {
                this.size = FloatIterators.unwrap(c.iterator(), this.a);
            }
        }
    }
    
    public FloatArrayList(final FloatList l) {
        if (l instanceof FloatArrayList) {
            this.a = copyArrayFromSafe((FloatArrayList)l);
            this.size = this.a.length;
        }
        else {
            this.initArrayFromCapacity(l.size());
            l.getElements(0, this.a, 0, this.size = l.size());
        }
    }
    
    public FloatArrayList(final float[] a) {
        this(a, 0, a.length);
    }
    
    public FloatArrayList(final float[] a, final int offset, final int length) {
        this(length);
        System.arraycopy(a, offset, this.a, 0, length);
        this.size = length;
    }
    
    public FloatArrayList(final Iterator<? extends Float> i) {
        this();
        while (i.hasNext()) {
            this.add((float)i.next());
        }
    }
    
    public FloatArrayList(final FloatIterator i) {
        this();
        while (i.hasNext()) {
            this.add(i.nextFloat());
        }
    }
    
    public float[] elements() {
        return this.a;
    }
    
    public static FloatArrayList wrap(final float[] a, final int length) {
        if (length > a.length) {
            throw new IllegalArgumentException("The specified length (" + length + ") is greater than the array size (" + a.length + ")");
        }
        final FloatArrayList l = new FloatArrayList(a, true);
        l.size = length;
        return l;
    }
    
    public static FloatArrayList wrap(final float[] a) {
        return wrap(a, a.length);
    }
    
    public static FloatArrayList of() {
        return new FloatArrayList();
    }
    
    public static FloatArrayList of(final float... init) {
        return wrap(init);
    }
    
    public void ensureCapacity(final int capacity) {
        if (capacity <= this.a.length || (this.a == FloatArrays.DEFAULT_EMPTY_ARRAY && capacity <= 10)) {
            return;
        }
        this.a = FloatArrays.ensureCapacity(this.a, capacity, this.size);
        assert this.size <= this.a.length;
    }
    
    private void grow(int capacity) {
        if (capacity <= this.a.length) {
            return;
        }
        if (this.a != FloatArrays.DEFAULT_EMPTY_ARRAY) {
            capacity = (int)Math.max(Math.min(this.a.length + (long)(this.a.length >> 1), 2147483639L), capacity);
        }
        else if (capacity < 10) {
            capacity = 10;
        }
        this.a = FloatArrays.forceCapacity(this.a, capacity, this.size);
        assert this.size <= this.a.length;
    }
    
    @Override
    public void add(final int index, final float k) {
        this.ensureIndex(index);
        this.grow(this.size + 1);
        if (index != this.size) {
            System.arraycopy(this.a, index, this.a, index + 1, this.size - index);
        }
        this.a[index] = k;
        ++this.size;
        assert this.size <= this.a.length;
    }
    
    @Override
    public boolean add(final float k) {
        this.grow(this.size + 1);
        this.a[this.size++] = k;
        assert this.size <= this.a.length;
        return true;
    }
    
    @Override
    public float getFloat(final int index) {
        if (index >= this.size) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is greater than or equal to list size (" + this.size + ")");
        }
        return this.a[index];
    }
    
    @Override
    public int indexOf(final float k) {
        for (int i = 0; i < this.size; ++i) {
            if (Float.floatToIntBits(k) == Float.floatToIntBits(this.a[i])) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public int lastIndexOf(final float k) {
        int i = this.size;
        while (i-- != 0) {
            if (Float.floatToIntBits(k) == Float.floatToIntBits(this.a[i])) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public float removeFloat(final int index) {
        if (index >= this.size) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is greater than or equal to list size (" + this.size + ")");
        }
        final float old = this.a[index];
        --this.size;
        if (index != this.size) {
            System.arraycopy(this.a, index + 1, this.a, index, this.size - index);
        }
        assert this.size <= this.a.length;
        return old;
    }
    
    @Override
    public boolean rem(final float k) {
        final int index = this.indexOf(k);
        if (index == -1) {
            return false;
        }
        this.removeFloat(index);
        assert this.size <= this.a.length;
        return true;
    }
    
    @Override
    public float set(final int index, final float k) {
        if (index >= this.size) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is greater than or equal to list size (" + this.size + ")");
        }
        final float old = this.a[index];
        this.a[index] = k;
        return old;
    }
    
    @Override
    public void clear() {
        this.size = 0;
        assert this.size <= this.a.length;
    }
    
    @Override
    public int size() {
        return this.size;
    }
    
    @Override
    public void size(final int size) {
        if (size > this.a.length) {
            this.a = FloatArrays.forceCapacity(this.a, size, this.size);
        }
        if (size > this.size) {
            Arrays.fill(this.a, this.size, size, 0.0f);
        }
        this.size = size;
    }
    
    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }
    
    public void trim() {
        this.trim(0);
    }
    
    public void trim(final int n) {
        if (n >= this.a.length || this.size == this.a.length) {
            return;
        }
        final float[] t = new float[Math.max(n, this.size)];
        System.arraycopy(this.a, 0, t, 0, this.size);
        this.a = t;
        assert this.size <= this.a.length;
    }
    
    @Override
    public FloatList subList(final int from, final int to) {
        if (from == 0 && to == this.size()) {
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
    public void getElements(final int from, final float[] a, final int offset, final int length) {
        FloatArrays.ensureOffsetLength(a, offset, length);
        System.arraycopy(this.a, from, a, offset, length);
    }
    
    @Override
    public void removeElements(final int from, final int to) {
        ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Arrays.ensureFromTo(this.size, from, to);
        System.arraycopy(this.a, to, this.a, from, this.size - to);
        this.size -= to - from;
    }
    
    @Override
    public void addElements(final int index, final float[] a, final int offset, final int length) {
        this.ensureIndex(index);
        FloatArrays.ensureOffsetLength(a, offset, length);
        this.grow(this.size + length);
        System.arraycopy(this.a, index, this.a, index + length, this.size - index);
        System.arraycopy(a, offset, this.a, index, length);
        this.size += length;
    }
    
    @Override
    public void setElements(final int index, final float[] a, final int offset, final int length) {
        this.ensureIndex(index);
        FloatArrays.ensureOffsetLength(a, offset, length);
        if (index + length > this.size) {
            throw new IndexOutOfBoundsException("End index (" + (index + length) + ") is greater than list size (" + this.size + ")");
        }
        System.arraycopy(a, offset, this.a, index, length);
    }
    
    @Override
    public void forEach(final FloatConsumer action) {
        for (int i = 0; i < this.size; ++i) {
            action.accept(this.a[i]);
        }
    }
    
    @Override
    public boolean addAll(int index, final FloatCollection c) {
        if (c instanceof FloatList) {
            return this.addAll(index, (FloatList)c);
        }
        this.ensureIndex(index);
        int n = c.size();
        if (n == 0) {
            return false;
        }
        this.grow(this.size + n);
        System.arraycopy(this.a, index, this.a, index + n, this.size - index);
        final FloatIterator i = c.iterator();
        this.size += n;
        while (n-- != 0) {
            this.a[index++] = i.nextFloat();
        }
        assert this.size <= this.a.length;
        return true;
    }
    
    @Override
    public boolean addAll(final int index, final FloatList l) {
        this.ensureIndex(index);
        final int n = l.size();
        if (n == 0) {
            return false;
        }
        this.grow(this.size + n);
        System.arraycopy(this.a, index, this.a, index + n, this.size - index);
        l.getElements(0, this.a, index, n);
        this.size += n;
        assert this.size <= this.a.length;
        return true;
    }
    
    @Override
    public boolean removeAll(final FloatCollection c) {
        final float[] a = this.a;
        int j = 0;
        for (int i = 0; i < this.size; ++i) {
            if (!c.contains(a[i])) {
                a[j++] = a[i];
            }
        }
        final boolean modified = this.size != j;
        this.size = j;
        return modified;
    }
    
    @Override
    public float[] toArray(float[] a) {
        if (a == null || a.length < this.size) {
            a = Arrays.copyOf(a, this.size);
        }
        System.arraycopy(this.a, 0, a, 0, this.size);
        return a;
    }
    
    @Override
    public FloatListIterator listIterator(final int index) {
        this.ensureIndex(index);
        return new FloatListIterator() {
            int pos = index;
            int last = -1;
            
            @Override
            public boolean hasNext() {
                return this.pos < FloatArrayList.this.size;
            }
            
            @Override
            public boolean hasPrevious() {
                return this.pos > 0;
            }
            
            @Override
            public float nextFloat() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                final float[] a = FloatArrayList.this.a;
                final int last = this.pos++;
                this.last = last;
                return a[last];
            }
            
            @Override
            public float previousFloat() {
                if (!this.hasPrevious()) {
                    throw new NoSuchElementException();
                }
                final float[] a = FloatArrayList.this.a;
                final int n = this.pos - 1;
                this.pos = n;
                this.last = n;
                return a[n];
            }
            
            @Override
            public int nextIndex() {
                return this.pos;
            }
            
            @Override
            public int previousIndex() {
                return this.pos - 1;
            }
            
            @Override
            public void add(final float k) {
                FloatArrayList.this.add(this.pos++, k);
                this.last = -1;
            }
            
            @Override
            public void set(final float k) {
                if (this.last == -1) {
                    throw new IllegalStateException();
                }
                FloatArrayList.this.set(this.last, k);
            }
            
            @Override
            public void remove() {
                if (this.last == -1) {
                    throw new IllegalStateException();
                }
                FloatArrayList.this.removeFloat(this.last);
                if (this.last < this.pos) {
                    --this.pos;
                }
                this.last = -1;
            }
            
            @Override
            public void forEachRemaining(final FloatConsumer action) {
                while (this.pos < FloatArrayList.this.size) {
                    final float[] a = FloatArrayList.this.a;
                    final int last = this.pos++;
                    this.last = last;
                    action.accept(a[last]);
                }
            }
            
            @Override
            public int back(int n) {
                if (n < 0) {
                    throw new IllegalArgumentException("Argument must be nonnegative: " + n);
                }
                final int remaining = FloatArrayList.this.size - this.pos;
                if (n < remaining) {
                    this.pos -= n;
                }
                else {
                    n = remaining;
                    this.pos = 0;
                }
                this.last = this.pos;
                return n;
            }
            
            @Override
            public int skip(int n) {
                if (n < 0) {
                    throw new IllegalArgumentException("Argument must be nonnegative: " + n);
                }
                final int remaining = FloatArrayList.this.size - this.pos;
                if (n < remaining) {
                    this.pos += n;
                }
                else {
                    n = remaining;
                    this.pos = FloatArrayList.this.size;
                }
                this.last = this.pos - 1;
                return n;
            }
        };
    }
    
    @Override
    public FloatSpliterator spliterator() {
        return new Spliterator();
    }
    
    @Override
    public void sort(final FloatComparator comp) {
        if (comp == null) {
            FloatArrays.stableSort(this.a, 0, this.size);
        }
        else {
            FloatArrays.stableSort(this.a, 0, this.size, comp);
        }
    }
    
    @Override
    public void unstableSort(final FloatComparator comp) {
        if (comp == null) {
            FloatArrays.unstableSort(this.a, 0, this.size);
        }
        else {
            FloatArrays.unstableSort(this.a, 0, this.size, comp);
        }
    }
    
    public FloatArrayList clone() {
        FloatArrayList cloned = null;
        if (this.getClass() == FloatArrayList.class) {
            cloned = new FloatArrayList(copyArraySafe(this.a, this.size), false);
            cloned.size = this.size;
        }
        else {
            try {
                cloned = (FloatArrayList)super.clone();
            }
            catch (final CloneNotSupportedException err) {
                throw new InternalError(err);
            }
            cloned.a = copyArraySafe(this.a, this.size);
        }
        return cloned;
    }
    
    public boolean equals(final FloatArrayList l) {
        if (l == this) {
            return true;
        }
        int s = this.size();
        if (s != l.size()) {
            return false;
        }
        final float[] a1 = this.a;
        final float[] a2 = l.a;
        if (a1 == a2 && s == l.size()) {
            return true;
        }
        while (s-- != 0) {
            if (a1[s] != a2[s]) {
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
        if (!(o instanceof List)) {
            return false;
        }
        if (o instanceof FloatArrayList) {
            return this.equals((FloatArrayList)o);
        }
        if (o instanceof SubList) {
            return ((SubList)o).equals(this);
        }
        return super.equals(o);
    }
    
    public int compareTo(final FloatArrayList l) {
        final int s1 = this.size();
        final int s2 = l.size();
        final float[] a1 = this.a;
        final float[] a2 = l.a;
        if (a1 == a2 && s1 == s2) {
            return 0;
        }
        int i;
        for (i = 0; i < s1 && i < s2; ++i) {
            final float e1 = a1[i];
            final float e2 = a2[i];
            final int r;
            if ((r = Float.compare(e1, e2)) != 0) {
                return r;
            }
        }
        return (i < s2) ? -1 : ((i < s1) ? 1 : 0);
    }
    
    @Override
    public int compareTo(final List<? extends Float> l) {
        if (l instanceof FloatArrayList) {
            return this.compareTo((FloatArrayList)l);
        }
        if (l instanceof SubList) {
            return -((SubList)l).compareTo(this);
        }
        return super.compareTo(l);
    }
    
    private void writeObject(final ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        for (int i = 0; i < this.size; ++i) {
            s.writeFloat(this.a[i]);
        }
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        this.a = new float[this.size];
        for (int i = 0; i < this.size; ++i) {
            this.a[i] = s.readFloat();
        }
    }
    
    private class SubList extends FloatRandomAccessSubList
    {
        private static final long serialVersionUID = -3185226345314976296L;
        
        protected SubList(final int from, final int to) {
            super(FloatArrayList.this, from, to);
        }
        
        private float[] getParentArray() {
            return FloatArrayList.this.a;
        }
        
        @Override
        public float getFloat(final int i) {
            this.ensureRestrictedIndex(i);
            return FloatArrayList.this.a[i + this.from];
        }
        
        @Override
        public FloatListIterator listIterator(final int index) {
            return new SubListIterator(index);
        }
        
        @Override
        public FloatSpliterator spliterator() {
            return new SubListSpliterator();
        }
        
        boolean contentsEquals(final float[] otherA, final int otherAFrom, final int otherATo) {
            if (FloatArrayList.this.a == otherA && this.from == otherAFrom && this.to == otherATo) {
                return true;
            }
            if (otherATo - otherAFrom != this.size()) {
                return false;
            }
            int pos = this.from;
            int otherPos = otherAFrom;
            while (pos < this.to) {
                if (FloatArrayList.this.a[pos++] != otherA[otherPos++]) {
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
            if (!(o instanceof List)) {
                return false;
            }
            if (o instanceof FloatArrayList) {
                final FloatArrayList other = (FloatArrayList)o;
                return this.contentsEquals(other.a, 0, other.size());
            }
            if (o instanceof SubList) {
                final SubList other2 = (SubList)o;
                return this.contentsEquals(other2.getParentArray(), other2.from, other2.to);
            }
            return super.equals(o);
        }
        
        int contentsCompareTo(final float[] otherA, final int otherAFrom, final int otherATo) {
            if (FloatArrayList.this.a == otherA && this.from == otherAFrom && this.to == otherATo) {
                return 0;
            }
            int i = this.from;
            for (int j = otherAFrom; i < this.to && i < otherATo; ++i, ++j) {
                final float e1 = FloatArrayList.this.a[i];
                final float e2 = otherA[j];
                final int r;
                if ((r = Float.compare(e1, e2)) != 0) {
                    return r;
                }
            }
            return (i < otherATo) ? -1 : ((i < this.to) ? 1 : 0);
        }
        
        @Override
        public int compareTo(final List<? extends Float> l) {
            if (l instanceof FloatArrayList) {
                final FloatArrayList other = (FloatArrayList)l;
                return this.contentsCompareTo(other.a, 0, other.size());
            }
            if (l instanceof SubList) {
                final SubList other2 = (SubList)l;
                return this.contentsCompareTo(other2.getParentArray(), other2.from, other2.to);
            }
            return super.compareTo(l);
        }
        
        private final class SubListIterator extends FloatIterators.AbstractIndexBasedListIterator
        {
            SubListIterator(final int index) {
                super(0, index);
            }
            
            @Override
            protected final float get(final int i) {
                return FloatArrayList.this.a[SubList.this.from + i];
            }
            
            @Override
            protected final void add(final int i, final float k) {
                SubList.this.add(i, k);
            }
            
            @Override
            protected final void set(final int i, final float k) {
                SubList.this.set(i, k);
            }
            
            @Override
            protected final void remove(final int i) {
                SubList.this.removeFloat(i);
            }
            
            @Override
            protected final int getMaxPos() {
                return SubList.this.to - SubList.this.from;
            }
            
            @Override
            public float nextFloat() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                final float[] a = FloatArrayList.this.a;
                final int from = SubList.this.from;
                final int lastReturned = this.pos++;
                this.lastReturned = lastReturned;
                return a[from + lastReturned];
            }
            
            @Override
            public float previousFloat() {
                if (!this.hasPrevious()) {
                    throw new NoSuchElementException();
                }
                final float[] a = FloatArrayList.this.a;
                final int from = SubList.this.from;
                final int n = this.pos - 1;
                this.pos = n;
                this.lastReturned = n;
                return a[from + n];
            }
            
            @Override
            public void forEachRemaining(final FloatConsumer action) {
                final int max = SubList.this.to - SubList.this.from;
                while (this.pos < max) {
                    final float[] a = FloatArrayList.this.a;
                    final int from = SubList.this.from;
                    final int lastReturned = this.pos++;
                    this.lastReturned = lastReturned;
                    action.accept(a[from + lastReturned]);
                }
            }
        }
        
        private final class SubListSpliterator extends FloatSpliterators.LateBindingSizeIndexBasedSpliterator
        {
            SubListSpliterator() {
                super(SubList.this.from);
            }
            
            private SubListSpliterator(final int pos, final int maxPos) {
                super(pos, maxPos);
            }
            
            @Override
            protected final int getMaxPosFromBackingStore() {
                return SubList.this.to;
            }
            
            @Override
            protected final float get(final int i) {
                return FloatArrayList.this.a[i];
            }
            
            @Override
            protected final SubListSpliterator makeForSplit(final int pos, final int maxPos) {
                return new SubListSpliterator(pos, maxPos);
            }
            
            @Override
            public boolean tryAdvance(final FloatConsumer action) {
                if (this.pos >= this.getMaxPos()) {
                    return false;
                }
                action.accept(FloatArrayList.this.a[this.pos++]);
                return true;
            }
            
            @Override
            public void forEachRemaining(final FloatConsumer action) {
                final int max = this.getMaxPos();
                while (this.pos < max) {
                    action.accept(FloatArrayList.this.a[this.pos++]);
                }
            }
        }
    }
    
    private final class Spliterator implements FloatSpliterator
    {
        boolean hasSplit;
        int pos;
        int max;
        
        public Spliterator(final FloatArrayList list) {
            this(list, 0, list.size, false);
        }
        
        private Spliterator(final int pos, final int max, final boolean hasSplit) {
            this.hasSplit = false;
            assert pos <= max : "pos " + pos + " must be <= max " + max;
            this.pos = pos;
            this.max = max;
            this.hasSplit = hasSplit;
        }
        
        private int getWorkingMax() {
            return this.hasSplit ? this.max : FloatArrayList.this.size;
        }
        
        @Override
        public int characteristics() {
            return 16720;
        }
        
        @Override
        public long estimateSize() {
            return this.getWorkingMax() - this.pos;
        }
        
        @Override
        public boolean tryAdvance(final FloatConsumer action) {
            if (this.pos >= this.getWorkingMax()) {
                return false;
            }
            action.accept(FloatArrayList.this.a[this.pos++]);
            return true;
        }
        
        @Override
        public void forEachRemaining(final FloatConsumer action) {
            final int max = this.getWorkingMax();
            while (this.pos < max) {
                action.accept(FloatArrayList.this.a[this.pos]);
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
        public FloatSpliterator trySplit() {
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
