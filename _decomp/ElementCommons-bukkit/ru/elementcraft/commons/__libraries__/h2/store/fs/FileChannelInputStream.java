// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.io.InputStream;

public class FileChannelInputStream extends InputStream
{
    private final FileChannel channel;
    private final boolean closeChannel;
    private ByteBuffer buffer;
    private long pos;
    
    public FileChannelInputStream(final FileChannel channel, final boolean closeChannel) {
        this.channel = channel;
        this.closeChannel = closeChannel;
    }
    
    @Override
    public int read() throws IOException {
        if (this.buffer == null) {
            this.buffer = ByteBuffer.allocate(1);
        }
        this.buffer.rewind();
        if (this.channel.read(this.buffer, this.pos++) < 0) {
            return -1;
        }
        return this.buffer.get(0) & 0xFF;
    }
    
    @Override
    public int read(final byte[] array) throws IOException {
        return this.read(array, 0, array.length);
    }
    
    @Override
    public int read(final byte[] array, final int offset, final int length) throws IOException {
        final int read = this.channel.read(ByteBuffer.wrap(array, offset, length), this.pos);
        if (read == -1) {
            return -1;
        }
        this.pos += read;
        return read;
    }
    
    @Override
    public void close() throws IOException {
        if (this.closeChannel) {
            this.channel.close();
        }
    }
}
