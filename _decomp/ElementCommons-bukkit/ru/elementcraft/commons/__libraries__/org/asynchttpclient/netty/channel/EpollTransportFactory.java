// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import io.netty.channel.Channel;
import io.netty.channel.EventLoopGroup;
import java.util.concurrent.ThreadFactory;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollEventLoopGroup;
import io.netty.channel.epoll.EpollSocketChannel;

class EpollTransportFactory implements TransportFactory<EpollSocketChannel, EpollEventLoopGroup>
{
    EpollTransportFactory() {
        try {
            Class.forName("io.netty.channel.epoll.Epoll");
        }
        catch (final ClassNotFoundException e) {
            throw new IllegalStateException("The epoll transport is not available");
        }
        if (!Epoll.isAvailable()) {
            throw new IllegalStateException("The epoll transport is not supported");
        }
    }
    
    public EpollSocketChannel newChannel() {
        return new EpollSocketChannel();
    }
    
    @Override
    public EpollEventLoopGroup newEventLoopGroup(final int ioThreadsCount, final ThreadFactory threadFactory) {
        return new EpollEventLoopGroup(ioThreadsCount, threadFactory);
    }
}
