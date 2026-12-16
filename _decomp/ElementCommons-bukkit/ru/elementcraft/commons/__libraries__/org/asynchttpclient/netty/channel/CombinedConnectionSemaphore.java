// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class CombinedConnectionSemaphore extends PerHostConnectionSemaphore
{
    protected final MaxConnectionSemaphore globalMaxConnectionSemaphore;
    
    CombinedConnectionSemaphore(final int maxConnections, final int maxConnectionsPerHost, final int acquireTimeout) {
        super(maxConnectionsPerHost, acquireTimeout);
        this.globalMaxConnectionSemaphore = new MaxConnectionSemaphore(maxConnections, acquireTimeout);
    }
    
    @Override
    public void acquireChannelLock(final Object partitionKey) throws IOException {
        final long remainingTime = (super.acquireTimeout > 0) ? this.acquireGlobalTimed(partitionKey) : this.acquireGlobal(partitionKey);
        try {
            if (remainingTime < 0L || !this.getFreeConnectionsForHost(partitionKey).tryAcquire(remainingTime, TimeUnit.MILLISECONDS)) {
                this.releaseGlobal(partitionKey);
                throw this.tooManyConnectionsPerHost;
            }
        }
        catch (final InterruptedException e) {
            this.releaseGlobal(partitionKey);
            throw new RuntimeException(e);
        }
    }
    
    protected void releaseGlobal(final Object partitionKey) {
        this.globalMaxConnectionSemaphore.releaseChannelLock(partitionKey);
    }
    
    protected long acquireGlobal(final Object partitionKey) throws IOException {
        this.globalMaxConnectionSemaphore.acquireChannelLock(partitionKey);
        return 0L;
    }
    
    protected long acquireGlobalTimed(final Object partitionKey) throws IOException {
        final long beforeGlobalAcquire = System.currentTimeMillis();
        this.acquireGlobal(partitionKey);
        final long lockTime = System.currentTimeMillis() - beforeGlobalAcquire;
        return this.acquireTimeout - lockTime;
    }
    
    @Override
    public void releaseChannelLock(final Object partitionKey) {
        this.globalMaxConnectionSemaphore.releaseChannelLock(partitionKey);
        super.releaseChannelLock(partitionKey);
    }
}
