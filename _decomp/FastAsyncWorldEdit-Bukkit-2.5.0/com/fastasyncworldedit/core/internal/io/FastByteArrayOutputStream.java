// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.internal.io;

import java.io.Writer;
import java.io.RandomAccessFile;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ArrayDeque;
import java.io.OutputStream;

public class FastByteArrayOutputStream extends OutputStream
{
    private static final int DEFAULT_BLOCK_SIZE = 8192;
    private final ArrayDeque<byte[]> buffers;
    private byte[] buffer;
    private final int blockSize;
    private int index;
    private int size;
    
    public FastByteArrayOutputStream() {
        this(8192);
    }
    
    public FastByteArrayOutputStream(final int aSize) {
        this.buffers = new ArrayDeque<byte[]>();
        this.blockSize = aSize;
        this.buffer = new byte[this.blockSize];
    }
    
    public FastByteArrayOutputStream(final byte[] buffer) {
        this.buffers = new ArrayDeque<byte[]>();
        this.blockSize = buffer.length;
        this.buffer = buffer;
    }
    
    public int getSize() {
        return this.size + this.index;
    }
    
    public byte[][] toByteArrays() {
        if (this.index > 0) {
            final byte[] buf2 = new byte[this.index];
            System.arraycopy(this.buffer, 0, buf2, 0, this.index);
            this.buffers.addLast(buf2);
            this.size += this.index;
            this.index = 0;
        }
        final byte[][] res = new byte[this.buffers.size()][];
        int i = 0;
        for (final byte[] bytes : this.buffers) {
            res[i++] = bytes;
        }
        return res;
    }
    
    public byte[] toByteArray() {
        if (!this.buffers.isEmpty()) {
            final byte[] data = new byte[this.getSize()];
            int pos = 0;
            for (final byte[] bytes : this.buffers) {
                System.arraycopy(bytes, 0, data, pos, bytes.length);
                pos += bytes.length;
            }
            System.arraycopy(this.buffer, 0, data, pos, this.index);
            this.index += this.size;
            this.buffer = data;
            this.buffers.clear();
            return this.buffer;
        }
        if (this.buffer.length == this.index) {
            return this.buffer;
        }
        return this.buffer = Arrays.copyOfRange(this.buffer, 0, this.index);
    }
    
    @Override
    public String toString() {
        return new String(this.toByteArray());
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        if (b.length > this.blockSize) {
            if (this.index > 0) {
                final byte[] buf2 = new byte[this.index];
                System.arraycopy(this.buffer, 0, buf2, 0, this.index);
                this.buffer = buf2;
                this.addBuffer();
            }
            this.size += b.length;
            this.buffers.addLast(b);
        }
        else {
            this.write(b, 0, b.length);
        }
    }
    
    @Override
    public void write(final int datum) {
        if (this.index == this.blockSize) {
            this.addBuffer();
        }
        this.buffer[this.index++] = (byte)datum;
    }
    
    @Override
    public void write(final byte[] data, int offset, int length) throws IOException {
        if (offset < 0 || offset + length > data.length || length < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (this.index + length > this.blockSize) {
            do {
                if (this.index == this.blockSize) {
                    this.addBuffer();
                }
                int copyLength = this.blockSize - this.index;
                if (length < copyLength) {
                    copyLength = length;
                }
                System.arraycopy(data, offset, this.buffer, this.index, copyLength);
                offset += copyLength;
                this.index += copyLength;
                length -= copyLength;
            } while (length > 0);
        }
        else {
            System.arraycopy(data, offset, this.buffer, this.index, length);
            this.index += length;
        }
    }
    
    public void writeTo(final OutputStream out) throws IOException {
        if (this.buffers != null) {
            for (final byte[] bytes : this.buffers) {
                out.write(bytes, 0, this.blockSize);
            }
        }
        out.write(this.buffer, 0, this.index);
    }
    
    public void writeTo(final RandomAccessFile out) throws IOException {
        if (this.buffers != null) {
            for (final byte[] bytes : this.buffers) {
                out.write(bytes, 0, this.blockSize);
            }
        }
        out.write(this.buffer, 0, this.index);
    }
    
    public void writeTo(final Writer out, final String encoding) throws IOException {
        if (this.buffers != null) {
            this.writeToViaSmoosh(out, encoding);
        }
        else {
            this.writeToViaString(out, encoding);
        }
    }
    
    private void writeToViaString(final Writer out, final String encoding) throws IOException {
        final byte[] bufferToWrite = this.buffer;
        final int bufferToWriteLen = this.index;
        this.writeToImpl(out, encoding, bufferToWrite, bufferToWriteLen);
    }
    
    private void writeToViaSmoosh(final Writer out, final String encoding) throws IOException {
        final byte[] bufferToWrite = this.toByteArray();
        final int bufferToWriteLen = bufferToWrite.length;
        this.writeToImpl(out, encoding, bufferToWrite, bufferToWriteLen);
    }
    
    private void writeToImpl(final Writer out, final String encoding, final byte[] bufferToWrite, final int bufferToWriteLen) throws IOException {
        String writeStr;
        if (encoding != null) {
            writeStr = new String(bufferToWrite, 0, bufferToWriteLen, encoding);
        }
        else {
            writeStr = new String(bufferToWrite, 0, bufferToWriteLen);
        }
        out.write(writeStr);
    }
    
    private void addBuffer() {
        this.buffers.addLast(this.buffer);
        this.buffer = new byte[this.blockSize];
        this.size += this.index;
        this.index = 0;
    }
    
    @Override
    public void close() {
    }
    
    public void reset() {
        Arrays.fill(this.buffer, (byte)0);
        this.index = 0;
        this.size = 0;
        this.buffers.clear();
    }
}
