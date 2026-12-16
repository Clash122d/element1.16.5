// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import java.time.Duration;

class BaseOptions<T extends InvocationOptions<T>, C> implements CodecOptions<T, C>, ObjectParams
{
    private C codec;
    private int timeout;
    private int retryAttempts;
    private int retryInterval;
    
    @Override
    public T codec(final C codec) {
        this.codec = codec;
        return (T)this;
    }
    
    @Override
    public T timeout(final Duration timeout) {
        this.timeout = (int)timeout.toMillis();
        return (T)this;
    }
    
    @Override
    public T retryAttempts(final int retryAttempts) {
        this.retryAttempts = retryAttempts;
        return (T)this;
    }
    
    @Override
    public T retryInterval(final Duration interval) {
        this.retryInterval = (int)interval.toMillis();
        return (T)this;
    }
    
    @Override
    public int getTimeout() {
        return this.timeout;
    }
    
    @Override
    public int getRetryAttempts() {
        return this.retryAttempts;
    }
    
    @Override
    public int getRetryInterval() {
        return this.retryInterval;
    }
    
    public C getCodec() {
        return this.codec;
    }
}
