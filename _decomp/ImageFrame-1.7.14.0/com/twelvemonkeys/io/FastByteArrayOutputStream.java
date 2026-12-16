// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.io.ByteArrayOutputStream;

public final class FastByteArrayOutputStream extends ByteArrayOutputStream
{
    public FastByteArrayOutputStream(final int size) {
        super(size);
    }
    
    public FastByteArrayOutputStream(final byte[] buf) {
        super(0);
        this.buf = buf;
        this.count = buf.length;
    }
    
    @Override
    public void write(final byte[] array, final int n, final int n2) {
        if (n < 0 || n > array.length || n2 < 0 || n + n2 > array.length || n + n2 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (n2 == 0) {
            return;
        }
        final int count = this.count + n2;
        this.growIfNeeded(count);
        System.arraycopy(array, n, this.buf, this.count, n2);
        this.count = count;
    }
    
    @Override
    public void write(final int n) {
        final int count = this.count + 1;
        this.growIfNeeded(count);
        this.buf[this.count] = (byte)n;
        this.count = count;
    }
    
    private void growIfNeeded(final int b) {
        if (b > this.buf.length) {
            this.buf = Arrays.copyOf(this.buf, Math.max(this.buf.length << 1, b));
        }
    }
    
    @Override
    public void writeTo(final OutputStream outputStream) throws IOException {
        outputStream.write(this.buf, 0, this.count);
    }
    
    @Override
    public byte[] toByteArray() {
        return Arrays.copyOf(this.buf, this.count);
    }
    
    public ByteArrayInputStream createInputStream() {
        return new ByteArrayInputStream(this.buf, 0, this.count);
    }
}
