// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io.enc;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.io.OutputStream;

public class Base64Encoder implements Encoder
{
    @Override
    public void encode(final OutputStream outputStream, final ByteBuffer byteBuffer) throws IOException {
        while (byteBuffer.hasRemaining()) {
            switch (Math.min(3, byteBuffer.remaining())) {
                case 1: {
                    final byte value = byteBuffer.get();
                    final int n = 0;
                    outputStream.write(Base64Decoder.PEM_ARRAY[value >>> 2 & 0x3F]);
                    outputStream.write(Base64Decoder.PEM_ARRAY[(value << 4 & 0x30) + (n >>> 4 & 0xF)]);
                    outputStream.write(61);
                    outputStream.write(61);
                    continue;
                }
                case 2: {
                    final byte value2 = byteBuffer.get();
                    final byte value3 = byteBuffer.get();
                    final int n2 = 0;
                    outputStream.write(Base64Decoder.PEM_ARRAY[value2 >>> 2 & 0x3F]);
                    outputStream.write(Base64Decoder.PEM_ARRAY[(value2 << 4 & 0x30) + (value3 >>> 4 & 0xF)]);
                    outputStream.write(Base64Decoder.PEM_ARRAY[(value3 << 2 & 0x3C) + (n2 >>> 6 & 0x3)]);
                    outputStream.write(61);
                    continue;
                }
                default: {
                    final byte value4 = byteBuffer.get();
                    final byte value5 = byteBuffer.get();
                    final byte value6 = byteBuffer.get();
                    outputStream.write(Base64Decoder.PEM_ARRAY[value4 >>> 2 & 0x3F]);
                    outputStream.write(Base64Decoder.PEM_ARRAY[(value4 << 4 & 0x30) + (value5 >>> 4 & 0xF)]);
                    outputStream.write(Base64Decoder.PEM_ARRAY[(value5 << 2 & 0x3C) + (value6 >>> 6 & 0x3)]);
                    outputStream.write(Base64Decoder.PEM_ARRAY[value6 & 0x3F]);
                    continue;
                }
            }
        }
    }
}
