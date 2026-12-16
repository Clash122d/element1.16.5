// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.util;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.io.InputStream;

public final class MemoryCacheSeekableStream extends SeekableStream
{
    private InputStream src;
    private long pointer;
    private static final int SECTOR_SHIFT = 9;
    private static final int SECTOR_SIZE = 512;
    private static final int SECTOR_MASK = 511;
    private List data;
    int sectors;
    int length;
    boolean foundEOS;
    
    public MemoryCacheSeekableStream(final InputStream src) {
        this.pointer = 0L;
        this.data = new ArrayList();
        this.sectors = 0;
        this.length = 0;
        this.foundEOS = false;
        this.src = src;
    }
    
    private long readUntil(final long pos) throws IOException {
        if (pos < this.length) {
            return pos;
        }
        if (this.foundEOS) {
            return this.length;
        }
        int i;
        for (int sector = (int)(pos >> 9), startSector = i = this.length >> 9; i <= sector; ++i) {
            final byte[] buf = new byte[512];
            this.data.add(buf);
            int len = 512;
            int off = 0;
            while (len > 0) {
                final int nbytes = this.src.read(buf, off, len);
                if (nbytes == -1) {
                    this.foundEOS = true;
                    return this.length;
                }
                off += nbytes;
                len -= nbytes;
                this.length += nbytes;
            }
        }
        return this.length;
    }
    
    @Override
    public boolean canSeekBackwards() {
        return true;
    }
    
    @Override
    public long getFilePointer() {
        return this.pointer;
    }
    
    @Override
    public void seek(final long pos) throws IOException {
        if (pos < 0L) {
            throw new IOException(PropertyUtil.getString("MemoryCacheSeekableStream0"));
        }
        this.pointer = pos;
    }
    
    @Override
    public int read() throws IOException {
        final long next = this.pointer + 1L;
        final long pos = this.readUntil(next);
        if (pos >= next) {
            final byte[] buf = this.data.get((int)(this.pointer >> 9));
            return buf[(int)(this.pointer++ & 0x1FFL)] & 0xFF;
        }
        return -1;
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        if (b == null) {
            throw new NullPointerException();
        }
        if (off < 0 || len < 0 || off + len > b.length) {
            throw new IndexOutOfBoundsException();
        }
        if (len == 0) {
            return 0;
        }
        final long pos = this.readUntil(this.pointer + len);
        if (pos <= this.pointer) {
            return -1;
        }
        final byte[] buf = this.data.get((int)(this.pointer >> 9));
        final int nbytes = Math.min(len, 512 - (int)(this.pointer & 0x1FFL));
        System.arraycopy(buf, (int)(this.pointer & 0x1FFL), b, off, nbytes);
        this.pointer += nbytes;
        return nbytes;
    }
}
