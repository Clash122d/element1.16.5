// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.io.IOException;
import com.twelvemonkeys.lang.Validate;
import javax.imageio.stream.ImageInputStreamImpl;

public final class ByteArrayImageInputStream extends ImageInputStreamImpl
{
    private final byte[] data;
    private final int dataOffset;
    private final int dataLength;
    
    public ByteArrayImageInputStream(final byte[] array) {
        this(array, 0, (array != null) ? array.length : -1);
    }
    
    public ByteArrayImageInputStream(final byte[] array, final int n, final int n2) {
        this.data = Validate.notNull(array, "data");
        this.dataOffset = isMax(array.length, n, "offset");
        this.dataLength = isMax(array.length - n, n2, "length");
    }
    
    private static int isMax(final int i, final int n, final String s) {
        return Validate.isTrue(n >= 0 && n <= i, n, String.format("%s out of range [0, %d]: %d", s, i, n));
    }
    
    @Override
    public int read() throws IOException {
        if (this.streamPos >= this.dataLength) {
            return -1;
        }
        this.bitOffset = 0;
        return this.data[(int)(this.streamPos++) + this.dataOffset] & 0xFF;
    }
    
    @Override
    public int read(final byte[] array, final int n, final int n2) throws IOException {
        if (this.streamPos >= this.dataLength) {
            return -1;
        }
        final int n3 = (int)Math.min(this.dataLength - this.streamPos, n2);
        this.bitOffset = 0;
        System.arraycopy(this.data, (int)this.streamPos + this.dataOffset, array, n, n3);
        this.streamPos += n3;
        return n3;
    }
    
    @Override
    public long length() {
        return this.dataLength;
    }
    
    @Override
    public boolean isCached() {
        return true;
    }
    
    @Override
    public boolean isCachedMemory() {
        return true;
    }
}
