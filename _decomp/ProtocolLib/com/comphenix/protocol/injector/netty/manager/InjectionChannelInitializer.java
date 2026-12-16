// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty.manager;

import io.netty.channel.ChannelHandler;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandler;
import io.netty.channel.ChannelInboundHandlerAdapter;

final class InjectionChannelInitializer extends ChannelInboundHandlerAdapter
{
    private final String inboundHandlerName;
    private final ChannelInboundHandler handler;
    
    public InjectionChannelInitializer(final String inboundHandlerName, final ChannelInboundHandler handler) {
        this.inboundHandlerName = inboundHandlerName;
        this.handler = handler;
    }
    
    public void channelRead(final ChannelHandlerContext ctx, final Object msg) {
        if (msg instanceof Channel) {
            final Channel channel = (Channel)msg;
            channel.pipeline().addLast(this.inboundHandlerName, (ChannelHandler)this.handler);
        }
        ctx.fireChannelRead(msg);
    }
    
    public boolean isSharable() {
        return true;
    }
}
