// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.mem;

import java.nio.channels.FileChannel;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FakeFileChannel;
import java.nio.channels.FileLock;
import java.nio.ByteBuffer;
import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.NonWritableChannelException;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileBaseDefault;

class FileMem extends FileBaseDefault
{
    final FileMemData data;
    private final boolean readOnly;
    private volatile boolean closed;
    
    FileMem(final FileMemData data, final boolean readOnly) {
        this.data = data;
        this.readOnly = readOnly;
    }
    
    @Override
    public long size() {
        return this.data.length();
    }
    
    @Override
    protected void implTruncate(final long n) throws IOException {
        if (this.readOnly) {
            throw new NonWritableChannelException();
        }
        if (this.closed) {
            throw new ClosedChannelException();
        }
        if (n < this.size()) {
            this.data.touch(this.readOnly);
            this.data.truncate(n);
        }
    }
    
    @Override
    public int write(final ByteBuffer byteBuffer, final long n) throws IOException {
        if (this.closed) {
            throw new ClosedChannelException();
        }
        if (this.readOnly) {
            throw new NonWritableChannelException();
        }
        final int remaining = byteBuffer.remaining();
        if (remaining == 0) {
            return 0;
        }
        this.data.touch(this.readOnly);
        this.data.readWrite(n, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), remaining, true);
        byteBuffer.position();
        return remaining;
    }
    
    @Override
    public int read(final ByteBuffer byteBuffer, final long n) throws IOException {
        if (this.closed) {
            throw new ClosedChannelException();
        }
        final int remaining = byteBuffer.remaining();
        if (remaining == 0) {
            return 0;
        }
        final int n2 = (int)(this.data.readWrite(n, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), remaining, false) - n);
        if (n2 <= 0) {
            return -1;
        }
        byteBuffer.position();
        return n2;
    }
    
    public void implCloseChannel() throws IOException {
        this.closed = true;
    }
    
    @Override
    public void force(final boolean b) throws IOException {
    }
    
    @Override
    public FileLock tryLock(final long n, final long n2, final boolean b) throws IOException {
        if (this.closed) {
            throw new ClosedChannelException();
        }
        if (b) {
            if (!this.data.lockShared()) {
                return null;
            }
        }
        else if (!this.data.lockExclusive()) {
            return null;
        }
        return new FileLock(FakeFileChannel.INSTANCE, n, n2, b) {
            @Override
            public boolean isValid() {
                return true;
            }
            
            @Override
            public void release() throws IOException {
                FileMem.this.data.unlock();
            }
        };
    }
    
    @Override
    public String toString() {
        return this.closed ? "<closed>" : this.data.getName();
    }
}
