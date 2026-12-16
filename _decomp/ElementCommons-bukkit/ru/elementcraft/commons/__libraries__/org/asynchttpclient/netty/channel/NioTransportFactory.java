// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import io.netty.channel.Channel;
import io.netty.channel.EventLoopGroup;
import java.util.concurrent.ThreadFactory;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;

enum NioTransportFactory implements TransportFactory<NioSocketChannel, NioEventLoopGroup>
{
    INSTANCE;
    
    public NioSocketChannel newChannel() {
        return new NioSocketChannel();
    }
    
    @Override
    public NioEventLoopGroup newEventLoopGroup(final int ioThreadsCount, final ThreadFactory threadFactory) {
        return new NioEventLoopGroup(ioThreadsCount, threadFactory);
    }
}
