// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.compress;

import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.io.IOException;
import java.io.InputStream;

public class LZFInputStream extends InputStream
{
    private final InputStream in;
    private CompressLZF decompress;
    private int pos;
    private int bufferLength;
    private byte[] inBuffer;
    private byte[] buffer;
    
    public LZFInputStream(final InputStream in) throws IOException {
        this.decompress = new CompressLZF();
        this.in = in;
        if (this.readInt() != 1211255123) {
            throw new IOException("Not an LZFInputStream");
        }
    }
    
    private static byte[] ensureSize(final byte[] array, final int n) {
        return (array == null || array.length < n) ? Utils.newBytes(n) : array;
    }
    
    private void fillBuffer() throws IOException {
        if (this.buffer != null && this.pos < this.bufferLength) {
            return;
        }
        final int int1 = this.readInt();
        if (this.decompress == null) {
            this.bufferLength = 0;
        }
        else if (int1 < 0) {
            final int bufferLength = -int1;
            this.readFully(this.buffer = ensureSize(this.buffer, bufferLength), bufferLength);
            this.bufferLength = bufferLength;
        }
        else {
            this.inBuffer = ensureSize(this.inBuffer, int1);
            final int int2 = this.readInt();
            this.readFully(this.inBuffer, int1);
            this.buffer = ensureSize(this.buffer, int2);
            try {
                this.decompress.expand(this.inBuffer, 0, int1, this.buffer, 0, int2);
            }
            catch (final ArrayIndexOutOfBoundsException ex) {
                throw DataUtils.convertToIOException(ex);
            }
            this.bufferLength = int2;
        }
        this.pos = 0;
    }
    
    private void readFully(final byte[] b, int i) throws IOException {
        int read;
        for (int off = 0; i > 0; i -= read, off += read) {
            read = this.in.read(b, off, i);
        }
    }
    
    private int readInt() throws IOException {
        final int read = this.in.read();
        if (read < 0) {
            this.decompress = null;
            return 0;
        }
        return (read << 24) + (this.in.read() << 16) + (this.in.read() << 8) + this.in.read();
    }
    
    @Override
    public int read() throws IOException {
        this.fillBuffer();
        if (this.pos >= this.bufferLength) {
            return -1;
        }
        return this.buffer[this.pos++] & 0xFF;
    }
    
    @Override
    public int read(final byte[] array) throws IOException {
        return this.read(array, 0, array.length);
    }
    
    @Override
    public int read(final byte[] array, int n, int i) throws IOException {
        if (i == 0) {
            return 0;
        }
        int n2 = 0;
        while (i > 0) {
            final int block = this.readBlock(array, n, i);
            if (block < 0) {
                break;
            }
            n2 += block;
            n += block;
            i -= block;
        }
        return (n2 == 0) ? -1 : n2;
    }
    
    private int readBlock(final byte[] array, final int n, final int a) throws IOException {
        this.fillBuffer();
        if (this.pos >= this.bufferLength) {
            return -1;
        }
        final int min = Math.min(Math.min(a, this.bufferLength - this.pos), array.length - n);
        System.arraycopy(this.buffer, this.pos, array, n, min);
        this.pos += min;
        return min;
    }
    
    @Override
    public void close() throws IOException {
        this.in.close();
    }
}
