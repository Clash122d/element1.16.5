// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.split;

import java.nio.channels.FileLock;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.nio.ByteBuffer;
import java.io.IOException;
import java.nio.channels.FileChannel;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileBaseDefault;

class FileSplit extends FileBaseDefault
{
    private final FilePathSplit filePath;
    private final String mode;
    private final long maxLength;
    private FileChannel[] list;
    private volatile long length;
    
    FileSplit(final FilePathSplit filePath, final String mode, final FileChannel[] list, final long length, final long maxLength) {
        this.filePath = filePath;
        this.mode = mode;
        this.list = list;
        this.length = length;
        this.maxLength = maxLength;
    }
    
    public synchronized void implCloseChannel() throws IOException {
        final FileChannel[] list = this.list;
        for (int length = list.length, i = 0; i < length; ++i) {
            list[i].close();
        }
    }
    
    @Override
    public long size() {
        return this.length;
    }
    
    @Override
    public synchronized int read(final ByteBuffer byteBuffer, final long n) throws IOException {
        final int remaining = byteBuffer.remaining();
        if (remaining == 0) {
            return 0;
        }
        final int n2 = (int)Math.min(remaining, this.length - n);
        if (n2 <= 0) {
            return -1;
        }
        final long n3 = n % this.maxLength;
        final int n4 = (int)Math.min(n2, this.maxLength - n3);
        return this.getFileChannel(n).read(byteBuffer, n3);
    }
    
    private FileChannel getFileChannel(final long n) throws IOException {
        final int i = (int)(n / this.maxLength);
        while (i >= this.list.length) {
            final int length = this.list.length;
            final FileChannel[] list = new FileChannel[length + 1];
            System.arraycopy(this.list, 0, list, 0, length);
            list[length] = this.filePath.getBase(length).open(this.mode);
            this.list = list;
        }
        return this.list[i];
    }
    
    @Override
    protected void implTruncate(final long length) throws IOException {
        if (length >= this.length) {
            return;
        }
        final int n = 1 + (int)(length / this.maxLength);
        if (n < this.list.length) {
            final FileChannel[] list = new FileChannel[n];
            for (int i = this.list.length - 1; i >= n; --i) {
                this.list[i].truncate(0L);
                this.list[i].close();
                try {
                    this.filePath.getBase(i).delete();
                }
                catch (final DbException ex) {
                    throw DataUtils.convertToIOException(ex);
                }
            }
            System.arraycopy(this.list, 0, list, 0, list.length);
            this.list = list;
        }
        this.list[this.list.length - 1].truncate(length - this.maxLength * (n - 1));
        this.length = length;
    }
    
    @Override
    public synchronized void force(final boolean b) throws IOException {
        final FileChannel[] list = this.list;
        for (int length = list.length, i = 0; i < length; ++i) {
            list[i].force(b);
        }
    }
    
    @Override
    public synchronized int write(final ByteBuffer byteBuffer, long n) throws IOException {
        if (n >= this.length && n > this.maxLength) {
            for (long n2 = n, n3 = this.length - this.length % this.maxLength + this.maxLength; n3 < n; n = n2, n3 += this.maxLength) {
                if (n3 > this.length) {
                    this.position(n3 - 1L);
                    this.write(ByteBuffer.wrap(new byte[1]));
                }
            }
        }
        final long n4 = n % this.maxLength;
        final int remaining = byteBuffer.remaining();
        final FileChannel fileChannel = this.getFileChannel(n);
        final int n5 = (int)Math.min(remaining, this.maxLength - n4);
        int n6;
        if (n5 == remaining) {
            n6 = fileChannel.write(byteBuffer, n4);
        }
        else {
            final int limit = byteBuffer.limit();
            byteBuffer.limit();
            n6 = fileChannel.write(byteBuffer, n4);
            byteBuffer.limit();
        }
        this.length = Math.max(this.length, n + n6);
        return n6;
    }
    
    @Override
    public synchronized FileLock tryLock(final long n, final long n2, final boolean b) throws IOException {
        return this.list[0].tryLock(n, n2, b);
    }
    
    @Override
    public String toString() {
        return this.filePath.toString();
    }
}
