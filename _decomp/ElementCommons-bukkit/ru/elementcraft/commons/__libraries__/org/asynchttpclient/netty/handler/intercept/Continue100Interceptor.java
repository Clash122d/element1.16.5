// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler.intercept;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.Channels;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.OnLastHttpContentCallback;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;

class Continue100Interceptor
{
    private final NettyRequestSender requestSender;
    
    Continue100Interceptor(final NettyRequestSender requestSender) {
        this.requestSender = requestSender;
    }
    
    public boolean exitAfterHandling100(final Channel channel, final NettyResponseFuture<?> future) {
        future.setHeadersAlreadyWrittenOnContinue(true);
        future.setDontWriteBodyBecauseExpectContinue(false);
        Channels.setAttribute(channel, new OnLastHttpContentCallback(future) {
            @Override
            public void call() {
                Channels.setAttribute(channel, this.future);
                Continue100Interceptor.this.requestSender.writeRequest(this.future, channel);
            }
        });
        return true;
    }
}
