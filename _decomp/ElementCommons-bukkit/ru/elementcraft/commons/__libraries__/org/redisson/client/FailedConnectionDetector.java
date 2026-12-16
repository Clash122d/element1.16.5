// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

import java.util.concurrent.atomic.AtomicLong;

public class FailedConnectionDetector implements FailedNodeDetector
{
    private long checkInterval;
    private final AtomicLong firstFailTime;
    
    public FailedConnectionDetector() {
        this(180000L);
    }
    
    public FailedConnectionDetector(final long checkInterval) {
        this.firstFailTime = new AtomicLong(0L);
        if (checkInterval == 0L) {
            throw new IllegalArgumentException("checkInterval value");
        }
        this.checkInterval = checkInterval;
    }
    
    public void setCheckInterval(final long checkInterval) {
        if (checkInterval == 0L) {
            throw new IllegalArgumentException("checkInterval value");
        }
        this.checkInterval = checkInterval;
    }
    
    @Override
    public void onConnectFailed() {
    }
    
    @Override
    public void onConnectFailed(final Throwable cause) {
        this.firstFailTime.compareAndSet(0L, System.currentTimeMillis());
    }
    
    @Override
    public void onConnectSuccessful() {
        this.firstFailTime.set(0L);
    }
    
    @Override
    public void onPingSuccessful() {
        this.firstFailTime.set(0L);
    }
    
    @Override
    public void onCommandSuccessful() {
    }
    
    @Override
    public void onPingFailed() {
    }
    
    @Override
    public void onPingFailed(final Throwable cause) {
        this.firstFailTime.compareAndSet(0L, System.currentTimeMillis());
    }
    
    @Override
    public void onCommandFailed(final Throwable cause) {
    }
    
    @Override
    public boolean isNodeFailed() {
        return this.firstFailTime.get() != 0L && this.checkInterval > 0L && System.currentTimeMillis() - this.firstFailTime.get() > this.checkInterval;
    }
}
