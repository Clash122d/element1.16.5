// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.niomapped;

import java.nio.channels.FileLock;
import java.nio.channels.NonWritableChannelException;
import java.nio.BufferUnderflowException;
import java.io.EOFException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.h2.util.MemoryUnmapper;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.nio.file.Paths;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileBaseDefault;

class FileNioMapped extends FileBaseDefault
{
    private static final int GC_TIMEOUT_MS = 10000;
    private final String name;
    private final MapMode mode;
    private FileChannel channel;
    private MappedByteBuffer mapped;
    private long fileLength;
    
    FileNioMapped(final String s, final String anObject) throws IOException {
        if ("r".equals(anObject)) {
            this.mode = MapMode.READ_ONLY;
        }
        else {
            this.mode = MapMode.READ_WRITE;
        }
        this.name = s;
        this.channel = FileChannel.open(Paths.get(s, new String[0]), FileUtils.modeToOptions(anObject), FileUtils.NO_ATTRIBUTES);
        this.reMap();
    }
    
    private void unMap() throws IOException {
        if (this.mapped == null) {
            return;
        }
        this.mapped.force();
        if (SysProperties.NIO_CLEANER_HACK && MemoryUnmapper.unmap(this.mapped)) {
            this.mapped = null;
            return;
        }
        final WeakReference weakReference = new WeakReference((T)this.mapped);
        this.mapped = null;
        final long n = System.nanoTime() + 10000000000L;
        while (weakReference.get() != null) {
            if (System.nanoTime() - n > 0L) {
                throw new IOException("Timeout (10000 ms) reached while trying to GC mapped buffer");
            }
            System.gc();
            Thread.yield();
        }
    }
    
    private void reMap() throws IOException {
        if (this.mapped != null) {
            this.unMap();
        }
        checkFileSizeLimit(this.fileLength = this.channel.size());
        this.mapped = this.channel.map(this.mode, 0L, this.fileLength);
        final int limit = this.mapped.limit();
        final int capacity = this.mapped.capacity();
        if (limit < this.fileLength || capacity < this.fileLength) {
            throw new IOException("Unable to map: length=" + limit + " capacity=" + capacity + " length=" + this.fileLength);
        }
        if (SysProperties.NIO_LOAD_MAPPED) {
            this.mapped.load();
        }
    }
    
    private static void checkFileSizeLimit(final long n) throws IOException {
        if (n > 2147483647L) {
            throw new IOException("File over 2GB is not supported yet when using this file system");
        }
    }
    
    public void implCloseChannel() throws IOException {
        if (this.channel != null) {
            this.unMap();
            this.channel.close();
            this.channel = null;
        }
    }
    
    @Override
    public String toString() {
        return "nioMapped:" + this.name;
    }
    
    @Override
    public synchronized long size() throws IOException {
        return this.fileLength;
    }
    
    @Override
    public synchronized int read(final ByteBuffer byteBuffer, long n) throws IOException {
        checkFileSizeLimit(n);
        try {
            final int remaining = byteBuffer.remaining();
            if (remaining == 0) {
                return 0;
            }
            final int length = (int)Math.min(remaining, this.fileLength - n);
            if (length <= 0) {
                return -1;
            }
            this.mapped.position();
            this.mapped.get(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), length);
            byteBuffer.position();
            n += length;
            return length;
        }
        catch (final IllegalArgumentException | BufferUnderflowException cause) {
            final EOFException ex = new EOFException("EOF");
            ex.initCause((Throwable)cause);
            throw ex;
        }
    }
    
    @Override
    protected void implTruncate(final long fileLength) throws IOException {
        if (this.mode == MapMode.READ_ONLY) {
            throw new NonWritableChannelException();
        }
        if (fileLength < this.size()) {
            this.setFileLength(fileLength);
        }
    }
    
    public synchronized void setFileLength(final long n) throws IOException {
        if (this.mode == MapMode.READ_ONLY) {
            throw new NonWritableChannelException();
        }
        checkFileSizeLimit(n);
        this.unMap();
        int n2 = 0;
        while (true) {
            try {
                if (this.channel.size() >= n) {
                    this.channel.truncate(n);
                }
                else {
                    this.channel.write(ByteBuffer.wrap(new byte[1]), n - 1L);
                }
            }
            catch (final IOException ex) {
                if (n2 > 16 || !ex.toString().contains("user-mapped section open")) {
                    throw ex;
                }
                System.gc();
                ++n2;
                continue;
            }
            break;
        }
        this.reMap();
    }
    
    @Override
    public void force(final boolean b) throws IOException {
        this.mapped.force();
        this.channel.force(b);
    }
    
    @Override
    public synchronized int write(final ByteBuffer src, final long n) throws IOException {
        checkFileSizeLimit(n);
        final int remaining = src.remaining();
        if (this.mapped.capacity() < n + remaining) {
            this.setFileLength(n + remaining);
        }
        this.mapped.position();
        this.mapped.put(src);
        return remaining;
    }
    
    @Override
    public synchronized FileLock tryLock(final long n, final long n2, final boolean b) throws IOException {
        return this.channel.tryLock(n, n2, b);
    }
}
