// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;

public class DefaultConnectionSemaphoreFactory implements ConnectionSemaphoreFactory
{
    @Override
    public ConnectionSemaphore newConnectionSemaphore(final AsyncHttpClientConfig config) {
        final int acquireFreeChannelTimeout = Math.max(0, config.getAcquireFreeChannelTimeout());
        final int maxConnections = config.getMaxConnections();
        final int maxConnectionsPerHost = config.getMaxConnectionsPerHost();
        if (maxConnections > 0 && maxConnectionsPerHost > 0) {
            return new CombinedConnectionSemaphore(maxConnections, maxConnectionsPerHost, acquireFreeChannelTimeout);
        }
        if (maxConnections > 0) {
            return new MaxConnectionSemaphore(maxConnections, acquireFreeChannelTimeout);
        }
        if (maxConnectionsPerHost > 0) {
            return new CombinedConnectionSemaphore(maxConnections, maxConnectionsPerHost, acquireFreeChannelTimeout);
        }
        return new NoopConnectionSemaphore();
    }
}
