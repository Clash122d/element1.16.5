// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import com.comphenix.protocol.injector.netty.WirePacket;
import io.netty.handler.codec.MessageToByteEncoder;

final class WirePacketEncoder extends MessageToByteEncoder<WirePacket>
{
    protected void encode(final ChannelHandlerContext ctx, final WirePacket msg, final ByteBuf out) throws Exception {
        msg.writeFully(out);
    }
    
    public boolean acceptOutboundMessage(final Object msg) {
        return msg instanceof WirePacket;
    }
    
    public boolean isSharable() {
        return true;
    }
}
