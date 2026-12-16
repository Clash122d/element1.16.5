// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io.enc;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.io.OutputStream;

public final class PackBitsEncoder implements Encoder
{
    private final byte[] buffer;
    
    public PackBitsEncoder() {
        this.buffer = new byte[128];
    }
    
    @Override
    public void encode(final OutputStream outputStream, final ByteBuffer byteBuffer) throws IOException {
        this.encode(outputStream, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
        byteBuffer.position();
    }
    
    private void encode(final OutputStream outputStream, final byte[] array, final int n, final int n2) throws IOException {
        int i = n;
        final int n3 = n + n2 - 1;
        final int n4 = n3 - 1;
        while (i <= n3) {
            int n5 = 1;
            final byte b = array[i];
            while (n5 < 127 && i < n3 && array[i] == array[i + 1]) {
                ++i;
                ++n5;
            }
            if (n5 > 1) {
                ++i;
                outputStream.write(-(n5 - 1));
                outputStream.write(b);
            }
            int len;
            for (len = 0; len < 128 && ((i < n3 && array[i] != array[i + 1]) || (i < n4 && array[i] != array[i + 2])); this.buffer[len++] = array[i++]) {}
            if (i == n3 && len > 0 && len < 128) {
                this.buffer[len++] = array[i++];
            }
            if (len > 0) {
                outputStream.write(len - 1);
                outputStream.write(this.buffer, 0, len);
            }
            if (i == n3 && (len <= 0 || len >= 128)) {
                outputStream.write(0);
                outputStream.write(array[i++]);
            }
        }
    }
}
