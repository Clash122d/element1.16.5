// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.collect;

import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class LongHashSet extends LongHash
{
    protected long[][][] values;
    protected int count;
    protected ReentrantReadWriteLock rwl;
    protected ReentrantReadWriteLock.ReadLock rl;
    protected ReentrantReadWriteLock.WriteLock wl;
    
    public LongHashSet() {
        this.values = new long[256][][];
        this.count = 0;
        this.rwl = new ReentrantReadWriteLock();
        this.rl = this.rwl.readLock();
        this.wl = this.rwl.writeLock();
    }
    
    public boolean isEmpty() {
        this.rl.lock();
        try {
            return this.count == 0;
        }
        finally {
            this.rl.unlock();
        }
    }
    
    public int size() {
        return this.count;
    }
    
    public void add(final int msw, final int lsw) {
        this.add(LongHash.toLong(msw, lsw));
    }
    
    public void add(final long key) {
        this.wl.lock();
        try {
            final int mainIdx = (int)(key & 0xFFL);
            long[][] outer = this.values[mainIdx];
            if (outer == null) {
                outer = (this.values[mainIdx] = new long[256][]);
            }
            final int outerIdx = (int)(key >> 32 & 0xFFL);
            long[] inner = outer[outerIdx];
            if (inner == null) {
                synchronized (this) {
                    inner = (outer[outerIdx] = new long[] { 0L });
                    inner[0] = key;
                    ++this.count;
                }
            }
            else {
                int i;
                for (i = 0; i < inner.length; ++i) {
                    if (inner[i] == key) {
                        return;
                    }
                }
                inner = Arrays.copyOf(inner, i + 1);
                (outer[outerIdx] = inner)[i] = key;
                ++this.count;
            }
        }
        finally {
            this.wl.unlock();
        }
    }
    
    @Override
    public boolean containsKey(final long key) {
        this.rl.lock();
        try {
            final long[][] outer = this.values[(int)(key & 0xFFL)];
            if (outer == null) {
                return false;
            }
            final long[] inner = outer[(int)(key >> 32 & 0xFFL)];
            if (inner == null) {
                return false;
            }
            for (final long entry : inner) {
                if (entry == key) {
                    return true;
                }
            }
            return false;
        }
        finally {
            this.rl.unlock();
        }
    }
    
    @Override
    public void remove(final long key) {
        this.wl.lock();
        try {
            final long[][] outer = this.values[(int)(key & 0xFFL)];
            if (outer == null) {
                return;
            }
            final long[] inner = outer[(int)(key >> 32 & 0xFFL)];
            if (inner == null) {
                return;
            }
            for (int max = inner.length - 1, i = 0; i <= max; ++i) {
                if (inner[i] == key) {
                    --this.count;
                    if (i != max) {
                        inner[i] = inner[max];
                    }
                    outer[(int)(key >> 32 & 0xFFL)] = (long[])((max == 0) ? null : Arrays.copyOf(inner, max));
                    return;
                }
            }
        }
        finally {
            this.wl.unlock();
        }
    }
    
    public long popFirst() {
        this.wl.lock();
        try {
            for (final long[][] outer : this.values) {
                if (outer != null) {
                    for (int i = 0; i < outer.length; ++i) {
                        final long[] inner = outer[i];
                        if (inner != null && inner.length != 0) {
                            --this.count;
                            final long ret = inner[inner.length - 1];
                            outer[i] = Arrays.copyOf(inner, inner.length - 1);
                            return ret;
                        }
                    }
                }
            }
        }
        finally {
            this.wl.unlock();
        }
        return 0L;
    }
    
    public long[] popAll() {
        int index = 0;
        this.wl.lock();
        try {
            final long[] ret = new long[this.count];
            for (final long[][] outer : this.values) {
                if (outer != null) {
                    for (int oIdx = outer.length - 1; oIdx >= 0; --oIdx) {
                        final long[] inner = outer[oIdx];
                        if (inner != null) {
                            for (final long entry : inner) {
                                ret[index++] = entry;
                            }
                            outer[oIdx] = null;
                        }
                    }
                }
            }
            this.count = 0;
            return ret;
        }
        finally {
            this.wl.unlock();
        }
    }
    
    public long[] keys() {
        int index = 0;
        this.rl.lock();
        try {
            final long[] ret = new long[this.count];
            for (final long[][] outer : this.values) {
                if (outer != null) {
                    for (final long[] inner : outer) {
                        if (inner != null) {
                            for (final long entry : inner) {
                                ret[index++] = entry;
                            }
                        }
                    }
                }
            }
            return ret;
        }
        finally {
            this.rl.unlock();
        }
    }
}
