// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io;

import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.io.InputStream;

public class ByteBufferInputStream extends InputStream
{
    private ByteBuffer byteBuffer;
    
    public ByteBufferInputStream() {
    }
    
    public ByteBufferInputStream(final int bufferSize) {
        this(ByteBuffer.allocate(bufferSize));
        this.flipBuffer(this.byteBuffer);
    }
    
    public ByteBufferInputStream(final ByteBuffer byteBuffer) {
        this.byteBuffer = byteBuffer;
    }
    
    public ByteBuffer getByteBuffer() {
        return this.byteBuffer;
    }
    
    public void setByteBuffer(final ByteBuffer byteBuffer) {
        this.byteBuffer = byteBuffer;
    }
    
    @Override
    public int read() throws IOException {
        if (!this.byteBuffer.hasRemaining()) {
            return -1;
        }
        return this.byteBuffer.get() & 0xFF;
    }
    
    @Override
    public int read(final byte[] bytes, final int offset, final int length) throws IOException {
        if (length == 0) {
            return 0;
        }
        final int count = Math.min(this.byteBuffer.remaining(), length);
        if (count == 0) {
            return -1;
        }
        this.byteBuffer.get(bytes, offset, count);
        return count;
    }
    
    @Override
    public int available() throws IOException {
        return this.byteBuffer.remaining();
    }
    
    private void flipBuffer(final Buffer buffer) {
        buffer.flip();
    }
}
