// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network;

import org.jetbrains.annotations.Nullable;

public abstract class WaitNotifyCallBack<T> implements CallBack<T>
{
    @Override
    public void back(@Nullable final T value) {
        synchronized (this) {
            this.notifyAll();
            this.back0(value);
        }
    }
    
    protected abstract void back0(@Nullable final T value);
    
    public void wait_(final long ms) throws InterruptedException {
        synchronized (this) {
            this.wait(ms);
        }
    }
    
    public void wait_() throws InterruptedException {
        this.wait_(0L);
    }
}
