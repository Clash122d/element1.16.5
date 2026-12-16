// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.collect;

import java.util.Iterator;
import java.util.ArrayList;

public class LongHashTable<V> extends LongBaseHashTable
{
    public void put(final int msw, final int lsw, final V value) {
        this.put(LongHash.toLong(msw, lsw), value);
    }
    
    public V get(final int msw, final int lsw) {
        return this.get(LongHash.toLong(msw, lsw));
    }
    
    public synchronized void put(final long key, final V value) {
        this.put(new Entry(key, value));
    }
    
    public synchronized V get(final long key) {
        final Entry entry = (Entry)this.getEntry(key);
        return (entry != null) ? entry.value : null;
    }
    
    public synchronized ArrayList<V> values() {
        final ArrayList<V> ret = new ArrayList<V>();
        final ArrayList<EntryBase> entries = this.entries();
        for (final EntryBase entry : entries) {
            ret.add(((Entry)entry).value);
        }
        return ret;
    }
    
    private class Entry extends EntryBase
    {
        V value;
        
        Entry(final long k, final V v) {
            super(k);
            this.value = v;
        }
    }
}
