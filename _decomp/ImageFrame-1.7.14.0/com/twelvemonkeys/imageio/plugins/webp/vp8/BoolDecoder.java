// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.vp8;

import java.io.IOException;
import javax.imageio.stream.ImageInputStream;

final class BoolDecoder
{
    private int bitCount;
    ImageInputStream data;
    private long offset;
    private int range;
    private int value;
    
    BoolDecoder(final ImageInputStream data, final long offset) throws IOException {
        this.data = data;
        this.offset = offset;
        this.initBoolDecoder();
    }
    
    private void initBoolDecoder() throws IOException {
        this.value = 0;
        this.data.seek(this.offset);
        this.value = this.data.readUnsignedByte() << 8;
        ++this.offset;
        this.range = 255;
        this.bitCount = 0;
    }
    
    public int readBit() throws IOException {
        return this.readBool(128);
    }
    
    public int readBool(final int n) throws IOException {
        int n2 = 0;
        final int range = this.range;
        int value = this.value;
        final int n3 = 1 + ((range - 1) * n >> 8);
        final int n4 = n3 << 8;
        int n5 = n3;
        if (value >= n4) {
            n5 = this.range - n3;
            value -= n4;
            n2 = 1;
        }
        final int bitCount = this.bitCount;
        final int n6 = Globals.vp8dxBitreaderNorm[n5];
        final int range2 = n5 << n6;
        int value2 = value << n6;
        int bitCount2 = bitCount - n6;
        if (bitCount2 <= 0) {
            value2 |= this.data.readUnsignedByte() << -bitCount2;
            ++this.offset;
            bitCount2 += 8;
        }
        this.bitCount = bitCount2;
        this.value = value2;
        this.range = range2;
        return n2;
    }
    
    public int readLiteral(int n) throws IOException {
        int n2 = 0;
        while (n-- > 0) {
            n2 = (n2 << 1) + this.readBool(128);
        }
        return n2;
    }
    
    int readTree(final int[] array, final int[] array2, final int n) throws IOException {
        int n2 = n * 2;
        while ((n2 = array[n2 + this.readBool(array2[n2 >> 1])]) > 0) {}
        return -n2;
    }
    
    public void seek() throws IOException {
        this.data.seek(this.offset);
    }
    
    @Override
    public String toString() {
        return "bc: " + this.value;
    }
}
