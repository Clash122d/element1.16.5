// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.compress;

import java.io.IOException;
import java.io.OutputStream;

public class LZFOutputStream extends OutputStream
{
    static final int MAGIC = 1211255123;
    private final OutputStream out;
    private final CompressLZF compress;
    private final byte[] buffer;
    private int pos;
    private byte[] outBuffer;
    
    public LZFOutputStream(final OutputStream out) throws IOException {
        this.compress = new CompressLZF();
        this.out = out;
        final int n = 131072;
        this.buffer = new byte[n];
        this.ensureOutput(n);
        this.writeInt(1211255123);
    }
    
    private void ensureOutput(final int n) {
        final int n2 = ((n < 100) ? (n + 100) : n) * 2;
        if (this.outBuffer == null || this.outBuffer.length < n2) {
            this.outBuffer = new byte[n2];
        }
    }
    
    @Override
    public void write(final int n) throws IOException {
        if (this.pos >= this.buffer.length) {
            this.flush();
        }
        this.buffer[this.pos++] = (byte)n;
    }
    
    private void compressAndWrite(final byte[] b, final int len) throws IOException {
        if (len > 0) {
            this.ensureOutput(len);
            final int compress = this.compress.compress(b, 0, len, this.outBuffer, 0);
            if (compress > len) {
                this.writeInt(-len);
                this.out.write(b, 0, len);
            }
            else {
                this.writeInt(compress);
                this.writeInt(len);
                this.out.write(this.outBuffer, 0, compress);
            }
        }
    }
    
    private void writeInt(final int n) throws IOException {
        this.out.write((byte)(n >> 24));
        this.out.write((byte)(n >> 16));
        this.out.write((byte)(n >> 8));
        this.out.write((byte)n);
    }
    
    @Override
    public void write(final byte[] array, int n, int i) throws IOException {
        while (i > 0) {
            final int min = Math.min(this.buffer.length - this.pos, i);
            System.arraycopy(array, n, this.buffer, this.pos, min);
            this.pos += min;
            if (this.pos >= this.buffer.length) {
                this.flush();
            }
            n += min;
            i -= min;
        }
    }
    
    @Override
    public void flush() throws IOException {
        this.compressAndWrite(this.buffer, this.pos);
        this.pos = 0;
    }
    
    @Override
    public void close() throws IOException {
        this.flush();
        this.out.close();
    }
}
