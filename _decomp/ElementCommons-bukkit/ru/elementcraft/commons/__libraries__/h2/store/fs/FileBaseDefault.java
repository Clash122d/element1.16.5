// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs;

import java.nio.channels.SeekableByteChannel;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.io.IOException;

public abstract class FileBaseDefault extends FileBase
{
    private long position;
    
    public FileBaseDefault() {
        this.position = 0L;
    }
    
    @Override
    public final synchronized long position() throws IOException {
        return this.position;
    }
    
    @Override
    public final synchronized FileChannel position(final long position) throws IOException {
        if (position < 0L) {
            throw new IllegalArgumentException();
        }
        this.position = position;
        return this;
    }
    
    @Override
    public final synchronized int read(final ByteBuffer byteBuffer) throws IOException {
        final int read = this.read(byteBuffer, this.position);
        if (read > 0) {
            this.position += read;
        }
        return read;
    }
    
    @Override
    public final synchronized int write(final ByteBuffer byteBuffer) throws IOException {
        final int write = this.write(byteBuffer, this.position);
        if (write > 0) {
            this.position += write;
        }
        return write;
    }
    
    @Override
    public final synchronized FileChannel truncate(final long position) throws IOException {
        this.implTruncate(position);
        if (position < this.position) {
            this.position = position;
        }
        return this;
    }
    
    protected abstract void implTruncate(final long p0) throws IOException;
}
