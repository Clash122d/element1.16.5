// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.Map;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public class DebuggingThreadLocal<T>
{
    private final ConcurrentHashMap<Long, T> map;
    
    public DebuggingThreadLocal() {
        this.map = new ConcurrentHashMap<Long, T>();
    }
    
    public void set(final T value) {
        this.map.put(Thread.currentThread().getId(), value);
    }
    
    public void remove() {
        this.map.remove(Thread.currentThread().getId());
    }
    
    public T get() {
        return this.map.get(Thread.currentThread().getId());
    }
    
    public HashMap<Long, T> getSnapshotOfAllThreads() {
        return new HashMap<Long, T>((Map<? extends Long, ? extends T>)this.map);
    }
}
