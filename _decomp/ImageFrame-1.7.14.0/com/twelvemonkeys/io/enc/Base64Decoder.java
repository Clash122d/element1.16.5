// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io.enc;

import java.nio.ByteBuffer;
import java.io.IOException;
import java.io.InputStream;

public final class Base64Decoder implements Decoder
{
    static final byte[] PEM_ARRAY;
    static final byte[] PEM_CONVERT_ARRAY;
    private byte[] decodeBuffer;
    
    public Base64Decoder() {
        this.decodeBuffer = new byte[4];
    }
    
    protected static int readFully(final InputStream inputStream, final byte[] array, final int n, final int n2) throws IOException {
        for (int i = 0; i < n2; ++i) {
            final int read = inputStream.read();
            if (read == -1) {
                return (i != 0) ? i : -1;
            }
            array[i + n] = (byte)read;
        }
        return n2;
    }
    
    protected boolean decodeAtom(final InputStream inputStream, final ByteBuffer byteBuffer, final int n) throws IOException {
        int n2 = -1;
        int n3 = -1;
        int n4 = -1;
        int n5 = -1;
        if (n < 2) {
            throw new IOException("BASE64Decoder: Not enough bytes for an atom.");
        }
        int read;
        do {
            read = inputStream.read();
            if (read == -1) {
                return false;
            }
        } while (read == 10 || read == 13);
        this.decodeBuffer[0] = (byte)read;
        if (readFully(inputStream, this.decodeBuffer, 1, n - 1) == -1) {
            return false;
        }
        int n6 = n;
        if (n6 > 3 && this.decodeBuffer[3] == 61) {
            n6 = 3;
        }
        if (n6 > 2 && this.decodeBuffer[2] == 61) {
            n6 = 2;
        }
        switch (n6) {
            case 4: {
                n5 = Base64Decoder.PEM_CONVERT_ARRAY[this.decodeBuffer[3] & 0xFF];
            }
            case 3: {
                n4 = Base64Decoder.PEM_CONVERT_ARRAY[this.decodeBuffer[2] & 0xFF];
            }
            case 2: {
                n3 = Base64Decoder.PEM_CONVERT_ARRAY[this.decodeBuffer[1] & 0xFF];
                n2 = Base64Decoder.PEM_CONVERT_ARRAY[this.decodeBuffer[0] & 0xFF];
                break;
            }
        }
        switch (n6) {
            case 2: {
                byteBuffer.put((byte)((n2 << 2 & 0xFC) | (n3 >>> 4 & 0x3)));
                break;
            }
            case 3: {
                byteBuffer.put((byte)((n2 << 2 & 0xFC) | (n3 >>> 4 & 0x3)));
                byteBuffer.put((byte)((n3 << 4 & 0xF0) | (n4 >>> 2 & 0xF)));
                break;
            }
            case 4: {
                byteBuffer.put((byte)((n2 << 2 & 0xFC) | (n3 >>> 4 & 0x3)));
                byteBuffer.put((byte)((n3 << 4 & 0xF0) | (n4 >>> 2 & 0xF)));
                byteBuffer.put((byte)((n4 << 6 & 0xC0) | (n5 & 0x3F)));
                break;
            }
        }
        return true;
    }
    
    @Override
    public int decode(final InputStream inputStream, final ByteBuffer byteBuffer) throws IOException {
        do {
            int n;
            int n2;
            for (n = 72, n2 = 0; n2 + 4 < n && this.decodeAtom(inputStream, byteBuffer, 4); n2 += 4) {}
            if (!this.decodeAtom(inputStream, byteBuffer, n - n2)) {
                break;
            }
        } while (byteBuffer.remaining() > 54);
        return byteBuffer.position();
    }
    
    static {
        PEM_ARRAY = new byte[] { 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47 };
        PEM_CONVERT_ARRAY = new byte[256];
        for (int i = 0; i < 255; ++i) {
            Base64Decoder.PEM_CONVERT_ARRAY[i] = -1;
        }
        for (int j = 0; j < Base64Decoder.PEM_ARRAY.length; ++j) {
            Base64Decoder.PEM_CONVERT_ARRAY[Base64Decoder.PEM_ARRAY[j]] = (byte)j;
        }
    }
}
