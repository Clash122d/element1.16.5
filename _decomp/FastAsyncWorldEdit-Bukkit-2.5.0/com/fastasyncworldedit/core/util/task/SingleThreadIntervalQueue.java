// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.task;

import java.util.Iterator;
import com.fastasyncworldedit.core.util.TaskManager;
import java.util.Map;
import com.fastasyncworldedit.core.Fawe;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.ConcurrentMap;

public abstract class SingleThreadIntervalQueue<T>
{
    private final ConcurrentMap<T, Long> objMap;
    private final Runnable task;
    private final AtomicBoolean queued;
    
    public SingleThreadIntervalQueue(final int interval) {
        this.objMap = new ConcurrentHashMap<T, Long>();
        this.queued = new AtomicBoolean();
        this.task = new Runnable() {
            @Override
            public void run() {
                final long allowedTick = Fawe.instance().getTimer().getTick() - 1L;
                final Iterator<Map.Entry<T, Long>> iter = (Iterator<Map.Entry<T, Long>>)SingleThreadIntervalQueue.this.objMap.entrySet().iterator();
                while (iter.hasNext()) {
                    final Map.Entry<T, Long> entry = iter.next();
                    final Long time = entry.getValue();
                    if (time < allowedTick) {
                        final T obj = entry.getKey();
                        iter.remove();
                        SingleThreadIntervalQueue.this.operate(obj);
                    }
                }
                synchronized (SingleThreadIntervalQueue.this.objMap) {
                    if (!SingleThreadIntervalQueue.this.objMap.isEmpty()) {
                        TaskManager.taskManager().laterAsync(this, interval);
                    }
                    else {
                        SingleThreadIntervalQueue.this.queued.set(false);
                    }
                }
            }
        };
    }
    
    public abstract void operate(final T obj);
    
    public boolean dequeue(final T obj) {
        synchronized (this.objMap) {
            return this.objMap.remove(obj) != null;
        }
    }
    
    public void queue(final T obj) {
        synchronized (this.objMap) {
            this.objMap.put(obj, Fawe.instance().getTimer().getTick());
            if (!this.queued.get()) {
                this.queued.set(true);
                TaskManager.taskManager().laterAsync(this.task, 3);
            }
        }
    }
}
