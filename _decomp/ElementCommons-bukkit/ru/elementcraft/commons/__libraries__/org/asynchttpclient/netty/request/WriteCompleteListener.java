// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request;

import io.netty.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.ChannelFuture;
import io.netty.util.concurrent.GenericFutureListener;

public class WriteCompleteListener extends WriteListener implements GenericFutureListener<ChannelFuture>
{
    WriteCompleteListener(final NettyResponseFuture<?> future) {
        super(future, true);
    }
    
    public void operationComplete(final ChannelFuture future) {
        this.operationComplete(future.channel(), future.cause());
    }
}
