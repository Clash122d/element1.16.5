// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import java.io.IOException;
import java.io.InputStream;

public class UnsyncByteArrayInputStream extends InputStream
{
    protected byte[] buf;
    protected int pos;
    protected int mark;
    protected int count;
    
    public UnsyncByteArrayInputStream(final byte[] buf) {
        this(buf, 0, buf.length);
    }
    
    public UnsyncByteArrayInputStream(final byte[] buf, final int offset, final int length) {
        this.buf = buf;
        this.pos = offset;
        this.mark = offset;
        this.count = ((offset + length > buf.length) ? buf.length : (offset + length));
    }
    
    @Override
    public int available() {
        return this.count - this.pos;
    }
    
    @Override
    public void close() throws IOException {
    }
    
    @Override
    public void mark(final int readlimit) {
        this.mark = this.pos;
    }
    
    @Override
    public boolean markSupported() {
        return true;
    }
    
    @Override
    public int read() {
        return (this.pos < this.count) ? (this.buf[this.pos++] & 0xFF) : -1;
    }
    
    @Override
    public int read(final byte[] b, final int offset, final int length) {
        if (b == null) {
            throw new NullPointerException();
        }
        if (offset < 0 || offset > b.length || length < 0 || length > b.length - offset) {
            throw new IndexOutOfBoundsException();
        }
        if (this.pos >= this.count) {
            return -1;
        }
        if (length == 0) {
            return 0;
        }
        final int copylen = (this.count - this.pos < length) ? (this.count - this.pos) : length;
        System.arraycopy(this.buf, this.pos, b, offset, copylen);
        this.pos += copylen;
        return copylen;
    }
    
    @Override
    public void reset() {
        this.pos = this.mark;
    }
    
    @Override
    public long skip(final long n) {
        if (n <= 0L) {
            return 0L;
        }
        final int temp = this.pos;
        this.pos = ((this.count - this.pos < n) ? this.count : ((int)(this.pos + n)));
        return this.pos - temp;
    }
}
