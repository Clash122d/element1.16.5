// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

public final class OpenHashSet<T>
{
    private static final int INT_PHI = -1640531527;
    final float loadFactor;
    int mask;
    int size;
    int maxSize;
    T[] keys;
    
    public OpenHashSet() {
        this(16, 0.75f);
    }
    
    public OpenHashSet(final int capacity) {
        this(capacity, 0.75f);
    }
    
    public OpenHashSet(final int capacity, final float loadFactor) {
        this.loadFactor = loadFactor;
        final int c = Pow2.roundToPowerOfTwo(capacity);
        this.mask = c - 1;
        this.maxSize = (int)(loadFactor * c);
        this.keys = (T[])new Object[c];
    }
    
    public boolean add(final T value) {
        final T[] a = this.keys;
        final int m = this.mask;
        int pos = mix(value.hashCode()) & m;
        T curr = a[pos];
        Label_0076: {
            if (curr != null) {
                if (curr.equals(value)) {
                    return false;
                }
                do {
                    pos = (pos + 1 & m);
                    curr = a[pos];
                    if (curr == null) {
                        break Label_0076;
                    }
                } while (!curr.equals(value));
                return false;
            }
        }
        a[pos] = value;
        if (++this.size >= this.maxSize) {
            this.rehash();
        }
        return true;
    }
    
    public boolean remove(final T value) {
        final T[] a = this.keys;
        final int m = this.mask;
        int pos = mix(value.hashCode()) & m;
        T curr = a[pos];
        if (curr == null) {
            return false;
        }
        if (curr.equals(value)) {
            return this.removeEntry(pos, a, m);
        }
        do {
            pos = (pos + 1 & m);
            curr = a[pos];
            if (curr == null) {
                return false;
            }
        } while (!curr.equals(value));
        return this.removeEntry(pos, a, m);
    }
    
    boolean removeEntry(int pos, final T[] a, final int m) {
        --this.size;
        int last = 0;
    Block_1:
        while (true) {
            last = pos;
            pos = (pos + 1 & m);
            T curr;
            while (true) {
                curr = a[pos];
                if (curr == null) {
                    break Block_1;
                }
                final int slot = mix(curr.hashCode()) & m;
                if (last <= pos) {
                    if (last >= slot) {
                        break;
                    }
                    if (slot > pos) {
                        break;
                    }
                }
                else if (last >= slot && slot > pos) {
                    break;
                }
                pos = (pos + 1 & m);
            }
            a[last] = curr;
        }
        a[last] = null;
        return true;
    }
    
    void rehash() {
        final T[] a = this.keys;
        int i = a.length;
        final int newCap = i << 1;
        final int m = newCap - 1;
        final T[] b = (T[])new Object[newCap];
        int j = this.size;
        while (j-- != 0) {
            while (a[--i] == null) {}
            int pos = mix(a[i].hashCode()) & m;
            if (b[pos] != null) {
                do {
                    pos = (pos + 1 & m);
                } while (b[pos] != null);
            }
            b[pos] = a[i];
        }
        this.mask = m;
        this.maxSize = (int)(newCap * this.loadFactor);
        this.keys = b;
    }
    
    static int mix(final int x) {
        final int h = x * -1640531527;
        return h ^ h >>> 16;
    }
    
    public Object[] keys() {
        return this.keys;
    }
    
    public int size() {
        return this.size;
    }
}
