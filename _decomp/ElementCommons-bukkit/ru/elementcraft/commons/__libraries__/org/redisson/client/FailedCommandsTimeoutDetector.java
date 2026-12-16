// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

public class FailedCommandsTimeoutDetector extends FailedCommandsDetector
{
    public FailedCommandsTimeoutDetector() {
    }
    
    public FailedCommandsTimeoutDetector(final long checkInterval, final int failedCommandsLimit) {
        super(checkInterval, failedCommandsLimit);
    }
    
    @Override
    public void onCommandFailed(final Throwable cause) {
        if (cause instanceof RedisTimeoutException) {
            super.onCommandFailed(cause);
        }
    }
}
