// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body;

import org.slf4j.LoggerFactory;
import java.io.IOException;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.Future;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import io.netty.channel.ChannelProgressiveFuture;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.WriteProgressListener;
import io.netty.channel.ChannelPromise;
import io.netty.handler.stream.ChunkedStream;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.Channel;
import java.io.InputStream;
import org.slf4j.Logger;

public class NettyInputStreamBody implements NettyBody
{
    private static final Logger LOGGER;
    private final InputStream inputStream;
    private final long contentLength;
    
    public NettyInputStreamBody(final InputStream inputStream) {
        this(inputStream, -1L);
    }
    
    public NettyInputStreamBody(final InputStream inputStream, final long contentLength) {
        this.inputStream = inputStream;
        this.contentLength = contentLength;
    }
    
    public InputStream getInputStream() {
        return this.inputStream;
    }
    
    @Override
    public long getContentLength() {
        return this.contentLength;
    }
    
    @Override
    public void write(final Channel channel, final NettyResponseFuture<?> future) throws IOException {
        final InputStream is = this.inputStream;
        if (future.isStreamConsumed()) {
            if (!is.markSupported()) {
                NettyInputStreamBody.LOGGER.warn("Stream has already been consumed and cannot be reset");
                return;
            }
            is.reset();
        }
        else {
            future.setStreamConsumed(true);
        }
        channel.write((Object)new ChunkedStream(is), (ChannelPromise)channel.newProgressivePromise()).addListener((GenericFutureListener)new WriteProgressListener(future, false, this.getContentLength()) {
            @Override
            public void operationComplete(final ChannelProgressiveFuture cf) {
                MiscUtils.closeSilently(is);
                super.operationComplete(cf);
            }
        });
        channel.writeAndFlush((Object)LastHttpContent.EMPTY_LAST_CONTENT, channel.voidPromise());
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)NettyInputStreamBody.class);
    }
}
