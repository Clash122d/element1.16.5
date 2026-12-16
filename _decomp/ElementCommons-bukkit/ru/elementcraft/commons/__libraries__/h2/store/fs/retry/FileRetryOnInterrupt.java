// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.retry;

import java.nio.channels.SeekableByteChannel;
import java.nio.ByteBuffer;
import java.nio.channels.FileLock;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.ClosedByInterruptException;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.io.IOException;
import java.nio.channels.FileChannel;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileBase;

class FileRetryOnInterrupt extends FileBase
{
    private final String fileName;
    private final String mode;
    private FileChannel channel;
    private FileLockRetry lock;
    
    FileRetryOnInterrupt(final String fileName, final String mode) throws IOException {
        this.fileName = fileName;
        this.mode = mode;
        this.open();
    }
    
    private void open() throws IOException {
        this.channel = FileUtils.open(this.fileName, this.mode);
    }
    
    private void reopen(final int n, final IOException ex) throws IOException {
        if (n > 20) {
            throw ex;
        }
        if (!(ex instanceof ClosedByInterruptException) && !(ex instanceof ClosedChannelException)) {
            throw ex;
        }
        Thread.interrupted();
        final FileChannel channel = this.channel;
        synchronized (this) {
            if (channel == this.channel) {
                this.open();
                this.reLock();
            }
        }
    }
    
    private void reLock() throws IOException {
        if (this.lock == null) {
            return;
        }
        try {
            this.lock.base.release();
        }
        catch (final IOException ex) {}
        final FileLock tryLock = this.channel.tryLock(this.lock.position(), this.lock.size(), this.lock.isShared());
        if (tryLock == null) {
            throw new IOException("Re-locking failed");
        }
        this.lock.base = tryLock;
    }
    
    public void implCloseChannel() throws IOException {
        try {
            this.channel.close();
        }
        catch (final IOException ex) {}
    }
    
    @Override
    public long position() throws IOException {
        int n = 0;
        try {
            return this.channel.position();
        }
        catch (final IOException ex) {
            this.reopen(n, ex);
            ++n;
            return this.channel.position();
        }
    }
    
    @Override
    public long size() throws IOException {
        int n = 0;
        try {
            return this.channel.size();
        }
        catch (final IOException ex) {
            this.reopen(n, ex);
            ++n;
            return this.channel.size();
        }
    }
    
    @Override
    public int read(final ByteBuffer byteBuffer) throws IOException {
        final long position = this.position();
        int n = 0;
        try {
            return this.channel.read(byteBuffer);
        }
        catch (final IOException ex) {
            this.reopen(n, ex);
            this.position(position);
            ++n;
            return this.channel.read(byteBuffer);
        }
    }
    
    @Override
    public int read(final ByteBuffer byteBuffer, final long n) throws IOException {
        int n2 = 0;
        try {
            return this.channel.read(byteBuffer, n);
        }
        catch (final IOException ex) {
            this.reopen(n2, ex);
            ++n2;
            return this.channel.read(byteBuffer, n);
        }
    }
    
    @Override
    public FileChannel position(final long n) throws IOException {
        int n2 = 0;
        while (true) {
            try {
                this.channel.position(n);
                return this;
            }
            catch (final IOException ex) {
                this.reopen(n2, ex);
                ++n2;
                continue;
            }
            break;
        }
    }
    
    @Override
    public FileChannel truncate(final long n) throws IOException {
        int n2 = 0;
        while (true) {
            try {
                this.channel.truncate(n);
                return this;
            }
            catch (final IOException ex) {
                this.reopen(n2, ex);
                ++n2;
                continue;
            }
            break;
        }
    }
    
    @Override
    public void force(final boolean b) throws IOException {
        int n = 0;
        while (true) {
            try {
                this.channel.force(b);
            }
            catch (final IOException ex) {
                this.reopen(n, ex);
                ++n;
                continue;
            }
            break;
        }
    }
    
    @Override
    public int write(final ByteBuffer byteBuffer) throws IOException {
        final long position = this.position();
        int n = 0;
        try {
            return this.channel.write(byteBuffer);
        }
        catch (final IOException ex) {
            this.reopen(n, ex);
            this.position(position);
            ++n;
            return this.channel.write(byteBuffer);
        }
    }
    
    @Override
    public int write(final ByteBuffer byteBuffer, final long n) throws IOException {
        int n2 = 0;
        try {
            return this.channel.write(byteBuffer, n);
        }
        catch (final IOException ex) {
            this.reopen(n2, ex);
            ++n2;
            return this.channel.write(byteBuffer, n);
        }
    }
    
    @Override
    public synchronized FileLock tryLock(final long n, final long n2, final boolean b) throws IOException {
        final FileLock tryLock = this.channel.tryLock(n, n2, b);
        if (tryLock == null) {
            return null;
        }
        return this.lock = new FileLockRetry(tryLock, this);
    }
    
    @Override
    public String toString() {
        return "retry:" + this.fileName;
    }
    
    static class FileLockRetry extends FileLock
    {
        FileLock base;
        
        protected FileLockRetry(final FileLock base, final FileChannel channel) {
            super(channel, base.position(), base.size(), base.isShared());
            this.base = base;
        }
        
        @Override
        public boolean isValid() {
            return this.base.isValid();
        }
        
        @Override
        public void release() throws IOException {
            this.base.release();
        }
    }
}
