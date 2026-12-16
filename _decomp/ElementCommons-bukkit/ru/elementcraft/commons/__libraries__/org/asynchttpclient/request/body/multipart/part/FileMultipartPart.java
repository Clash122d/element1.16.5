// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part;

import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import java.nio.channels.WritableByteChannel;
import java.nio.channels.ScatteringByteChannel;
import io.netty.buffer.ByteBuf;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.File;
import java.nio.channels.FileChannel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.FilePart;

public class FileMultipartPart extends FileLikeMultipartPart<FilePart>
{
    private final long length;
    private FileChannel channel;
    private long position;
    
    public FileMultipartPart(final FilePart part, final byte[] boundary) {
        super(part, boundary);
        this.position = 0L;
        final File file = part.getFile();
        if (!file.exists()) {
            throw new IllegalArgumentException("File part doesn't exist: " + file.getAbsolutePath());
        }
        if (!file.canRead()) {
            throw new IllegalArgumentException("File part can't be read: " + file.getAbsolutePath());
        }
        this.length = file.length();
    }
    
    private FileChannel getChannel() throws IOException {
        if (this.channel == null) {
            this.channel = new RandomAccessFile(((FilePart)this.part).getFile(), "r").getChannel();
        }
        return this.channel;
    }
    
    @Override
    protected long getContentLength() {
        return this.length;
    }
    
    @Override
    protected long transferContentTo(final ByteBuf target) throws IOException {
        final int transferred = target.writeBytes((ScatteringByteChannel)this.getChannel(), target.writableBytes());
        if (transferred > 0) {
            this.position += transferred;
        }
        if (this.position == this.length || transferred < 0) {
            this.state = MultipartState.POST_CONTENT;
            if (this.channel.isOpen()) {
                this.channel.close();
            }
        }
        return transferred;
    }
    
    @Override
    protected long transferContentTo(final WritableByteChannel target) throws IOException {
        final long transferred = this.getChannel().transferTo(this.position, 8192L, target);
        if (transferred > 0L) {
            this.position += transferred;
        }
        if (this.position == this.length || transferred < 0L) {
            this.state = MultipartState.POST_CONTENT;
            if (this.channel.isOpen()) {
                this.channel.close();
            }
        }
        else {
            this.slowTarget = true;
        }
        return transferred;
    }
    
    @Override
    public void close() {
        super.close();
        MiscUtils.closeSilently(this.channel);
    }
}
