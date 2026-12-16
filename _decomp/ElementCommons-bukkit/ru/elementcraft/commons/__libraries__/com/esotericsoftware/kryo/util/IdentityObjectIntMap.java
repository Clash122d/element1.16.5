// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

public class IdentityObjectIntMap<K> extends ObjectIntMap<K>
{
    public IdentityObjectIntMap() {
    }
    
    public IdentityObjectIntMap(final int initialCapacity) {
        super(initialCapacity);
    }
    
    public IdentityObjectIntMap(final int initialCapacity, final float loadFactor) {
        super(initialCapacity, loadFactor);
    }
    
    public IdentityObjectIntMap(final IdentityObjectIntMap<K> map) {
        super(map);
    }
    
    @Override
    protected int place(final K item) {
        return System.identityHashCode(item) & this.mask;
    }
    
    @Override
    public int get(final K key, final int defaultValue) {
        int i = this.place(key);
        while (true) {
            final K other = this.keyTable[i];
            if (other == null) {
                return defaultValue;
            }
            if (other == key) {
                return this.valueTable[i];
            }
            i = (i + 1 & this.mask);
        }
    }
    
    @Override
    int locateKey(final K key) {
        if (key == null) {
            throw new IllegalArgumentException("key cannot be null.");
        }
        final K[] keyTable = this.keyTable;
        int i = this.place(key);
        while (true) {
            final K other = keyTable[i];
            if (other == null) {
                return -(i + 1);
            }
            if (other == key) {
                return i;
            }
            i = (i + 1 & this.mask);
        }
    }
    
    @Override
    public int hashCode() {
        int h = this.size;
        final K[] keyTable = this.keyTable;
        final int[] valueTable = this.valueTable;
        for (int i = 0, n = keyTable.length; i < n; ++i) {
            final K key = keyTable[i];
            if (key != null) {
                h += System.identityHashCode(key) + valueTable[i];
            }
        }
        return h;
    }
}
