// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.nio.channels.NonWritableChannelException;
import java.nio.channels.SeekableByteChannel;
import java.nio.ByteBuffer;
import java.io.IOException;
import java.util.ArrayList;
import java.nio.channels.Channels;
import com.twelvemonkeys.lang.Validate;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.util.List;

final class MemoryCache implements Cache
{
    static final int BLOCK_SIZE = 8192;
    private static final byte[] NULL_BLOCK;
    private final List<byte[]> cache;
    private final ReadableByteChannel channel;
    private int maxBlock;
    private long length;
    private long position;
    private long start;
    
    MemoryCache(final InputStream inputStream) {
        this(Channels.newChannel(Validate.notNull(inputStream, "stream")));
    }
    
    public MemoryCache(final ReadableByteChannel readableByteChannel) {
        this.cache = new ArrayList<byte[]>();
        this.maxBlock = Integer.MAX_VALUE;
        this.channel = Validate.notNull(readableByteChannel, "channel");
    }
    
    byte[] fetchBlock() throws IOException {
        final long n = this.position / 8192L;
        if (n >= 2147483647L) {
            throw new IOException("Memory cache max size exceeded");
        }
        if (n > this.maxBlock) {
            return MemoryCache.NULL_BLOCK;
        }
        while (n >= this.cache.size()) {
            byte[] array;
            try {
                array = new byte[8192];
            }
            catch (final OutOfMemoryError outOfMemoryError) {
                throw new IOException("No more memory for cache: " + this.cache.size() * 8192);
            }
            this.cache.add(array);
            final int block = this.readBlock(array);
            this.length += block;
            if (block < 8192) {
                this.maxBlock = (int)n;
                return array;
            }
        }
        return this.cache.get((int)n);
    }
    
    private int readBlock(final byte[] array) throws IOException {
        final ByteBuffer wrap = ByteBuffer.wrap(array);
        while (wrap.hasRemaining() && this.channel.read(wrap) != -1) {}
        return wrap.position();
    }
    
    @Override
    public boolean isOpen() {
        return this.channel.isOpen();
    }
    
    @Override
    public void close() throws IOException {
        this.cache.clear();
    }
    
    @Override
    public int read(final ByteBuffer byteBuffer) throws IOException {
        final byte[] fetchBlock = this.fetchBlock();
        if (this.position >= this.length) {
            return -1;
        }
        final int offset = (int)(this.position % 8192L);
        final int min = Math.min(byteBuffer.remaining(), (int)Math.min(8192 - offset, this.length - this.position));
        byteBuffer.put(fetchBlock, offset, min);
        this.position += min;
        return min;
    }
    
    @Override
    public long position() throws IOException {
        return this.position;
    }
    
    @Override
    public SeekableByteChannel position(final long position) throws IOException {
        if (position < this.start) {
            throw new IOException("Seek before flush position");
        }
        this.position = position;
        return this;
    }
    
    @Override
    public long size() throws IOException {
        return -1L;
    }
    
    @Override
    public int write(final ByteBuffer byteBuffer) {
        throw new NonWritableChannelException();
    }
    
    @Override
    public SeekableByteChannel truncate(final long n) {
        throw new NonWritableChannelException();
    }
    
    @Override
    public void flushBefore(final long start) {
        if (start < this.start) {
            throw new IndexOutOfBoundsException("pos < flushed position");
        }
        if (start > this.position) {
            throw new IndexOutOfBoundsException("pos > current position");
        }
        for (int n = (int)(start / 8192L), i = 0; i < n; ++i) {
            this.cache.set(i, null);
        }
        this.start = start;
    }
    
    static {
        NULL_BLOCK = new byte[0];
    }
}
