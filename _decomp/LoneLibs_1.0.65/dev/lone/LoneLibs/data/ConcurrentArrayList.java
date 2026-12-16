// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.data;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentArrayList<K> extends ConcurrentHashMap<K, Object>
{
    private static final Object DUMMY;
    
    public void add(final K element) {
        this.put(element, ConcurrentArrayList.DUMMY);
    }
    
    static {
        DUMMY = 0;
    }
}
