// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import io.netty.channel.Channel;
import io.netty.channel.EventLoopGroup;
import java.util.concurrent.ThreadFactory;
import io.netty.channel.kqueue.KQueue;
import io.netty.channel.kqueue.KQueueEventLoopGroup;
import io.netty.channel.kqueue.KQueueSocketChannel;

class KQueueTransportFactory implements TransportFactory<KQueueSocketChannel, KQueueEventLoopGroup>
{
    KQueueTransportFactory() {
        try {
            Class.forName("io.netty.channel.kqueue.KQueue");
        }
        catch (final ClassNotFoundException e) {
            throw new IllegalStateException("The kqueue transport is not available");
        }
        if (!KQueue.isAvailable()) {
            throw new IllegalStateException("The kqueue transport is not supported");
        }
    }
    
    public KQueueSocketChannel newChannel() {
        return new KQueueSocketChannel();
    }
    
    @Override
    public KQueueEventLoopGroup newEventLoopGroup(final int ioThreadsCount, final ThreadFactory threadFactory) {
        return new KQueueEventLoopGroup(ioThreadsCount, threadFactory);
    }
}
