// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.io;

import java.io.IOException;
import java.io.InputStream;

public class Base64DecodeStream extends InputStream
{
    InputStream src;
    private static final byte[] PEM_ARRAY;
    byte[] decodeBuffer;
    byte[] outBuffer;
    int outOffset;
    boolean eof;
    
    public Base64DecodeStream(final InputStream src) {
        this.decodeBuffer = new byte[4];
        this.outBuffer = new byte[3];
        this.outOffset = 3;
        this.src = src;
    }
    
    @Override
    public boolean markSupported() {
        return false;
    }
    
    @Override
    public void close() throws IOException {
        this.eof = true;
    }
    
    @Override
    public int available() throws IOException {
        return 3 - this.outOffset;
    }
    
    @Override
    public int read() throws IOException {
        if (this.outOffset == 3 && (this.eof || this.getNextAtom())) {
            this.eof = true;
            return -1;
        }
        return this.outBuffer[this.outOffset++] & 0xFF;
    }
    
    @Override
    public int read(final byte[] out, final int offset, final int len) throws IOException {
        int idx = 0;
        while (idx < len) {
            if (this.outOffset == 3 && (this.eof || this.getNextAtom())) {
                this.eof = true;
                if (idx == 0) {
                    return -1;
                }
                return idx;
            }
            else {
                out[offset + idx] = this.outBuffer[this.outOffset++];
                ++idx;
            }
        }
        return idx;
    }
    
    final boolean getNextAtom() throws IOException {
        int out;
        for (int off = 0; off != 4; off = out) {
            final int count = this.src.read(this.decodeBuffer, off, 4 - off);
            if (count == -1) {
                return true;
            }
            int in = off;
            out = off;
            while (in < off + count) {
                if (this.decodeBuffer[in] != 10 && this.decodeBuffer[in] != 13 && this.decodeBuffer[in] != 32) {
                    this.decodeBuffer[out++] = this.decodeBuffer[in];
                }
                ++in;
            }
        }
        final int a = Base64DecodeStream.PEM_ARRAY[this.decodeBuffer[0] & 0xFF];
        final int b = Base64DecodeStream.PEM_ARRAY[this.decodeBuffer[1] & 0xFF];
        final int c = Base64DecodeStream.PEM_ARRAY[this.decodeBuffer[2] & 0xFF];
        final int d = Base64DecodeStream.PEM_ARRAY[this.decodeBuffer[3] & 0xFF];
        this.outBuffer[0] = (byte)(a << 2 | b >>> 4);
        this.outBuffer[1] = (byte)(b << 4 | c >>> 2);
        this.outBuffer[2] = (byte)(c << 6 | d);
        if (this.decodeBuffer[3] != 61) {
            this.outOffset = 0;
        }
        else if (this.decodeBuffer[2] == 61) {
            this.outBuffer[2] = this.outBuffer[0];
            this.outOffset = 2;
            this.eof = true;
        }
        else {
            this.outBuffer[2] = this.outBuffer[1];
            this.outBuffer[1] = this.outBuffer[0];
            this.outOffset = 1;
            this.eof = true;
        }
        return false;
    }
    
    static {
        PEM_ARRAY = new byte[256];
        for (int i = 0; i < Base64DecodeStream.PEM_ARRAY.length; ++i) {
            Base64DecodeStream.PEM_ARRAY[i] = -1;
        }
        int idx = 0;
        for (char c = 'A'; c <= 'Z'; ++c) {
            Base64DecodeStream.PEM_ARRAY[c] = (byte)(idx++);
        }
        for (char c = 'a'; c <= 'z'; ++c) {
            Base64DecodeStream.PEM_ARRAY[c] = (byte)(idx++);
        }
        for (char c = '0'; c <= '9'; ++c) {
            Base64DecodeStream.PEM_ARRAY[c] = (byte)(idx++);
        }
        Base64DecodeStream.PEM_ARRAY[43] = (byte)(idx++);
        Base64DecodeStream.PEM_ARRAY[47] = (byte)(idx++);
    }
}
