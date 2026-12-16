// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs;

import java.nio.channels.SeekableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileLock;
import java.io.IOException;
import java.nio.channels.FileChannel;

public class FakeFileChannel extends FileChannel
{
    public static final FakeFileChannel INSTANCE;
    
    private FakeFileChannel() {
    }
    
    @Override
    protected void implCloseChannel() throws IOException {
        throw new IOException();
    }
    
    @Override
    public FileLock lock(final long n, final long n2, final boolean b) throws IOException {
        throw new IOException();
    }
    
    @Override
    public MappedByteBuffer map(final MapMode mapMode, final long n, final long n2) throws IOException {
        throw new IOException();
    }
    
    @Override
    public long position() throws IOException {
        throw new IOException();
    }
    
    @Override
    public FileChannel position(final long n) throws IOException {
        throw new IOException();
    }
    
    @Override
    public int read(final ByteBuffer byteBuffer) throws IOException {
        throw new IOException();
    }
    
    @Override
    public int read(final ByteBuffer byteBuffer, final long n) throws IOException {
        throw new IOException();
    }
    
    @Override
    public long read(final ByteBuffer[] array, final int n, final int n2) throws IOException {
        throw new IOException();
    }
    
    @Override
    public long size() throws IOException {
        throw new IOException();
    }
    
    @Override
    public long transferFrom(final ReadableByteChannel readableByteChannel, final long n, final long n2) throws IOException {
        throw new IOException();
    }
    
    @Override
    public long transferTo(final long n, final long n2, final WritableByteChannel writableByteChannel) throws IOException {
        throw new IOException();
    }
    
    @Override
    public FileChannel truncate(final long n) throws IOException {
        throw new IOException();
    }
    
    @Override
    public FileLock tryLock(final long n, final long n2, final boolean b) throws IOException {
        throw new IOException();
    }
    
    @Override
    public int write(final ByteBuffer byteBuffer) throws IOException {
        throw new IOException();
    }
    
    @Override
    public int write(final ByteBuffer byteBuffer, final long n) throws IOException {
        throw new IOException();
    }
    
    @Override
    public long write(final ByteBuffer[] array, final int n, final int n2) throws IOException {
        throw new IOException();
    }
    
    @Override
    public void force(final boolean b) throws IOException {
        throw new IOException();
    }
    
    static {
        INSTANCE = new FakeFileChannel();
    }
}
