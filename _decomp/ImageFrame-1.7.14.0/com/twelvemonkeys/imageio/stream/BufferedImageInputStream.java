// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.io.EOFException;
import java.nio.ByteOrder;
import com.twelvemonkeys.lang.Validate;
import java.io.IOException;
import java.nio.ByteBuffer;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.stream.ImageInputStreamImpl;

@Deprecated
public final class BufferedImageInputStream extends ImageInputStreamImpl implements ImageInputStream
{
    static final int DEFAULT_BUFFER_SIZE = 8192;
    private ImageInputStream stream;
    private ByteBuffer buffer;
    private final ByteBuffer integralCache;
    private final byte[] integralCacheArray;
    
    public BufferedImageInputStream(final ImageInputStream imageInputStream) throws IOException {
        this(imageInputStream, 8192);
    }
    
    private BufferedImageInputStream(final ImageInputStream imageInputStream, final int capacity) throws IOException {
        this.integralCache = ByteBuffer.allocate(8);
        this.integralCacheArray = this.integralCache.array();
        this.stream = Validate.notNull(imageInputStream, "stream");
        this.streamPos = imageInputStream.getStreamPosition();
        (this.buffer = ByteBuffer.allocate(capacity)).limit();
    }
    
    private void fillBuffer() throws IOException {
        this.buffer.clear();
        final int read = this.stream.read(this.buffer.array(), 0, this.buffer.capacity());
        if (read >= 0) {
            this.buffer.position();
            this.buffer.flip();
        }
        else {
            this.buffer.limit();
        }
    }
    
    @Override
    public void setByteOrder(final ByteOrder byteOrder) {
        super.setByteOrder(byteOrder);
        this.integralCache.order(byteOrder);
    }
    
    @Override
    public int read() throws IOException {
        this.checkClosed();
        if (!this.buffer.hasRemaining()) {
            this.fillBuffer();
            if (!this.buffer.hasRemaining()) {
                return -1;
            }
        }
        this.bitOffset = 0;
        ++this.streamPos;
        return this.buffer.get() & 0xFF;
    }
    
    @Override
    public int read(final byte[] array, final int n, final int n2) throws IOException {
        this.checkClosed();
        this.bitOffset = 0;
        if (!this.buffer.hasRemaining()) {
            if (n2 >= this.buffer.capacity()) {
                return this.readDirect(array, n, n2);
            }
            this.fillBuffer();
        }
        return this.readBuffered(array, n, n2);
    }
    
    private int readDirect(final byte[] array, final int n, final int n2) throws IOException {
        this.buffer.limit();
        final int read = this.stream.read(array, n, n2);
        if (read > 0) {
            this.streamPos += read;
        }
        return read;
    }
    
    private int readBuffered(final byte[] array, final int n, final int b) {
        if (!this.buffer.hasRemaining()) {
            return -1;
        }
        final int min = Math.min(this.buffer.remaining(), b);
        if (min > 0) {
            final int position = this.buffer.position();
            System.arraycopy(this.buffer.array(), position, array, n, min);
            this.buffer.position();
        }
        this.streamPos += min;
        return min;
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
    public int readBit() throws IOException {
        this.checkClosed();
        if (!this.buffer.hasRemaining()) {
            this.fillBuffer();
            if (!this.buffer.hasRemaining()) {
                throw new EOFException();
            }
        }
        final int bitOffset = this.bitOffset + 1 & 0x7;
        int n = this.buffer.get() & 0xFF;
        if (bitOffset != 0) {
            this.buffer.position();
            n >>= 8 - bitOffset;
        }
        else {
            ++this.streamPos;
        }
        this.bitOffset = bitOffset;
        return n & 0x1;
    }
    
    @Override
    public long readBits(final int n) throws IOException {
        this.checkClosed();
        if (n < 0 || n > 64) {
            throw new IllegalArgumentException();
        }
        if (n == 0) {
            return 0L;
        }
        int i = n + this.bitOffset;
        final int bitOffset = this.bitOffset + n & 0x7;
        long n2 = 0L;
        while (i > 0) {
            if (!this.buffer.hasRemaining()) {
                this.fillBuffer();
                if (!this.buffer.hasRemaining()) {
                    throw new EOFException();
                }
            }
            final int n3 = this.buffer.get() & 0xFF;
            ++this.streamPos;
            n2 = (n2 << 8 | (long)n3);
            i -= 8;
        }
        if (bitOffset != 0) {
            this.buffer.position();
            --this.streamPos;
        }
        this.bitOffset = bitOffset;
        return n2 >>> -i & -1L >>> 64 - n;
    }
    
    @Override
    public void seek(final long streamPos) throws IOException {
        this.checkClosed();
        this.bitOffset = 0;
        if (this.streamPos == streamPos) {
            return;
        }
        final long n = this.buffer.position() + streamPos - this.streamPos;
        if (n >= 0L && n <= this.buffer.limit()) {
            this.buffer.position();
        }
        else {
            this.buffer.limit();
            this.stream.seek(streamPos);
        }
        this.streamPos = streamPos;
    }
    
    @Override
    public void flushBefore(final long n) throws IOException {
        this.checkClosed();
        this.stream.flushBefore(n);
    }
    
    @Override
    public long getFlushedPosition() {
        return this.stream.getFlushedPosition();
    }
    
    @Override
    public boolean isCached() {
        return this.stream.isCached();
    }
    
    @Override
    public boolean isCachedMemory() {
        return this.stream.isCachedMemory();
    }
    
    @Override
    public boolean isCachedFile() {
        return this.stream.isCachedFile();
    }
    
    @Override
    public void close() throws IOException {
        if (this.stream != null) {
            this.stream = null;
            this.buffer = null;
        }
        super.close();
    }
    
    @Override
    protected void finalize() throws Throwable {
        super.finalize();
    }
    
    @Override
    public long length() {
        try {
            return this.stream.length();
        }
        catch (final IOException ex) {
            return -1L;
        }
    }
}
