// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs;

import java.nio.channels.WritableByteChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileLock;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

public abstract class FileBase extends FileChannel
{
    @Override
    public synchronized int read(final ByteBuffer byteBuffer, final long n) throws IOException {
        final long position = this.position();
        this.position(n);
        final int read = this.read(byteBuffer);
        this.position(position);
        return read;
    }
    
    @Override
    public synchronized int write(final ByteBuffer byteBuffer, final long n) throws IOException {
        final long position = this.position();
        this.position(n);
        final int write = this.write(byteBuffer);
        this.position(position);
        return write;
    }
    
    @Override
    public void force(final boolean b) throws IOException {
    }
    
    @Override
    protected void implCloseChannel() throws IOException {
    }
    
    @Override
    public FileLock lock(final long n, final long n2, final boolean b) throws IOException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public MappedByteBuffer map(final MapMode mapMode, final long n, final long n2) throws IOException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public long read(final ByteBuffer[] array, final int n, final int n2) throws IOException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public long transferFrom(final ReadableByteChannel readableByteChannel, final long n, final long n2) throws IOException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public long transferTo(final long n, final long n2, final WritableByteChannel writableByteChannel) throws IOException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public FileLock tryLock(final long n, final long n2, final boolean b) throws IOException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public long write(final ByteBuffer[] array, final int n, final int n2) throws IOException {
        throw new UnsupportedOperationException();
    }
}
