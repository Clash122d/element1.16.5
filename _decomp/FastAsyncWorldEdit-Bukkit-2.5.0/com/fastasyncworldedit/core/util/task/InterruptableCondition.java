// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.task;

import com.google.common.base.Preconditions;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.Condition;

public class InterruptableCondition
{
    private final Condition condition;
    private final Thread thread;
    private final Lock lock;
    
    public InterruptableCondition(final Lock lock, final Condition condition, final Thread thread) {
        Preconditions.checkNotNull((Object)condition);
        Preconditions.checkNotNull((Object)thread);
        Preconditions.checkNotNull((Object)lock);
        this.lock = lock;
        this.condition = condition;
        this.thread = thread;
    }
    
    public void signal() {
        try {
            this.lock.lock();
            this.condition.signalAll();
        }
        finally {
            this.lock.unlock();
        }
    }
    
    public void interrupt() {
        this.thread.interrupt();
    }
}
