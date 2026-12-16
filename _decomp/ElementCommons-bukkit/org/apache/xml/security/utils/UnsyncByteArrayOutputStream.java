// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import java.io.IOException;
import java.io.OutputStream;

public class UnsyncByteArrayOutputStream extends OutputStream
{
    private static final int VM_ARRAY_INDEX_MAX_VALUE = 2147483639;
    private static final int INITIAL_SIZE = 8192;
    private byte[] buf;
    private int size;
    private int pos;
    
    public UnsyncByteArrayOutputStream() {
        this.size = 8192;
        this.buf = new byte[8192];
    }
    
    @Override
    public void write(final byte[] arg0) {
        if (2147483639 - this.pos < arg0.length) {
            throw new OutOfMemoryError();
        }
        final int newPos = this.pos + arg0.length;
        if (newPos > this.size) {
            this.expandSize(newPos);
        }
        System.arraycopy(arg0, 0, this.buf, this.pos, arg0.length);
        this.pos = newPos;
    }
    
    @Override
    public void write(final byte[] arg0, final int arg1, final int arg2) {
        if (2147483639 - this.pos < arg2) {
            throw new OutOfMemoryError();
        }
        final int newPos = this.pos + arg2;
        if (newPos > this.size) {
            this.expandSize(newPos);
        }
        System.arraycopy(arg0, arg1, this.buf, this.pos, arg2);
        this.pos = newPos;
    }
    
    @Override
    public void write(final int arg0) {
        if (2147483639 - this.pos == 0) {
            throw new OutOfMemoryError();
        }
        final int newPos = this.pos + 1;
        if (newPos > this.size) {
            this.expandSize(newPos);
        }
        this.buf[this.pos++] = (byte)arg0;
    }
    
    public byte[] toByteArray() {
        final byte[] result = new byte[this.pos];
        System.arraycopy(this.buf, 0, result, 0, this.pos);
        return result;
    }
    
    public void reset() {
        this.pos = 0;
    }
    
    public void writeTo(final OutputStream out) throws IOException {
        out.write(this.buf, 0, this.pos);
    }
    
    private void expandSize(final int newPos) {
        int newSize;
        for (newSize = this.size; newPos > newSize; newSize = 2147483639) {
            newSize <<= 1;
            if (newSize < 0) {}
        }
        final byte[] newBuf = new byte[newSize];
        System.arraycopy(this.buf, 0, newBuf, 0, this.pos);
        this.buf = newBuf;
        this.size = newSize;
    }
}
