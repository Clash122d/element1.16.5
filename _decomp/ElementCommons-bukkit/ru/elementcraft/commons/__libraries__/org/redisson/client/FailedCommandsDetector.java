// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

import java.util.concurrent.ConcurrentSkipListSet;
import java.util.NavigableSet;

public class FailedCommandsDetector implements FailedNodeDetector
{
    private long checkInterval;
    private long failedCommandsLimit;
    private final NavigableSet<Long> failedCommands;
    
    public FailedCommandsDetector() {
        this.failedCommands = new ConcurrentSkipListSet<Long>();
    }
    
    public FailedCommandsDetector(final long checkInterval, final int failedCommandsLimit) {
        this.failedCommands = new ConcurrentSkipListSet<Long>();
        if (checkInterval == 0L) {
            throw new IllegalArgumentException("checkInterval value");
        }
        if (failedCommandsLimit == 0) {
            throw new IllegalArgumentException("failedCommandsLimit value");
        }
        this.checkInterval = checkInterval;
        this.failedCommandsLimit = failedCommandsLimit;
    }
    
    public void setCheckInterval(final long checkInterval) {
        if (checkInterval == 0L) {
            throw new IllegalArgumentException("checkInterval value");
        }
        this.checkInterval = checkInterval;
    }
    
    public void setFailedCommandsLimit(final long failedCommandsLimit) {
        if (failedCommandsLimit == 0L) {
            throw new IllegalArgumentException("failedCommandsLimit value");
        }
        this.failedCommandsLimit = failedCommandsLimit;
    }
    
    @Override
    public void onConnectFailed() {
    }
    
    @Override
    public void onConnectFailed(final Throwable cause) {
    }
    
    @Override
    public void onConnectSuccessful() {
    }
    
    @Override
    public void onPingSuccessful() {
    }
    
    @Override
    public void onCommandSuccessful() {
    }
    
    @Override
    public void onPingFailed() {
    }
    
    @Override
    public void onPingFailed(final Throwable cause) {
    }
    
    @Override
    public void onCommandFailed(final Throwable cause) {
        this.failedCommands.add(System.currentTimeMillis());
    }
    
    @Override
    public boolean isNodeFailed() {
        if (this.failedCommandsLimit == 0L) {
            throw new IllegalArgumentException("failedCommandsLimit isn't set");
        }
        final long start = System.currentTimeMillis() - this.checkInterval;
        this.failedCommands.headSet(start).clear();
        if (this.failedCommands.tailSet(start).size() >= this.failedCommandsLimit) {
            this.failedCommands.clear();
            return true;
        }
        return false;
    }
}
