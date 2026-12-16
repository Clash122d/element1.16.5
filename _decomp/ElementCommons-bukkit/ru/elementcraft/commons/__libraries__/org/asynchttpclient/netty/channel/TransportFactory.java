// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import java.util.concurrent.ThreadFactory;
import io.netty.channel.ChannelFactory;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.Channel;

public interface TransportFactory<C extends Channel, L extends EventLoopGroup> extends ChannelFactory<C>
{
    L newEventLoopGroup(final int p0, final ThreadFactory p1);
}
