// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io.enc;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.io.FilterOutputStream;

public final class EncoderStream extends FilterOutputStream
{
    private final Encoder encoder;
    private final boolean flushOnWrite;
    private final ByteBuffer buffer;
    
    public EncoderStream(final OutputStream outputStream, final Encoder encoder) {
        this(outputStream, encoder, false);
    }
    
    public EncoderStream(final OutputStream out, final Encoder encoder, final boolean flushOnWrite) {
        super(out);
        this.encoder = encoder;
        this.flushOnWrite = flushOnWrite;
        this.buffer = ByteBuffer.allocate(1024);
    }
    
    @Override
    public void close() throws IOException {
        this.flush();
        super.close();
    }
    
    @Override
    public void flush() throws IOException {
        this.encodeBuffer();
        super.flush();
    }
    
    private void encodeBuffer() throws IOException {
        if (this.buffer.position() != 0) {
            this.buffer.flip();
            this.encoder.encode(this.out, this.buffer);
            this.buffer.clear();
        }
    }
    
    @Override
    public void write(final byte[] array) throws IOException {
        this.write(array, 0, array.length);
    }
    
    @Override
    public void write(final byte[] array, final int n, final int n2) throws IOException {
        if (!this.flushOnWrite && n2 < this.buffer.remaining()) {
            this.buffer.put(array, n, n2);
        }
        else {
            this.encodeBuffer();
            this.encoder.encode(this.out, ByteBuffer.wrap(array, n, n2));
        }
    }
    
    @Override
    public void write(final int n) throws IOException {
        if (!this.buffer.hasRemaining()) {
            this.encodeBuffer();
        }
        this.buffer.put((byte)n);
    }
}
