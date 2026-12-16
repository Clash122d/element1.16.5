// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty;

import io.netty.util.concurrent.Future;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;

public abstract class SimpleChannelFutureListener implements ChannelFutureListener
{
    public final void operationComplete(final ChannelFuture future) {
        final Channel channel = future.channel();
        if (future.isSuccess()) {
            this.onSuccess(channel);
        }
        else {
            this.onFailure(channel, future.cause());
        }
    }
    
    public abstract void onSuccess(final Channel p0);
    
    public abstract void onFailure(final Channel p0, final Throwable p1);
}
