// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

abstract class StrongInternPool<E> implements Cloneable, Serializable
{
    private static final Object NULL;
    private static final long serialVersionUID = 10929568968762L;
    private static final int DEFAULT_CAPACITY = 8;
    private static final int MAXIMUM_CAPACITY = 1073741824;
    private static final float DEFAULT_LOAD_FACTOR = 0.67f;
    private final Class<E> elementType;
    private transient Object[] table;
    private transient int size;
    private transient int threshold;
    private final float loadFactor;
    private transient int modCount;
    private transient Index index;
    
    StrongInternPool(final Class<E> elementType, int initialCapacity, final float loadFactor) {
        if (elementType == null) {
            throw new IllegalArgumentException("Element type must be set");
        }
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Can not have a negative size table!");
        }
        if (initialCapacity > 1073741824) {
            initialCapacity = 1073741824;
        }
        if (loadFactor <= 0.0f || loadFactor > 1.0f) {
            throw new IllegalArgumentException("Load factor must be greater than 0 and less than or equal to 1");
        }
        this.elementType = elementType;
        this.init(initialCapacity, this.loadFactor = loadFactor);
    }
    
    private void init(final int initialCapacity, final float loadFactor) {
        int c;
        for (c = 1; c < initialCapacity; c <<= 1) {}
        this.threshold = (int)(c * loadFactor);
        if (initialCapacity > this.threshold && c < 1073741824) {
            c <<= 1;
            this.threshold = (int)(c * loadFactor);
        }
        this.table = new Object[c];
    }
    
    StrongInternPool(final Class<E> elementType, final int initialCapacity) {
        this(elementType, initialCapacity, 0.67f);
    }
    
    StrongInternPool(final Class<E> elementType) {
        this(elementType, 8);
    }
    
    boolean mayContain(final Object o) {
        return o == null || o.getClass() == this.elementType;
    }
    
    boolean eq(final Object o1, final Object o2) {
        if (o1 == StrongInternPool.NULL || o2 == StrongInternPool.NULL) {
            return o1 == o2;
        }
        return this.equality(o1, o2);
    }
    
    int hash(final Object o) {
        if (o == StrongInternPool.NULL) {
            return 0;
        }
        return this.hashCode(o);
    }
    
    abstract boolean equality(final E p0, final E p1);
    
    abstract int hashCode(final E p0);
    
    private static <K> K maskNull(final K key) {
        return (K)((key == null) ? StrongInternPool.NULL : key);
    }
    
    private static <K> K unmaskNull(final K key) {
        return (key == StrongInternPool.NULL) ? null : key;
    }
    
    private int nextIndex(int index, final int length) {
        index = ((index >= length - 1) ? 0 : (index + 1));
        return index;
    }
    
    private static int index(final int hashCode, final int length) {
        return hashCode & length - 1;
    }
    
    public int size() {
        return this.size;
    }
    
    public boolean isEmpty() {
        return this.size == 0;
    }
    
    public boolean contains(Object entry) {
        if (!this.mayContain(entry)) {
            return false;
        }
        entry = maskNull(entry);
        final int hash = this.hash(entry);
        final int length = this.table.length;
        final int start;
        int index = start = index(hash, length);
        while (true) {
            final Object e = this.table[index];
            if (e == null) {
                return false;
            }
            if (this.eq(entry, e)) {
                return true;
            }
            index = this.nextIndex(index, length);
            if (index == start) {
                return false;
            }
        }
    }
    
    private int offset(Object entry) {
        entry = maskNull(entry);
        final int hash = this.hash(entry);
        final int length = this.table.length;
        final int start;
        int index = start = index(hash, length);
        while (true) {
            final Object e = this.table[index];
            if (e == null) {
                return -1;
            }
            if (this.eq(entry, e)) {
                return index;
            }
            index = this.nextIndex(index, length);
            if (index == start) {
                return -1;
            }
        }
    }
    
    public E intern(E entry) {
        entry = maskNull(entry);
        final Object[] table = this.table;
        final int hash = this.hash(entry);
        final int length = table.length;
        final int start;
        int index = start = index(hash, length);
        while (true) {
            final Object e = table[index];
            if (e == null) {
                ++this.modCount;
                table[index] = entry;
                if (++this.size >= this.threshold) {
                    this.resize(length);
                }
                return unmaskNull(entry);
            }
            if (this.eq(entry, e)) {
                return unmaskNull(e);
            }
            index = this.nextIndex(index, length);
            if (index == start) {
                throw new IllegalStateException("Table is full!");
            }
        }
    }
    
    private void resize(final int from) {
        final int newLength = from << 1;
        if (newLength > 1073741824 || newLength <= from) {
            return;
        }
        final Object[] newTable = new Object[newLength];
        final Object[] table;
        final Object[] old = table = this.table;
        for (final Object e : table) {
            if (e != null) {
                int index;
                for (index = index(this.hash(e), newLength); newTable[index] != null; index = this.nextIndex(index, newLength)) {}
                newTable[index] = e;
            }
        }
        this.threshold = (int)(this.loadFactor * newLength);
        this.table = newTable;
    }
    
    public boolean remove(Object o) {
        if (!this.mayContain(o)) {
            return false;
        }
        o = maskNull(o);
        final Object[] table = this.table;
        final int length = table.length;
        final int hash = this.hash(o);
        int index;
        final int start = index = index(hash, length);
        while (true) {
            final Object e = table[index];
            if (e == null) {
                return false;
            }
            if (this.eq(e, o)) {
                table[index] = null;
                this.relocate(index);
                ++this.modCount;
                --this.size;
                return true;
            }
            index = this.nextIndex(index, length);
            if (index == start) {
                return false;
            }
        }
    }
    
    private void relocate(int start) {
        final Object[] table = this.table;
        final int length = table.length;
        int current = this.nextIndex(start, length);
        while (true) {
            final Object e = table[current];
            if (e == null) {
                break;
            }
            final int prefer = index(this.hash(e), length);
            if ((current < prefer && (prefer <= start || start <= current)) || (prefer <= start && start <= current)) {
                table[start] = e;
                table[current] = null;
                start = current;
            }
            current = this.nextIndex(current, length);
        }
    }
    
    public void clear() {
        ++this.modCount;
        final Object[] table = this.table;
        for (int i = 0; i < table.length; ++i) {
            table[i] = null;
        }
        this.size = 0;
    }
    
    public StrongInternPool<E> clone() {
        try {
            final StrongInternPool<E> clone = (StrongInternPool<E>)super.clone();
            clone.table = this.table.clone();
            return clone;
        }
        catch (final CloneNotSupportedException e) {
            throw new IllegalStateException(e);
        }
    }
    
    public Object[] toInternalArray() {
        return this.table;
    }
    
    public void printDebugStats() {
        int optimal = 0;
        int total = 0;
        int totalSkew = 0;
        int maxSkew = 0;
        for (int i = 0; i < this.table.length; ++i) {
            final Object e = this.table[i];
            if (e != null) {
                ++total;
                final int target = index(this.hash(e), this.table.length);
                if (i == target) {
                    ++optimal;
                }
                else {
                    final int skew = Math.abs(i - target);
                    if (skew > maxSkew) {
                        maxSkew = skew;
                    }
                    totalSkew += skew;
                }
            }
        }
        System.out.println(" Size:            " + this.size);
        System.out.println(" Real Size:       " + total);
        System.out.println(" Optimal:         " + optimal + " (" + optimal * 100.0f / total + "%)");
        System.out.println(" Average Distnce: " + totalSkew / (float)(total - optimal));
        System.out.println(" Max Distance:    " + maxSkew);
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        final int size = s.readInt();
        this.init(size, this.loadFactor);
        for (int i = 0; i < size; ++i) {
            this.putForCreate(s.readObject());
        }
        this.size = size;
    }
    
    private void putForCreate(E entry) {
        entry = maskNull(entry);
        final Object[] table = this.table;
        final int hash = this.hash(entry);
        final int length = table.length;
        int index = index(hash, length);
        for (Object e = table[index]; e != null; e = table[index]) {
            index = this.nextIndex(index, length);
        }
        table[index] = entry;
    }
    
    private void writeObject(final ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        s.writeInt(this.size);
        for (final Object e : this.table) {
            if (e != null) {
                s.writeObject(unmaskNull(e));
            }
        }
    }
    
    public Iterator<E> iterator() {
        return new IdentityHashSetIterator();
    }
    
    public Index index() {
        if (this.index == null || this.index.modCount != this.modCount) {
            this.index = new Index();
        }
        return this.index;
    }
    
    @Override
    public String toString() {
        final Iterator<E> i = this.iterator();
        if (!i.hasNext()) {
            return "[]";
        }
        final StringBuilder sb = new StringBuilder();
        sb.append('[');
        while (true) {
            final E e = i.next();
            sb.append(e);
            if (!i.hasNext()) {
                break;
            }
            sb.append(", ");
        }
        return sb.append(']').toString();
    }
    
    static StrongInternPool<byte[]> forByteArrays() {
        return new ByteArrayInternPool();
    }
    
    static StrongInternPool<String> forStrings() {
        return new StringInternPool();
    }
    
    static StrongInternPool<Type> forTypes() {
        return new TypeInternPool();
    }
    
    static StrongInternPool<Type[]> forTypeArrays() {
        return new TypeArrayInternPool();
    }
    
    static StrongInternPool<MethodInternal> forMethods() {
        return new MethodInternPool();
    }
    
    static StrongInternPool<FieldInternal> forFields() {
        return new FieldInternPool();
    }
    
    static StrongInternPool<RecordComponentInternal> forRecordComponents() {
        return new RecordComponentInternPool();
    }
    
    static {
        NULL = new Object();
    }
    
    public class Index
    {
        private int[] offsets;
        private int modCount;
        
        Index() {
            this.offsets = new int[StrongInternPool.this.table.length];
            int i = 0;
            int c = 1;
            while (i < this.offsets.length) {
                if (StrongInternPool.this.table[i] != null) {
                    this.offsets[i] = c++;
                }
                ++i;
            }
            this.modCount = StrongInternPool.this.modCount;
        }
        
        public int positionOf(final E e) {
            final int offset = StrongInternPool.this.offset(e);
            return (offset < 0) ? -1 : this.offsets[offset];
        }
    }
    
    private class IdentityHashSetIterator implements Iterator<E>
    {
        private int next;
        private int expectedCount;
        private int current;
        private boolean hasNext;
        Object[] table;
        
        private IdentityHashSetIterator() {
            this.next = 0;
            this.expectedCount = StrongInternPool.this.modCount;
            this.current = -1;
            this.table = StrongInternPool.this.table;
        }
        
        @Override
        public boolean hasNext() {
            if (this.hasNext) {
                return true;
            }
            final Object[] table = this.table;
            for (int i = this.next; i < table.length; ++i) {
                if (table[i] != null) {
                    this.next = i;
                    return this.hasNext = true;
                }
            }
            this.next = table.length;
            return false;
        }
        
        @Override
        public E next() {
            if (StrongInternPool.this.modCount != this.expectedCount) {
                throw new ConcurrentModificationException();
            }
            if (!this.hasNext && !this.hasNext()) {
                throw new NoSuchElementException();
            }
            this.current = this.next++;
            this.hasNext = false;
            return (E)unmaskNull(this.table[this.current]);
        }
        
        @Override
        public void remove() {
            if (StrongInternPool.this.modCount != this.expectedCount) {
                throw new ConcurrentModificationException();
            }
            final int current = this.current;
            int delete;
            if ((delete = current) == -1) {
                throw new IllegalStateException();
            }
            this.current = -1;
            this.next = delete;
            final Object[] table = this.table;
            if (table != StrongInternPool.this.table) {
                StrongInternPool.this.remove(table[delete]);
                table[delete] = null;
                this.expectedCount = StrongInternPool.this.modCount;
                return;
            }
            final int length = table.length;
            int i = delete;
            table[delete] = null;
            StrongInternPool.this.size--;
            while (true) {
                i = StrongInternPool.this.nextIndex(i, length);
                final Object e = table[i];
                if (e == null) {
                    break;
                }
                final int prefer = index(StrongInternPool.this.hash(e), length);
                if ((i >= prefer || (prefer > delete && delete > i)) && (prefer > delete || delete > i)) {
                    continue;
                }
                if (i < current && current <= delete && table == StrongInternPool.this.table) {
                    final int remaining = length - current;
                    final Object[] newTable = new Object[remaining];
                    System.arraycopy(table, current, newTable, 0, remaining);
                    this.table = newTable;
                    this.next = 0;
                }
                table[delete] = e;
                table[i] = null;
                delete = i;
            }
        }
    }
    
    private static final class ByteArrayInternPool extends StrongInternPool<byte[]>
    {
        ByteArrayInternPool() {
            super(byte[].class);
        }
        
        @Override
        boolean equality(final byte[] o1, final byte[] o2) {
            return Arrays.equals(o1, o2);
        }
        
        @Override
        int hashCode(final byte[] o) {
            return Arrays.hashCode(o);
        }
    }
    
    private static final class StringInternPool extends StrongInternPool<String>
    {
        public StringInternPool() {
            super(String.class);
        }
        
        @Override
        boolean equality(final String o1, final String o2) {
            return o1 != null && o1.equals(o2);
        }
        
        @Override
        int hashCode(final String o) {
            return o.hashCode();
        }
    }
    
    private static final class TypeInternPool extends StrongInternPool<Type>
    {
        public TypeInternPool() {
            super(Type.class);
        }
        
        @Override
        boolean equality(final Type o1, final Type o2) {
            return o1 != null && o1.internEquals(o2);
        }
        
        @Override
        int hashCode(final Type o) {
            return o.internHashCode();
        }
    }
    
    private static final class TypeArrayInternPool extends StrongInternPool<Type[]>
    {
        public TypeArrayInternPool() {
            super(Type[].class);
        }
        
        @Override
        boolean equality(final Type[] o1, final Type[] o2) {
            return TypeInterning.arrayEquals(o1, o2);
        }
        
        @Override
        int hashCode(final Type[] o) {
            return TypeInterning.arrayHashCode(o);
        }
    }
    
    private static final class MethodInternPool extends StrongInternPool<MethodInternal>
    {
        public MethodInternPool() {
            super(MethodInternal.class);
        }
        
        @Override
        boolean equality(final MethodInternal o1, final MethodInternal o2) {
            return o1 != null && o1.internEquals(o2);
        }
        
        @Override
        int hashCode(final MethodInternal o) {
            return o.internHashCode();
        }
    }
    
    private static final class FieldInternPool extends StrongInternPool<FieldInternal>
    {
        public FieldInternPool() {
            super(FieldInternal.class);
        }
        
        @Override
        boolean equality(final FieldInternal o1, final FieldInternal o2) {
            return o1 != null && o1.internEquals(o2);
        }
        
        @Override
        int hashCode(final FieldInternal o) {
            return o.internHashCode();
        }
    }
    
    private static final class RecordComponentInternPool extends StrongInternPool<RecordComponentInternal>
    {
        public RecordComponentInternPool() {
            super(RecordComponentInternal.class);
        }
        
        @Override
        boolean equality(final RecordComponentInternal o1, final RecordComponentInternal o2) {
            return o1 != null && o1.internEquals(o2);
        }
        
        @Override
        int hashCode(final RecordComponentInternal o) {
            return o.internHashCode();
        }
    }
}
