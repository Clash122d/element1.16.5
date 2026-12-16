// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body;

import java.io.IOException;
import java.nio.channels.FileChannel;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.concurrent.GenericFutureListener;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.WriteProgressListener;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultFileRegion;
import io.netty.handler.stream.ChunkedNioFile;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelManager;
import java.io.RandomAccessFile;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import java.io.File;

public class NettyFileBody implements NettyBody
{
    private final File file;
    private final long offset;
    private final long length;
    private final AsyncHttpClientConfig config;
    
    public NettyFileBody(final File file, final AsyncHttpClientConfig config) {
        this(file, 0L, file.length(), config);
    }
    
    public NettyFileBody(final File file, final long offset, final long length, final AsyncHttpClientConfig config) {
        if (!file.isFile()) {
            throw new IllegalArgumentException(String.format("File %s is not a file or doesn't exist", file.getAbsolutePath()));
        }
        this.file = file;
        this.offset = offset;
        this.length = length;
        this.config = config;
    }
    
    public File getFile() {
        return this.file;
    }
    
    @Override
    public long getContentLength() {
        return this.length;
    }
    
    @Override
    public void write(final Channel channel, final NettyResponseFuture<?> future) throws IOException {
        final FileChannel fileChannel = new RandomAccessFile(this.file, "r").getChannel();
        final boolean noZeroCopy = ChannelManager.isSslHandlerConfigured(channel.pipeline()) || this.config.isDisableZeroCopy();
        final Object body = noZeroCopy ? new ChunkedNioFile(fileChannel, this.offset, this.length, this.config.getChunkedFileChunkSize()) : new DefaultFileRegion(fileChannel, this.offset, this.length);
        channel.write(body, (ChannelPromise)channel.newProgressivePromise()).addListener((GenericFutureListener)new WriteProgressListener(future, false, this.length));
        channel.writeAndFlush((Object)LastHttpContent.EMPTY_LAST_CONTENT, channel.voidPromise());
    }
}
