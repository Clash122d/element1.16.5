// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.Set;
import java.lang.ref.SoftReference;
import java.lang.ref.Reference;
import java.util.HashMap;
import java.lang.ref.ReferenceQueue;
import java.util.Map;
import java.util.AbstractMap;

public class SoftValuesHashMap<K, V> extends AbstractMap<K, V>
{
    private final Map<K, SoftValue<V>> map;
    private final ReferenceQueue<V> queue;
    
    public SoftValuesHashMap() {
        this.queue = new ReferenceQueue<V>();
        this.map = new HashMap<K, SoftValue<V>>();
    }
    
    private void processQueue() {
        while (true) {
            final Reference<? extends V> poll = this.queue.poll();
            if (poll == null) {
                break;
            }
            this.map.remove(((SoftValue)poll).key);
        }
    }
    
    @Override
    public V get(final Object o) {
        this.processQueue();
        final SoftReference softReference = this.map.get(o);
        if (softReference == null) {
            return null;
        }
        return (V)softReference.get();
    }
    
    @Override
    public V put(final K k, final V v) {
        this.processQueue();
        final SoftValue<V> softValue = this.map.put(k, new SoftValue<V>(v, this.queue, k));
        return (V)((softValue == null) ? null : softValue.get());
    }
    
    @Override
    public V remove(final Object o) {
        this.processQueue();
        final SoftReference softReference = this.map.remove(o);
        return (V)((softReference == null) ? null : softReference.get());
    }
    
    @Override
    public void clear() {
        this.processQueue();
        this.map.clear();
    }
    
    @Override
    public Set<Map.Entry<K, V>> entrySet() {
        throw new UnsupportedOperationException();
    }
    
    private static class SoftValue<T> extends SoftReference<T>
    {
        final Object key;
        
        public SoftValue(final T referent, final ReferenceQueue<T> q, final Object key) {
            super(referent, q);
            this.key = key;
        }
    }
}
