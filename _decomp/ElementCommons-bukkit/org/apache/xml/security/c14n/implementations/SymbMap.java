// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n.implementations;

import java.util.ArrayList;
import java.util.List;

class SymbMap implements Cloneable
{
    int free;
    NameSpaceSymbEntry[] entries;
    String[] keys;
    
    SymbMap() {
        this.free = 23;
        this.entries = new NameSpaceSymbEntry[this.free];
        this.keys = new String[this.free];
    }
    
    void put(final String key, final NameSpaceSymbEntry value) {
        final int index = this.index(key);
        final Object oldKey = this.keys[index];
        this.keys[index] = key;
        this.entries[index] = value;
        if ((oldKey == null || !oldKey.equals(key)) && --this.free == 0) {
            this.free = this.entries.length;
            final int newCapacity = this.free << 2;
            this.rehash(newCapacity);
        }
    }
    
    List<NameSpaceSymbEntry> entrySet() {
        final List<NameSpaceSymbEntry> a = new ArrayList<NameSpaceSymbEntry>();
        for (int i = 0; i < this.entries.length; ++i) {
            if (this.entries[i] != null && !"".equals(this.entries[i].uri)) {
                a.add(this.entries[i]);
            }
        }
        return a;
    }
    
    protected int index(final Object obj) {
        final Object[] set = this.keys;
        int length = set.length;
        int index = (obj.hashCode() & Integer.MAX_VALUE) % length;
        Object cur = set[index];
        if (cur == null || cur.equals(obj)) {
            return index;
        }
        --length;
        do {
            index = ((index == length) ? 0 : (++index));
            cur = set[index];
        } while (cur != null && !cur.equals(obj));
        return index;
    }
    
    protected void rehash(final int newCapacity) {
        final int oldCapacity = this.keys.length;
        final String[] oldKeys = this.keys;
        final NameSpaceSymbEntry[] oldVals = this.entries;
        this.keys = new String[newCapacity];
        this.entries = new NameSpaceSymbEntry[newCapacity];
        int i = oldCapacity;
        while (i-- > 0) {
            if (oldKeys[i] != null) {
                final String o = oldKeys[i];
                final int index = this.index(o);
                this.keys[index] = o;
                this.entries[index] = oldVals[i];
            }
        }
    }
    
    NameSpaceSymbEntry get(final String key) {
        return this.entries[this.index(key)];
    }
    
    public SymbMap clone() throws CloneNotSupportedException {
        final SymbMap copy = (SymbMap)super.clone();
        copy.entries = new NameSpaceSymbEntry[this.entries.length];
        System.arraycopy(this.entries, 0, copy.entries, 0, this.entries.length);
        copy.keys = new String[this.keys.length];
        System.arraycopy(this.keys, 0, copy.keys, 0, this.keys.length);
        return copy;
    }
}
