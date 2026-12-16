// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part;

import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import java.nio.channels.WritableByteChannel;
import java.io.IOException;
import java.io.InputStream;
import io.netty.buffer.ByteBuf;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.InputStreamPart;

public class InputStreamMultipartPart extends FileLikeMultipartPart<InputStreamPart>
{
    private long position;
    private ByteBuffer buffer;
    private ReadableByteChannel channel;
    
    public InputStreamMultipartPart(final InputStreamPart part, final byte[] boundary) {
        super(part, boundary);
        this.position = 0L;
    }
    
    private ByteBuffer getBuffer() {
        if (this.buffer == null) {
            this.buffer = ByteBuffer.allocateDirect(8192);
        }
        return this.buffer;
    }
    
    private ReadableByteChannel getChannel() {
        if (this.channel == null) {
            this.channel = Channels.newChannel(((InputStreamPart)this.part).getInputStream());
        }
        return this.channel;
    }
    
    @Override
    protected long getContentLength() {
        return ((InputStreamPart)this.part).getContentLength();
    }
    
    @Override
    protected long transferContentTo(final ByteBuf target) throws IOException {
        final InputStream inputStream = ((InputStreamPart)this.part).getInputStream();
        final int transferred = target.writeBytes(inputStream, target.writableBytes());
        if (transferred > 0) {
            this.position += transferred;
        }
        if (this.position == this.getContentLength() || transferred < 0) {
            this.state = MultipartState.POST_CONTENT;
            inputStream.close();
        }
        return transferred;
    }
    
    @Override
    protected long transferContentTo(final WritableByteChannel target) throws IOException {
        final ReadableByteChannel channel = this.getChannel();
        final ByteBuffer buffer = this.getBuffer();
        int transferred = 0;
        final int read = channel.read(buffer);
        if (read > 0) {
            buffer.flip();
            while (buffer.hasRemaining()) {
                transferred += target.write(buffer);
            }
            buffer.compact();
            this.position += transferred;
        }
        if (this.position == this.getContentLength() || read < 0) {
            this.state = MultipartState.POST_CONTENT;
            if (channel.isOpen()) {
                channel.close();
            }
        }
        return transferred;
    }
    
    @Override
    public void close() {
        super.close();
        MiscUtils.closeSilently(((InputStreamPart)this.part).getInputStream());
        MiscUtils.closeSilently(this.channel);
    }
}
