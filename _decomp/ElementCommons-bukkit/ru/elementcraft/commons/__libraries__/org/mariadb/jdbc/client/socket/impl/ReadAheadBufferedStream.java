// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl;

import java.io.IOException;
import java.io.InputStream;
import java.io.FilterInputStream;

public class ReadAheadBufferedStream extends FilterInputStream
{
    private static final int BUF_SIZE = 16384;
    private final byte[] buf;
    private int end;
    private int pos;
    
    public ReadAheadBufferedStream(final InputStream in) {
        super(in);
        this.buf = new byte[16384];
        this.end = 0;
        this.pos = 0;
    }
    
    @Override
    public int read(final byte[] externalBuf, final int off, final int len) throws IOException {
        if (len == 0) {
            return 0;
        }
        int totalReads = 0;
        while (true) {
            if (this.end - this.pos <= 0) {
                if (len - totalReads >= this.buf.length) {
                    final int reads = super.read(externalBuf, off + totalReads, len - totalReads);
                    if (reads <= 0) {
                        return (totalReads == 0) ? -1 : totalReads;
                    }
                    return totalReads + reads;
                }
                else {
                    this.fillingBuffer(len - totalReads);
                    if (this.end <= 0) {
                        return (totalReads == 0) ? -1 : totalReads;
                    }
                }
            }
            final int copyLength = Math.min(len - totalReads, this.end - this.pos);
            System.arraycopy(this.buf, this.pos, externalBuf, off + totalReads, copyLength);
            this.pos += copyLength;
            totalReads += copyLength;
            if (totalReads >= len || super.available() <= 0) {
                return totalReads;
            }
        }
    }
    
    private void fillingBuffer(final int minNeededBytes) throws IOException {
        final int lengthToReallyRead = Math.min(16384, Math.max(super.available(), minNeededBytes));
        this.end = super.read(this.buf, 0, lengthToReallyRead);
        this.pos = 0;
    }
    
    @Override
    public boolean markSupported() {
        return false;
    }
    
    @Override
    public void close() throws IOException {
        super.close();
        this.end = 0;
        this.pos = 0;
    }
    
    @Override
    public int available() throws IOException {
        return this.end - this.pos + super.available();
    }
    
    @Override
    public int read() throws IOException {
        throw new IOException("read() from socket not implemented");
    }
    
    @Override
    public long skip(final long n) throws IOException {
        throw new IOException("Skip from socket not implemented");
    }
    
    @Override
    public void reset() throws IOException {
        throw new IOException("reset from socket not implemented");
    }
}
