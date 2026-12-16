// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io.enc;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.io.InputStream;

public final class PackBitsDecoder implements Decoder
{
    private final boolean disableNoOp;
    private final byte[] sample;
    private boolean reachedEOF;
    
    public PackBitsDecoder() {
        this(1, false);
    }
    
    public PackBitsDecoder(final boolean b) {
        this(1, b);
    }
    
    public PackBitsDecoder(final int n, final boolean disableNoOp) {
        this.sample = new byte[n];
        this.disableNoOp = disableNoOp;
    }
    
    @Override
    public int decode(final InputStream inputStream, final ByteBuffer byteBuffer) throws IOException {
        if (this.reachedEOF) {
            return -1;
        }
        final int read = inputStream.read();
        if (read < 0) {
            this.reachedEOF = true;
            return 0;
        }
        final byte b = (byte)read;
        try {
            if (b >= 0) {
                readFully(inputStream, byteBuffer, this.sample.length * (b + 1));
            }
            else if (this.disableNoOp || b != -128) {
                for (int i = 0; i < this.sample.length; ++i) {
                    this.sample[i] = readByte(inputStream);
                }
                for (int j = -b + 1; j > 0; --j) {
                    byteBuffer.put(this.sample);
                }
            }
        }
        catch (final IndexOutOfBoundsException ex) {
            throw new DecodeException("Error in PackBits decompression, data seems corrupt", ex);
        }
        return byteBuffer.position();
    }
    
    static byte readByte(final InputStream inputStream) throws IOException {
        final int read = inputStream.read();
        if (read < 0) {
            throw new EOFException("Unexpected end of PackBits stream");
        }
        return (byte)read;
    }
    
    static void readFully(final InputStream inputStream, final ByteBuffer byteBuffer, final int i) throws IOException {
        if (i < 0) {
            throw new IndexOutOfBoundsException(String.format("Negative length: %d", i));
        }
        int read;
        for (int j = 0; j < i; j += read) {
            read = inputStream.read(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position() + j, i - j);
            if (read < 0) {
                throw new EOFException("Unexpected end of PackBits stream");
            }
        }
        byteBuffer.position();
    }
}
