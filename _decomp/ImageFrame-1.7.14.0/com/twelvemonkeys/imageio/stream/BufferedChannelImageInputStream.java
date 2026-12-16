// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.nio.ByteOrder;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.io.IOException;
import com.twelvemonkeys.lang.Validate;
import java.io.File;
import java.nio.channels.SeekableByteChannel;
import java.nio.ByteBuffer;
import java.io.Closeable;
import javax.imageio.stream.ImageInputStreamImpl;

final class BufferedChannelImageInputStream extends ImageInputStreamImpl
{
    private static final Closeable CLOSEABLE_STUB;
    static final int DEFAULT_BUFFER_SIZE = 8192;
    private ByteBuffer byteBuffer;
    private byte[] buffer;
    private int bufferPos;
    private int bufferLimit;
    private final ByteBuffer integralCache;
    private final byte[] integralCacheArray;
    private SeekableByteChannel channel;
    private Closeable closeable;
    
    public BufferedChannelImageInputStream(final File file) throws IOException {
        this(Validate.notNull(file, "file").toPath());
    }
    
    public BufferedChannelImageInputStream(final Path path) throws IOException {
        this(FileChannel.open(Validate.notNull(path, "file"), StandardOpenOption.READ), true);
    }
    
    public BufferedChannelImageInputStream(final RandomAccessFile randomAccessFile) {
        this(Validate.notNull(randomAccessFile, "file").getChannel(), true);
    }
    
    public BufferedChannelImageInputStream(final FileInputStream fileInputStream) {
        this(Validate.notNull(fileInputStream, "inputStream").getChannel(), false);
    }
    
    public BufferedChannelImageInputStream(final SeekableByteChannel seekableByteChannel) {
        this(Validate.notNull(seekableByteChannel, "channel"), false);
    }
    
    BufferedChannelImageInputStream(final Cache cache) {
        this(Validate.notNull(cache, "cache"), true);
    }
    
    private BufferedChannelImageInputStream(final SeekableByteChannel seekableByteChannel, final boolean b) {
        this.byteBuffer = ByteBuffer.allocate(8192);
        this.buffer = this.byteBuffer.array();
        this.integralCache = ByteBuffer.allocate(8);
        this.integralCacheArray = this.integralCache.array();
        this.channel = Validate.notNull(seekableByteChannel, "channel");
        this.closeable = (b ? this.channel : BufferedChannelImageInputStream.CLOSEABLE_STUB);
    }
    
    private boolean fillBuffer() throws IOException {
        this.byteBuffer.rewind();
        final int read = this.channel.read(this.byteBuffer);
        this.bufferPos = 0;
        this.bufferLimit = Math.max(read, 0);
        return this.bufferLimit > 0;
    }
    
    private boolean bufferEmpty() {
        return this.bufferPos >= this.bufferLimit;
    }
    
    @Override
    public void setByteOrder(final ByteOrder byteOrder) {
        super.setByteOrder(byteOrder);
        this.integralCache.order(byteOrder);
    }
    
    @Override
    public int read() throws IOException {
        this.checkClosed();
        if (this.bufferEmpty() && !this.fillBuffer()) {
            return -1;
        }
        this.bitOffset = 0;
        ++this.streamPos;
        return this.buffer[this.bufferPos++] & 0xFF;
    }
    
    @Override
    public int read(final byte[] array, final int n, final int n2) throws IOException {
        this.checkClosed();
        this.bitOffset = 0;
        if (this.bufferEmpty()) {
            if (n2 >= this.buffer.length) {
                return this.readDirect(array, n, n2);
            }
            if (!this.fillBuffer()) {
                return -1;
            }
        }
        final int buffered = this.readBuffered(array, n, n2);
        if (n2 > buffered) {
            return buffered + Math.max(0, this.readDirect(array, n + buffered, n2 - buffered));
        }
        return buffered;
    }
    
    private int readDirect(final byte[] array, final int offset, final int length) throws IOException {
        this.bufferLimit = 0;
        final ByteBuffer wrap = ByteBuffer.wrap(array, offset, length);
        int n = 0;
        while (wrap.hasRemaining()) {
            final int read = this.channel.read(wrap);
            if (read == -1) {
                if (n == 0) {
                    return -1;
                }
                break;
            }
            else {
                n += read;
            }
        }
        this.streamPos += n;
        return n;
    }
    
    private int readBuffered(final byte[] array, final int n, final int b) {
        final int min = Math.min(this.bufferLimit - this.bufferPos, b);
        if (min > 0) {
            System.arraycopy(this.buffer, this.bufferPos, array, n, min);
            this.bufferPos += min;
            this.streamPos += min;
        }
        return min;
    }
    
    @Override
    public long length() {
        try {
            this.checkClosed();
            return this.channel.size();
        }
        catch (final IOException ex) {
            return -1L;
        }
    }
    
    @Override
    public void close() throws IOException {
        super.close();
        this.buffer = null;
        this.byteBuffer = null;
        this.channel = null;
        try {
            this.closeable.close();
        }
        finally {
            this.closeable = null;
        }
    }
    
    @Override
    public short readShort() throws IOException {
        this.readFully(this.integralCacheArray, 0, 2);
        return this.integralCache.getShort(0);
    }
    
    @Override
    public int readInt() throws IOException {
        this.readFully(this.integralCacheArray, 0, 4);
        return this.integralCache.getInt(0);
    }
    
    @Override
    public long readLong() throws IOException {
        this.readFully(this.integralCacheArray, 0, 8);
        return this.integralCache.getLong(0);
    }
    
    @Override
    public void seek(final long streamPos) throws IOException {
        this.checkClosed();
        if (streamPos < this.flushedPos) {
            throw new IndexOutOfBoundsException("position < flushedPos!");
        }
        this.bitOffset = 0;
        if (this.streamPos == streamPos) {
            return;
        }
        final long n = this.bufferPos + streamPos - this.streamPos;
        if (n >= 0L && n < this.bufferLimit) {
            this.bufferPos = (int)n;
        }
        else {
            this.bufferLimit = 0;
            this.channel.position(streamPos);
        }
        this.streamPos = streamPos;
    }
    
    @Override
    public void flushBefore(final long pos) throws IOException {
        super.flushBefore(pos);
        if (this.channel instanceof Cache) {
            ((Cache)this.channel).flushBefore(pos);
        }
    }
    
    static {
        CLOSEABLE_STUB = new Closeable() {
            @Override
            public void close() {
            }
        };
    }
}
