// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.Channel;
import io.netty.buffer.ByteBuf;

public abstract class NettyDirectBody implements NettyBody
{
    public abstract ByteBuf byteBuf();
    
    @Override
    public void write(final Channel channel, final NettyResponseFuture<?> future) {
        throw new UnsupportedOperationException("This kind of body is supposed to be written directly");
    }
}
