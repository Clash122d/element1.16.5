// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.renewal;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Map;
import java.util.Queue;

public class LockEntry
{
    final Queue<Long> threadsQueue;
    final Map<Long, Integer> threadId2counter;
    final Map<Long, String> threadId2lockName;
    
    LockEntry() {
        this.threadsQueue = new ConcurrentLinkedQueue<Long>();
        this.threadId2counter = new ConcurrentHashMap<Long, Integer>();
        this.threadId2lockName = new ConcurrentHashMap<Long, String>();
    }
    
    public String getLockName(final long threadId) {
        return this.threadId2lockName.get(threadId);
    }
    
    public void addThreadId(final long threadId, final String lockName) {
        this.threadId2counter.compute(threadId, (t, counter) -> {
            counter = Optional.ofNullable(counter).orElse(0);
            ++counter;
            this.threadsQueue.add(threadId);
            return counter;
        });
        this.threadId2lockName.putIfAbsent(threadId, lockName);
    }
    
    public boolean hasNoThreads() {
        return this.threadsQueue.isEmpty();
    }
    
    public Long getFirstThreadId() {
        return this.threadsQueue.peek();
    }
    
    public void removeThreadId(final long threadId) {
        this.threadId2counter.computeIfPresent(threadId, (t, counter) -> {
            --counter;
            if (counter == 0) {
                this.threadsQueue.remove(threadId);
                this.threadId2lockName.remove(threadId);
                return null;
            }
            else {
                return (Integer)(Integer)counter;
            }
        });
    }
}
