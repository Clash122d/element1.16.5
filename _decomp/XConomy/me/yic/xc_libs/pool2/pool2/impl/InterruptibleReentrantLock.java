// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

class InterruptibleReentrantLock extends ReentrantLock
{
    private static final long serialVersionUID = 1L;
    
    public InterruptibleReentrantLock(final boolean fairness) {
        super(fairness);
    }
    
    public void interruptWaiters(final Condition condition) {
        this.getWaitingThreads(condition).forEach(Thread::interrupt);
    }
}
