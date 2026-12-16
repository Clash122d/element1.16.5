// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;

@Deprecated
public class RedissonRedLock extends RedissonMultiLock
{
    public RedissonRedLock(final RLock... locks) {
        super(locks);
    }
    
    @Override
    protected int failedLocksLimit() {
        return this.locks.size() - this.minLocksAmount(this.locks);
    }
    
    protected int minLocksAmount(final List<RLock> locks) {
        return locks.size() / 2 + 1;
    }
    
    @Override
    protected long calcLockWaitTime(final long remainTime) {
        return Math.max(remainTime / this.locks.size(), 1L);
    }
    
    @Override
    public void unlock() {
        this.unlockInner(this.locks);
    }
}
