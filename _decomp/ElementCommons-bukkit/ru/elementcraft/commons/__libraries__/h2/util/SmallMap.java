// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Iterator;
import java.util.HashMap;

public class SmallMap
{
    private final HashMap<Integer, Object> map;
    private Object cache;
    private int cacheId;
    private int lastId;
    private final int maxElements;
    
    public SmallMap(final int maxElements) {
        this.map = new HashMap<Integer, Object>();
        this.maxElements = maxElements;
    }
    
    public int addObject(final int cacheId, final Object o) {
        if (this.map.size() > this.maxElements * 2) {
            final Iterator<Integer> iterator = this.map.keySet().iterator();
            while (iterator.hasNext()) {
                if (iterator.next() + this.maxElements < this.lastId) {
                    iterator.remove();
                }
            }
        }
        if (cacheId > this.lastId) {
            this.lastId = cacheId;
        }
        this.map.put(cacheId, o);
        this.cacheId = cacheId;
        this.cache = o;
        return cacheId;
    }
    
    public void freeObject(final int i) {
        if (this.cacheId == i) {
            this.cacheId = -1;
            this.cache = null;
        }
        this.map.remove(i);
    }
    
    public Object getObject(final int i, final boolean b) {
        if (i == this.cacheId) {
            return this.cache;
        }
        final Object value = this.map.get(i);
        if (value == null && !b) {
            throw DbException.get(90007);
        }
        return value;
    }
}
