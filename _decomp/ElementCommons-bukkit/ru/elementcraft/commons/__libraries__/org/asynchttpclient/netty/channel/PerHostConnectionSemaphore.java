// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.ThrowableUtil;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.exception.TooManyConnectionsPerHostException;
import java.io.IOException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ConcurrentHashMap;

public class PerHostConnectionSemaphore implements ConnectionSemaphore
{
    protected final ConcurrentHashMap<Object, Semaphore> freeChannelsPerHost;
    protected final int maxConnectionsPerHost;
    protected final IOException tooManyConnectionsPerHost;
    protected final int acquireTimeout;
    
    PerHostConnectionSemaphore(final int maxConnectionsPerHost, final int acquireTimeout) {
        this.freeChannelsPerHost = new ConcurrentHashMap<Object, Semaphore>();
        this.tooManyConnectionsPerHost = ThrowableUtil.unknownStackTrace(new TooManyConnectionsPerHostException(maxConnectionsPerHost), PerHostConnectionSemaphore.class, "acquireChannelLock");
        this.maxConnectionsPerHost = maxConnectionsPerHost;
        this.acquireTimeout = Math.max(0, acquireTimeout);
    }
    
    @Override
    public void acquireChannelLock(final Object partitionKey) throws IOException {
        try {
            if (!this.getFreeConnectionsForHost(partitionKey).tryAcquire(this.acquireTimeout, TimeUnit.MILLISECONDS)) {
                throw this.tooManyConnectionsPerHost;
            }
        }
        catch (final InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void releaseChannelLock(final Object partitionKey) {
        this.getFreeConnectionsForHost(partitionKey).release();
    }
    
    protected Semaphore getFreeConnectionsForHost(final Object partitionKey) {
        return (this.maxConnectionsPerHost > 0) ? this.freeChannelsPerHost.computeIfAbsent(partitionKey, pk -> new Semaphore(this.maxConnectionsPerHost)) : InfiniteSemaphore.INSTANCE;
    }
}
