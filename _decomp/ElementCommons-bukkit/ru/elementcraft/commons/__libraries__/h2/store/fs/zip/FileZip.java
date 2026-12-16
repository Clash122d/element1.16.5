// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.zip;

import java.nio.channels.SeekableByteChannel;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FakeFileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.NonWritableChannelException;
import java.nio.channels.FileChannel;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileBase;

class FileZip extends FileBase
{
    private static final byte[] SKIP_BUFFER;
    private final ZipFile file;
    private final ZipEntry entry;
    private long pos;
    private InputStream in;
    private long inPos;
    private final long length;
    private boolean skipUsingRead;
    
    FileZip(final ZipFile file, final ZipEntry entry) {
        this.file = file;
        this.entry = entry;
        this.length = entry.getSize();
    }
    
    @Override
    public long position() {
        return this.pos;
    }
    
    @Override
    public long size() {
        return this.length;
    }
    
    @Override
    public int read(final ByteBuffer byteBuffer) throws IOException {
        this.seek();
        final int read = this.in.read(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
        if (read > 0) {
            byteBuffer.position();
            this.pos += read;
            this.inPos += read;
        }
        return read;
    }
    
    private void seek() throws IOException {
        if (this.inPos > this.pos) {
            if (this.in != null) {
                this.in.close();
            }
            this.in = null;
        }
        if (this.in == null) {
            this.in = this.file.getInputStream(this.entry);
            this.inPos = 0L;
        }
        if (this.inPos < this.pos) {
            long b = this.pos - this.inPos;
            if (!this.skipUsingRead) {
                try {
                    IOUtils.skipFully(this.in, b);
                }
                catch (final NullPointerException ex) {
                    this.skipUsingRead = true;
                }
            }
            if (this.skipUsingRead) {
                while (b > 0L) {
                    b -= this.in.read(FileZip.SKIP_BUFFER, 0, (int)Math.min(FileZip.SKIP_BUFFER.length, b));
                }
            }
            this.inPos = this.pos;
        }
    }
    
    @Override
    public FileChannel position(final long pos) {
        this.pos = pos;
        return this;
    }
    
    @Override
    public FileChannel truncate(final long n) throws IOException {
        throw new IOException("File is read-only");
    }
    
    @Override
    public void force(final boolean b) throws IOException {
    }
    
    @Override
    public int write(final ByteBuffer byteBuffer) throws IOException {
        throw new NonWritableChannelException();
    }
    
    @Override
    public synchronized FileLock tryLock(final long n, final long n2, final boolean b) throws IOException {
        if (b) {
            return new FileLock(FakeFileChannel.INSTANCE, n, n2, b) {
                @Override
                public boolean isValid() {
                    return true;
                }
                
                @Override
                public void release() throws IOException {
                }
            };
        }
        return null;
    }
    
    @Override
    protected void implCloseChannel() throws IOException {
        if (this.in != null) {
            this.in.close();
            this.in = null;
        }
        this.file.close();
    }
    
    static {
        SKIP_BUFFER = new byte[1024];
    }
}
