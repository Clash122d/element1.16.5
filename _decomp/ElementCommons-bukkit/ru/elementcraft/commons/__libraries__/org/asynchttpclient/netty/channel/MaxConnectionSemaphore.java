// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.ThrowableUtil;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.exception.TooManyConnectionsException;
import java.io.IOException;
import java.util.concurrent.Semaphore;

public class MaxConnectionSemaphore implements ConnectionSemaphore
{
    protected final Semaphore freeChannels;
    protected final IOException tooManyConnections;
    protected final int acquireTimeout;
    
    MaxConnectionSemaphore(final int maxConnections, final int acquireTimeout) {
        this.tooManyConnections = ThrowableUtil.unknownStackTrace(new TooManyConnectionsException(maxConnections), MaxConnectionSemaphore.class, "acquireChannelLock");
        this.freeChannels = ((maxConnections > 0) ? new Semaphore(maxConnections) : InfiniteSemaphore.INSTANCE);
        this.acquireTimeout = Math.max(0, acquireTimeout);
    }
    
    @Override
    public void acquireChannelLock(final Object partitionKey) throws IOException {
        try {
            if (!this.freeChannels.tryAcquire(this.acquireTimeout, TimeUnit.MILLISECONDS)) {
                throw this.tooManyConnections;
            }
        }
        catch (final InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void releaseChannelLock(final Object partitionKey) {
        this.freeChannels.release();
    }
}
