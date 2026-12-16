// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.renewal;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class ReadLockEntry extends LockEntry
{
    private final Map<Long, String> threadId2keyPrefix;
    
    public ReadLockEntry() {
        this.threadId2keyPrefix = new ConcurrentHashMap<Long, String>();
    }
    
    public String getKeyPrefix(final Long threadId) {
        return this.threadId2keyPrefix.get(threadId);
    }
    
    public void addThreadId(final long threadId, final String lockName, final String keyPrefix) {
        this.threadId2counter.compute(threadId, (t, counter) -> {
            counter = Optional.ofNullable(counter).orElse(0);
            ++counter;
            this.threadsQueue.add(threadId);
            return counter;
        });
        this.threadId2lockName.putIfAbsent(threadId, lockName);
        this.threadId2keyPrefix.putIfAbsent(threadId, keyPrefix);
    }
    
    @Override
    public void removeThreadId(final long threadId) {
        this.threadId2counter.computeIfPresent(threadId, (t, counter) -> {
            --counter;
            if (counter == 0) {
                this.threadsQueue.remove(threadId);
                this.threadId2lockName.remove(threadId);
                this.threadId2keyPrefix.remove(threadId);
                return null;
            }
            else {
                return (Integer)(Integer)counter;
            }
        });
    }
}
