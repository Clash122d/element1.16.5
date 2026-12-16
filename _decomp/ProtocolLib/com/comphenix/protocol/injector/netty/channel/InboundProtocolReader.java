// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty.channel;

import io.netty.channel.ChannelHandlerContext;
import com.comphenix.protocol.PacketType;
import io.netty.channel.ChannelInboundHandlerAdapter;

public class InboundProtocolReader extends ChannelInboundHandlerAdapter
{
    private final NettyChannelInjector injector;
    private PacketType.Protocol protocol;
    
    public InboundProtocolReader(final NettyChannelInjector injector) {
        this.protocol = null;
        this.injector = injector;
    }
    
    public PacketType.Protocol getProtocol() {
        return this.protocol;
    }
    
    public void channelRead(final ChannelHandlerContext ctx, final Object msg) throws Exception {
        this.protocol = this.injector.getCurrentProtocol(PacketType.Sender.CLIENT);
        ctx.fireChannelRead(msg);
    }
}
