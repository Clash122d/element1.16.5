// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.collect;

import java.util.ArrayList;
import java.util.Arrays;

public class LongBaseHashTable extends LongHash
{
    EntryBase[][][] values;
    EntryBase cache;
    
    public LongBaseHashTable() {
        this.values = new EntryBase[256][][];
        this.cache = null;
    }
    
    public void put(final int msw, final int lsw, final EntryBase entry) {
        this.put(entry);
    }
    
    public EntryBase getEntry(final int msw, final int lsw) {
        return this.getEntry(LongHash.toLong(msw, lsw));
    }
    
    public synchronized void put(final EntryBase entry) {
        final int mainIdx = (int)(entry.key & 0xFFL);
        EntryBase[][] outer = this.values[mainIdx];
        if (outer == null) {
            outer = (this.values[mainIdx] = new EntryBase[256][]);
        }
        final int outerIdx = (int)(entry.key >> 32 & 0xFFL);
        EntryBase[] inner = outer[outerIdx];
        if (inner == null) {
            inner = (outer[outerIdx] = new EntryBase[5]);
            inner[0] = (this.cache = entry);
        }
        else {
            int i;
            for (i = 0; i < inner.length; ++i) {
                if (inner[i] == null || inner[i].key == entry.key) {
                    inner[i] = (this.cache = entry);
                    return;
                }
            }
            inner = (outer[outerIdx] = Arrays.copyOf(inner, i + i));
            inner[i] = entry;
        }
    }
    
    public synchronized EntryBase getEntry(final long key) {
        return this.containsKey(key) ? this.cache : null;
    }
    
    @Override
    public synchronized boolean containsKey(final long key) {
        if (this.cache != null && this.cache.key == key) {
            return true;
        }
        final int outerIdx = (int)(key >> 32 & 0xFFL);
        final EntryBase[][] outer = this.values[(int)(key & 0xFFL)];
        if (outer == null) {
            return false;
        }
        final EntryBase[] inner = outer[outerIdx];
        if (inner == null) {
            return false;
        }
        for (int i = 0; i < inner.length; ++i) {
            final EntryBase e = inner[i];
            if (e == null) {
                return false;
            }
            if (e.key == key) {
                this.cache = e;
                return true;
            }
        }
        return false;
    }
    
    @Override
    public synchronized void remove(final long key) {
        final EntryBase[][] outer = this.values[(int)(key & 0xFFL)];
        if (outer == null) {
            return;
        }
        final EntryBase[] inner = outer[(int)(key >> 32 & 0xFFL)];
        if (inner == null) {
            return;
        }
        for (int i = 0; i < inner.length; ++i) {
            if (inner[i] != null) {
                if (inner[i].key == key) {
                    ++i;
                    while (i < inner.length && inner[i] != null) {
                        inner[i - 1] = inner[i];
                        ++i;
                    }
                    inner[i - 1] = null;
                    this.cache = null;
                    return;
                }
            }
        }
    }
    
    public synchronized ArrayList<EntryBase> entries() {
        final ArrayList<EntryBase> ret = new ArrayList<EntryBase>();
        for (final EntryBase[][] outer : this.values) {
            if (outer != null) {
                for (final EntryBase[] inner : outer) {
                    if (inner != null) {
                        for (final EntryBase entry : inner) {
                            if (entry == null) {
                                break;
                            }
                            ret.add(entry);
                        }
                    }
                }
            }
        }
        return ret;
    }
}
