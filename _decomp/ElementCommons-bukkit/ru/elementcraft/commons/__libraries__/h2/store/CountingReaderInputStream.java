// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import java.io.IOException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetEncoder;
import java.nio.CharBuffer;
import java.io.Reader;
import java.io.InputStream;

public class CountingReaderInputStream extends InputStream
{
    private final Reader reader;
    private final CharBuffer charBuffer;
    private final CharsetEncoder encoder;
    private ByteBuffer byteBuffer;
    private long length;
    private long remaining;
    
    public CountingReaderInputStream(final Reader reader, final long remaining) {
        this.charBuffer = CharBuffer.allocate(4096);
        this.encoder = StandardCharsets.UTF_8.newEncoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
        this.byteBuffer = ByteBuffer.allocate(0);
        this.reader = reader;
        this.remaining = remaining;
    }
    
    @Override
    public int read(final byte[] dst, final int offset, int min) throws IOException {
        if (!this.fetch()) {
            return -1;
        }
        min = Math.min(min, this.byteBuffer.remaining());
        this.byteBuffer.get(dst, offset, min);
        return min;
    }
    
    @Override
    public int read() throws IOException {
        if (!this.fetch()) {
            return -1;
        }
        return this.byteBuffer.get() & 0xFF;
    }
    
    private boolean fetch() throws IOException {
        if (this.byteBuffer != null && this.byteBuffer.remaining() == 0) {
            this.fillBuffer();
        }
        return this.byteBuffer != null;
    }
    
    private void fillBuffer() throws IOException {
        int read = (int)Math.min(this.charBuffer.capacity() - this.charBuffer.position(), this.remaining);
        if (read > 0) {
            read = this.reader.read(this.charBuffer.array(), this.charBuffer.position(), read);
        }
        if (read > 0) {
            this.remaining -= read;
        }
        else {
            read = 0;
            this.remaining = 0L;
        }
        this.length += read;
        this.charBuffer.limit();
        this.charBuffer.rewind();
        this.byteBuffer = ByteBuffer.allocate(4096);
        final boolean endOfInput = this.remaining == 0L;
        this.encoder.encode(this.charBuffer, this.byteBuffer, endOfInput);
        if (endOfInput && this.byteBuffer.position() == 0) {
            this.byteBuffer = null;
            return;
        }
        this.byteBuffer.flip();
        this.charBuffer.compact();
        this.charBuffer.flip();
        this.charBuffer.position();
    }
    
    public long getLength() {
        return this.length;
    }
    
    @Override
    public void close() throws IOException {
        this.reader.close();
    }
}
