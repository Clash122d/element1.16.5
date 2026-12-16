// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.util;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.lang.ref.Reference;
import java.util.Collections;
import java.util.HashMap;
import java.lang.ref.ReferenceQueue;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class SoftMapCache
{
    private static Log log;
    private Map map;
    private ReferenceQueue refQueue;
    
    public SoftMapCache(final boolean synched) {
        this.refQueue = new ReferenceQueue();
        this.map = new HashMap();
        if (synched) {
            this.map = Collections.synchronizedMap((Map<Object, Object>)this.map);
        }
    }
    
    public Object get(final Object key) {
        final Reference ref = this.map.get(key);
        return this.getReference(key, ref);
    }
    
    public Object remove(final Object key) {
        final Reference ref = this.map.remove(key);
        return this.getReference(key, ref);
    }
    
    private Object getReference(final Object key, final Reference ref) {
        Object value = null;
        if (ref != null) {
            value = ref.get();
            if (value == null) {
                if (SoftMapCache.log.isTraceEnabled()) {
                    SoftMapCache.log.trace("Image has been collected: " + key);
                }
                this.checkReferenceQueue();
            }
        }
        return value;
    }
    
    public void put(final Object key, final Object value) {
        this.map.put(key, this.wrapInReference(value, key));
    }
    
    public void clear() {
        this.map.clear();
    }
    
    public void doHouseKeeping() {
        this.checkReferenceQueue();
    }
    
    private Reference wrapInReference(final Object obj, final Object key) {
        return new SoftReferenceWithKey(obj, key, this.refQueue);
    }
    
    private void checkReferenceQueue() {
        SoftReferenceWithKey ref;
        while ((ref = (SoftReferenceWithKey)this.refQueue.poll()) != null) {
            if (SoftMapCache.log.isTraceEnabled()) {
                SoftMapCache.log.trace("Removing ImageInfo from ref queue: " + ref.getKey());
            }
            this.map.remove(ref.getKey());
        }
    }
    
    static {
        SoftMapCache.log = LogFactory.getLog(SoftMapCache.class);
    }
}
