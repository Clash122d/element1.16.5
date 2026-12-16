// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.List;
import java.util.Collections;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public class CacheLRU implements Cache
{
    static final String TYPE_NAME = "LRU";
    private final CacheWriter writer;
    private final boolean fifo;
    private final CacheObject head;
    private final int mask;
    private CacheObject[] values;
    private int recordCount;
    private final int len;
    private long maxMemory;
    private long memory;
    
    CacheLRU(final CacheWriter writer, final int n, final boolean fifo) {
        this.head = new CacheHead();
        this.writer = writer;
        this.fifo = fifo;
        this.setMaxMemory(n);
        try {
            final long n2 = this.maxMemory / 64L;
            if (n2 > 2147483647L) {
                throw new IllegalArgumentException();
            }
            this.len = MathUtils.nextPowerOf2((int)n2);
        }
        catch (final IllegalArgumentException cause) {
            throw new IllegalStateException("This much cache memory is not supported: " + n + "kb", cause);
        }
        this.mask = this.len - 1;
        this.clear();
    }
    
    public static Cache getCache(final CacheWriter cacheWriter, String substring, final int n) {
        Map<Integer, CacheObject> map = null;
        if (substring.startsWith("SOFT_")) {
            map = new SoftValuesHashMap<Integer, CacheObject>();
            substring = substring.substring("SOFT_".length());
        }
        Cache cache;
        if ("LRU".equals(substring)) {
            cache = new CacheLRU(cacheWriter, n, false);
        }
        else {
            if (!"TQ".equals(substring)) {
                throw DbException.getInvalidValueException("CACHE_TYPE", substring);
            }
            cache = new CacheTQ(cacheWriter, n);
        }
        if (map != null) {
            cache = new CacheSecondLevel(cache, map);
        }
        return cache;
    }
    
    @Override
    public void clear() {
        final CacheObject head = this.head;
        final CacheObject head2 = this.head;
        final CacheObject head3 = this.head;
        head2.cachePrevious = head3;
        head.cacheNext = head3;
        this.values = null;
        this.values = new CacheObject[this.len];
        this.recordCount = 0;
        this.memory = this.len * 8L;
    }
    
    @Override
    public void put(final CacheObject cacheObject) {
        if (SysProperties.CHECK) {
            final int pos = cacheObject.getPos();
            if (this.find(pos) != null) {
                throw DbException.getInternalError("try to add a record twice at pos " + pos);
            }
        }
        final int n = cacheObject.getPos() & this.mask;
        cacheObject.cacheChained = this.values[n];
        this.values[n] = cacheObject;
        ++this.recordCount;
        this.memory += cacheObject.getMemory();
        this.addToFront(cacheObject);
        this.removeOldIfRequired();
    }
    
    @Override
    public CacheObject update(final int i, final CacheObject obj) {
        final CacheObject find = this.find(i);
        if (find == null) {
            this.put(obj);
        }
        else {
            if (find != obj) {
                throw DbException.getInternalError("old!=record pos:" + i + " old:" + find + " new:" + obj);
            }
            if (!this.fifo) {
                this.removeFromLinkedList(obj);
                this.addToFront(obj);
            }
        }
        return find;
    }
    
    private void removeOldIfRequired() {
        if (this.memory >= this.maxMemory) {
            this.removeOld();
        }
    }
    
    private void removeOld() {
        int n = 0;
        final ArrayList list = new ArrayList();
        long memory = this.memory;
        int i = this.recordCount;
        int n2 = 0;
        CacheObject cacheObject = this.head.cacheNext;
        while (true) {
            while (i > 16) {
                if (list.isEmpty()) {
                    if (memory <= this.maxMemory) {
                        break;
                    }
                }
                else if (memory * 4L <= this.maxMemory * 3L) {
                    break;
                }
                final CacheObject e = cacheObject;
                cacheObject = e.cacheNext;
                if (++n >= this.recordCount) {
                    if (n2 != 0) {
                        this.writer.getTrace().info("cannot remove records, cache size too small? records:" + this.recordCount + " memory:" + this.memory);
                        break;
                    }
                    this.writer.flushLog();
                    n2 = 1;
                    n = 0;
                }
                if (e == this.head) {
                    throw DbException.getInternalError("try to remove head");
                }
                if (!e.canRemove()) {
                    this.removeFromLinkedList(e);
                    this.addToFront(e);
                    continue;
                }
                --i;
                memory -= e.getMemory();
                if (e.isChanged()) {
                    list.add(e);
                }
                else {
                    this.remove(e.getPos());
                }
                continue;
                if (!list.isEmpty()) {
                    if (n2 == 0) {
                        this.writer.flushLog();
                    }
                    Collections.sort((List<Comparable>)list);
                    final long maxMemory = this.maxMemory;
                    final int size = list.size();
                    try {
                        this.maxMemory = Long.MAX_VALUE;
                        for (int j = 0; j < size; ++j) {
                            this.writer.writeBack((CacheObject)list.get(j));
                        }
                    }
                    finally {
                        this.maxMemory = maxMemory;
                    }
                    for (int k = 0; k < size; ++k) {
                        final CacheObject cacheObject2 = list.get(k);
                        this.remove(cacheObject2.getPos());
                        if (cacheObject2.cacheNext != null) {
                            throw DbException.getInternalError();
                        }
                    }
                }
                return;
            }
            continue;
        }
    }
    
    private void addToFront(final CacheObject cacheObject) {
        if (cacheObject == this.head) {
            throw DbException.getInternalError("try to move head");
        }
        cacheObject.cacheNext = this.head;
        cacheObject.cachePrevious = this.head.cachePrevious;
        cacheObject.cachePrevious.cacheNext = cacheObject;
        this.head.cachePrevious = cacheObject;
    }
    
    private void removeFromLinkedList(final CacheObject cacheObject) {
        if (cacheObject == this.head) {
            throw DbException.getInternalError("try to remove head");
        }
        cacheObject.cachePrevious.cacheNext = cacheObject.cacheNext;
        cacheObject.cacheNext.cachePrevious = cacheObject.cachePrevious;
        cacheObject.cacheNext = null;
        cacheObject.cachePrevious = null;
    }
    
    @Override
    public boolean remove(final int n) {
        final int n2 = n & this.mask;
        CacheObject cacheChained = this.values[n2];
        if (cacheChained == null) {
            return false;
        }
        if (cacheChained.getPos() == n) {
            this.values[n2] = cacheChained.cacheChained;
        }
        else {
            CacheObject cacheObject;
            do {
                cacheObject = cacheChained;
                cacheChained = cacheChained.cacheChained;
                if (cacheChained == null) {
                    return false;
                }
            } while (cacheChained.getPos() != n);
            cacheObject.cacheChained = cacheChained.cacheChained;
        }
        --this.recordCount;
        this.memory -= cacheChained.getMemory();
        this.removeFromLinkedList(cacheChained);
        if (SysProperties.CHECK) {
            cacheChained.cacheChained = null;
            final CacheObject find = this.find(n);
            if (find != null) {
                throw DbException.getInternalError("not removed: " + find);
            }
        }
        return true;
    }
    
    @Override
    public CacheObject find(final int n) {
        CacheObject cacheChained;
        for (cacheChained = this.values[n & this.mask]; cacheChained != null && cacheChained.getPos() != n; cacheChained = cacheChained.cacheChained) {}
        return cacheChained;
    }
    
    @Override
    public CacheObject get(final int n) {
        final CacheObject find = this.find(n);
        if (find != null && !this.fifo) {
            this.removeFromLinkedList(find);
            this.addToFront(find);
        }
        return find;
    }
    
    @Override
    public ArrayList<CacheObject> getAllChanged() {
        final ArrayList list = new ArrayList();
        for (CacheObject e = this.head.cacheNext; e != this.head; e = e.cacheNext) {
            if (e.isChanged()) {
                list.add(e);
            }
        }
        return list;
    }
    
    @Override
    public void setMaxMemory(final int n) {
        final long n2 = n * 1024L / 4L;
        this.maxMemory = ((n2 < 0L) ? 0L : n2);
        this.removeOldIfRequired();
    }
    
    @Override
    public int getMaxMemory() {
        return (int)(this.maxMemory * 4L / 1024L);
    }
    
    @Override
    public int getMemory() {
        return (int)(this.memory * 4L / 1024L);
    }
}
