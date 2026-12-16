// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.io;

import java.util.Iterator;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class RandomAccessBuffer implements RandomAccess, Cloneable
{
    private static final int DEFAULT_CHUNK_SIZE = 1024;
    private int chunkSize;
    private List<byte[]> bufferList;
    private byte[] currentBuffer;
    private long pointer;
    private int currentBufferPointer;
    private long size;
    private int bufferListIndex;
    private int bufferListMaxIndex;
    
    public RandomAccessBuffer() {
        this(1024);
    }
    
    private RandomAccessBuffer(final int definedChunkSize) {
        this.chunkSize = 1024;
        this.bufferList = null;
        this.bufferList = new ArrayList<byte[]>();
        this.chunkSize = definedChunkSize;
        this.currentBuffer = new byte[this.chunkSize];
        this.bufferList.add(this.currentBuffer);
        this.pointer = 0L;
        this.currentBufferPointer = 0;
        this.size = 0L;
        this.bufferListIndex = 0;
        this.bufferListMaxIndex = 0;
    }
    
    public RandomAccessBuffer(final byte[] input) {
        this.chunkSize = 1024;
        this.bufferList = null;
        this.bufferList = new ArrayList<byte[]>(1);
        this.chunkSize = input.length;
        this.currentBuffer = input;
        this.bufferList.add(this.currentBuffer);
        this.pointer = 0L;
        this.currentBufferPointer = 0;
        this.size = this.chunkSize;
        this.bufferListIndex = 0;
        this.bufferListMaxIndex = 0;
    }
    
    public RandomAccessBuffer(final InputStream input) throws IOException {
        this();
        final byte[] byteBuffer = new byte[8192];
        int bytesRead = 0;
        while ((bytesRead = input.read(byteBuffer)) > -1) {
            this.write(byteBuffer, 0, bytesRead);
        }
        this.seek(0L);
    }
    
    public RandomAccessBuffer clone() {
        final RandomAccessBuffer copy = new RandomAccessBuffer(this.chunkSize);
        copy.bufferList = new ArrayList<byte[]>(this.bufferList.size());
        for (final byte[] buffer : this.bufferList) {
            final byte[] newBuffer = new byte[buffer.length];
            System.arraycopy(buffer, 0, newBuffer, 0, buffer.length);
            copy.bufferList.add(newBuffer);
        }
        if (this.currentBuffer != null) {
            copy.currentBuffer = copy.bufferList.get(copy.bufferList.size() - 1);
        }
        else {
            copy.currentBuffer = null;
        }
        copy.pointer = this.pointer;
        copy.currentBufferPointer = this.currentBufferPointer;
        copy.size = this.size;
        copy.bufferListIndex = this.bufferListIndex;
        copy.bufferListMaxIndex = this.bufferListMaxIndex;
        return copy;
    }
    
    @Override
    public void close() throws IOException {
        this.currentBuffer = null;
        this.bufferList.clear();
        this.pointer = 0L;
        this.currentBufferPointer = 0;
        this.size = 0L;
        this.bufferListIndex = 0;
    }
    
    @Override
    public void clear() {
        this.bufferList.clear();
        this.currentBuffer = new byte[this.chunkSize];
        this.bufferList.add(this.currentBuffer);
        this.pointer = 0L;
        this.currentBufferPointer = 0;
        this.size = 0L;
        this.bufferListIndex = 0;
        this.bufferListMaxIndex = 0;
    }
    
    @Override
    public void seek(final long position) throws IOException {
        this.checkClosed();
        if (position < 0L) {
            throw new IOException("Invalid position " + position);
        }
        this.pointer = position;
        if (this.pointer < this.size) {
            this.bufferListIndex = (int)(this.pointer / this.chunkSize);
            this.currentBufferPointer = (int)(this.pointer % this.chunkSize);
            this.currentBuffer = this.bufferList.get(this.bufferListIndex);
        }
        else {
            this.bufferListIndex = this.bufferListMaxIndex;
            this.currentBuffer = this.bufferList.get(this.bufferListIndex);
            this.currentBufferPointer = (int)(this.size % this.chunkSize);
        }
    }
    
    @Override
    public long getPosition() throws IOException {
        this.checkClosed();
        return this.pointer;
    }
    
    @Override
    public int read() throws IOException {
        this.checkClosed();
        if (this.pointer >= this.size) {
            return -1;
        }
        if (this.currentBufferPointer >= this.chunkSize) {
            if (this.bufferListIndex >= this.bufferListMaxIndex) {
                return -1;
            }
            this.currentBuffer = this.bufferList.get(++this.bufferListIndex);
            this.currentBufferPointer = 0;
        }
        ++this.pointer;
        return this.currentBuffer[this.currentBufferPointer++] & 0xFF;
    }
    
    @Override
    public int read(final byte[] b, final int offset, final int length) throws IOException {
        this.checkClosed();
        if (this.pointer >= this.size) {
            return 0;
        }
        int bytesRead = this.readRemainingBytes(b, offset, length);
        while (bytesRead < length && this.available() > 0) {
            bytesRead += this.readRemainingBytes(b, offset + bytesRead, length - bytesRead);
            if (this.currentBufferPointer == this.chunkSize) {
                this.nextBuffer();
            }
        }
        return bytesRead;
    }
    
    private int readRemainingBytes(final byte[] b, final int offset, final int length) {
        if (this.pointer >= this.size) {
            return 0;
        }
        final int maxLength = (int)Math.min(length, this.size - this.pointer);
        final int remainingBytes = this.chunkSize - this.currentBufferPointer;
        if (remainingBytes == 0) {
            return 0;
        }
        if (maxLength >= remainingBytes) {
            System.arraycopy(this.currentBuffer, this.currentBufferPointer, b, offset, remainingBytes);
            this.currentBufferPointer += remainingBytes;
            this.pointer += remainingBytes;
            return remainingBytes;
        }
        System.arraycopy(this.currentBuffer, this.currentBufferPointer, b, offset, maxLength);
        this.currentBufferPointer += maxLength;
        this.pointer += maxLength;
        return maxLength;
    }
    
    @Override
    public long length() throws IOException {
        this.checkClosed();
        return this.size;
    }
    
    @Override
    public void write(final int b) throws IOException {
        this.checkClosed();
        if (this.currentBufferPointer >= this.chunkSize) {
            if (this.pointer + this.chunkSize >= 2147483647L) {
                throw new IOException("RandomAccessBuffer overflow");
            }
            this.expandBuffer();
        }
        this.currentBuffer[this.currentBufferPointer++] = (byte)b;
        ++this.pointer;
        if (this.pointer > this.size) {
            this.size = this.pointer;
        }
        if (this.currentBufferPointer >= this.chunkSize) {
            if (this.pointer + this.chunkSize >= 2147483647L) {
                throw new IOException("RandomAccessBuffer overflow");
            }
            this.expandBuffer();
        }
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.write(b, 0, b.length);
    }
    
    @Override
    public void write(final byte[] b, final int offset, final int length) throws IOException {
        this.checkClosed();
        final long newSize = this.pointer + length;
        final int remainingBytes = this.chunkSize - this.currentBufferPointer;
        if (length >= remainingBytes) {
            if (newSize > 2147483647L) {
                throw new IOException("RandomAccessBuffer overflow");
            }
            System.arraycopy(b, offset, this.currentBuffer, this.currentBufferPointer, remainingBytes);
            int newOffset = offset + remainingBytes;
            long remainingBytes2Write = length - remainingBytes;
            final int numberOfNewArrays = (int)remainingBytes2Write / this.chunkSize;
            for (int i = 0; i < numberOfNewArrays; ++i) {
                this.expandBuffer();
                System.arraycopy(b, newOffset, this.currentBuffer, this.currentBufferPointer, this.chunkSize);
                newOffset += this.chunkSize;
            }
            remainingBytes2Write -= numberOfNewArrays * (long)this.chunkSize;
            if (remainingBytes2Write >= 0L) {
                this.expandBuffer();
                if (remainingBytes2Write > 0L) {
                    System.arraycopy(b, newOffset, this.currentBuffer, this.currentBufferPointer, (int)remainingBytes2Write);
                }
                this.currentBufferPointer = (int)remainingBytes2Write;
            }
        }
        else {
            System.arraycopy(b, offset, this.currentBuffer, this.currentBufferPointer, length);
            this.currentBufferPointer += length;
        }
        this.pointer += length;
        if (this.pointer > this.size) {
            this.size = this.pointer;
        }
    }
    
    private void expandBuffer() throws IOException {
        if (this.bufferListMaxIndex > this.bufferListIndex) {
            this.nextBuffer();
        }
        else {
            this.currentBuffer = new byte[this.chunkSize];
            this.bufferList.add(this.currentBuffer);
            this.currentBufferPointer = 0;
            ++this.bufferListMaxIndex;
            ++this.bufferListIndex;
        }
    }
    
    private void nextBuffer() throws IOException {
        if (this.bufferListIndex == this.bufferListMaxIndex) {
            throw new IOException("No more chunks available, end of buffer reached");
        }
        this.currentBufferPointer = 0;
        this.currentBuffer = this.bufferList.get(++this.bufferListIndex);
    }
    
    private void checkClosed() throws IOException {
        if (this.currentBuffer == null) {
            throw new IOException("RandomAccessBuffer already closed");
        }
    }
    
    @Override
    public boolean isClosed() {
        return this.currentBuffer == null;
    }
    
    @Override
    public boolean isEOF() throws IOException {
        this.checkClosed();
        return this.pointer >= this.size;
    }
    
    @Override
    public int available() throws IOException {
        return (int)Math.min(this.length() - this.getPosition(), 2147483647L);
    }
    
    @Override
    public int peek() throws IOException {
        final int result = this.read();
        if (result != -1) {
            this.rewind(1);
        }
        return result;
    }
    
    @Override
    public void rewind(final int bytes) throws IOException {
        this.checkClosed();
        this.seek(this.getPosition() - bytes);
    }
    
    @Override
    public byte[] readFully(final int length) throws IOException {
        final byte[] b = new byte[length];
        for (int bytesRead = this.read(b); bytesRead < length; bytesRead += this.read(b, bytesRead, length - bytesRead)) {}
        return b;
    }
    
    @Override
    public int read(final byte[] b) throws IOException {
        return this.read(b, 0, b.length);
    }
}
