// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator.BodyGenerator;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.Future;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import io.netty.channel.ChannelProgressiveFuture;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.WriteProgressListener;
import io.netty.channel.ChannelPromise;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator.FeedListener;
import io.netty.handler.stream.ChunkedWriteHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator.ReactiveStreamsBodyGenerator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator.FeedableBodyGenerator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelManager;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.RandomAccessBody;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.Body;

public class NettyBodyBody implements NettyBody
{
    private final Body body;
    private final AsyncHttpClientConfig config;
    
    public NettyBodyBody(final Body body, final AsyncHttpClientConfig config) {
        this.body = body;
        this.config = config;
    }
    
    public Body getBody() {
        return this.body;
    }
    
    @Override
    public long getContentLength() {
        return this.body.getContentLength();
    }
    
    @Override
    public void write(final Channel channel, final NettyResponseFuture<?> future) {
        Object msg;
        if (this.body instanceof RandomAccessBody && !ChannelManager.isSslHandlerConfigured(channel.pipeline()) && !this.config.isDisableZeroCopy() && this.getContentLength() > 0L) {
            msg = new BodyFileRegion((RandomAccessBody)this.body);
        }
        else {
            msg = new BodyChunkedInput(this.body);
            final BodyGenerator bg = future.getTargetRequest().getBodyGenerator();
            if (bg instanceof FeedableBodyGenerator && !(bg instanceof ReactiveStreamsBodyGenerator)) {
                final ChunkedWriteHandler chunkedWriteHandler = (ChunkedWriteHandler)channel.pipeline().get((Class)ChunkedWriteHandler.class);
                FeedableBodyGenerator.class.cast(bg).setListener(new FeedListener() {
                    @Override
                    public void onContentAdded() {
                        chunkedWriteHandler.resumeTransfer();
                    }
                    
                    @Override
                    public void onError(final Throwable t) {
                    }
                });
            }
        }
        channel.write(msg, (ChannelPromise)channel.newProgressivePromise()).addListener((GenericFutureListener)new WriteProgressListener(future, false, this.getContentLength()) {
            @Override
            public void operationComplete(final ChannelProgressiveFuture cf) {
                MiscUtils.closeSilently(NettyBodyBody.this.body);
                super.operationComplete(cf);
            }
        });
        channel.writeAndFlush((Object)LastHttpContent.EMPTY_LAST_CONTENT, channel.voidPromise());
    }
}
