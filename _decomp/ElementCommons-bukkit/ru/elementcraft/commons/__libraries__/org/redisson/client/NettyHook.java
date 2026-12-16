// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

import io.netty.channel.Channel;
import io.netty.bootstrap.Bootstrap;

public interface NettyHook
{
    void afterBoostrapInitialization(final Bootstrap p0);
    
    void afterChannelInitialization(final Channel p0);
}
