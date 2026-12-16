// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.rec;

import java.nio.channels.SeekableByteChannel;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.nio.ByteBuffer;
import java.io.IOException;
import java.nio.channels.FileChannel;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileBase;

class FileRec extends FileBase
{
    private final FilePathRec rec;
    private final FileChannel channel;
    private final String name;
    
    FileRec(final FilePathRec rec, final FileChannel channel, final String name) {
        this.rec = rec;
        this.channel = channel;
        this.name = name;
    }
    
    public void implCloseChannel() throws IOException {
        this.channel.close();
    }
    
    @Override
    public long position() throws IOException {
        return this.channel.position();
    }
    
    @Override
    public long size() throws IOException {
        return this.channel.size();
    }
    
    @Override
    public int read(final ByteBuffer byteBuffer) throws IOException {
        return this.channel.read(byteBuffer);
    }
    
    @Override
    public int read(final ByteBuffer byteBuffer, final long n) throws IOException {
        return this.channel.read(byteBuffer, n);
    }
    
    @Override
    public FileChannel position(final long n) throws IOException {
        this.channel.position(n);
        return this;
    }
    
    @Override
    public FileChannel truncate(final long n) throws IOException {
        this.rec.log(7, this.name, null, n);
        this.channel.truncate(n);
        return this;
    }
    
    @Override
    public void force(final boolean b) throws IOException {
        this.channel.force(b);
    }
    
    @Override
    public int write(final ByteBuffer byteBuffer) throws IOException {
        byte[] original = byteBuffer.array();
        final int remaining = byteBuffer.remaining();
        if (byteBuffer.position() != 0 || remaining != original.length) {
            final int from = byteBuffer.arrayOffset() + byteBuffer.position();
            original = Arrays.copyOfRange(original, from, from + remaining);
        }
        final int write = this.channel.write(byteBuffer);
        this.rec.log(8, this.name, original, this.channel.position());
        return write;
    }
    
    @Override
    public int write(final ByteBuffer byteBuffer, final long n) throws IOException {
        byte[] original = byteBuffer.array();
        final int remaining = byteBuffer.remaining();
        if (byteBuffer.position() != 0 || remaining != original.length) {
            final int from = byteBuffer.arrayOffset() + byteBuffer.position();
            original = Arrays.copyOfRange(original, from, from + remaining);
        }
        final int write = this.channel.write(byteBuffer, n);
        this.rec.log(8, this.name, original, n);
        return write;
    }
    
    @Override
    public synchronized FileLock tryLock(final long n, final long n2, final boolean b) throws IOException {
        return this.channel.tryLock(n, n2, b);
    }
    
    @Override
    public String toString() {
        return this.name;
    }
}
