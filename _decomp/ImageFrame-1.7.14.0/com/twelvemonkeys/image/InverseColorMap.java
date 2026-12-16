// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

class InverseColorMap
{
    static final int QUANTBITS = 5;
    static final int TRUNCBITS = 3;
    static final int QUANTMASK_BLUE = 31;
    static final int QUANTMASK_GREEN = 992;
    static final int QUANTMASK_RED = 31744;
    static final int MAXQUANTVAL = 32;
    byte[] rgbMapByte;
    int[] rgbMapInt;
    int numColors;
    int maxColor;
    byte[] inverseRGB;
    int transparentIndex;
    
    InverseColorMap(final byte[] array) {
        this(array, -1);
    }
    
    InverseColorMap(final int[] array) {
        this(array, -1);
    }
    
    InverseColorMap(final byte[] rgbMapByte, final int transparentIndex) {
        this.transparentIndex = -1;
        this.rgbMapByte = rgbMapByte;
        this.numColors = this.rgbMapByte.length / 4;
        this.transparentIndex = transparentIndex;
        this.inverseRGB = new byte[32768];
        this.initIRGB(new int[32768]);
    }
    
    InverseColorMap(final int[] rgbMapInt, final int transparentIndex) {
        this.transparentIndex = -1;
        this.rgbMapInt = rgbMapInt;
        this.numColors = this.rgbMapInt.length;
        this.transparentIndex = transparentIndex;
        this.inverseRGB = new byte[32768];
        this.initIRGB(new int[32768]);
    }
    
    void initIRGB(final int[] array) {
        for (int i = 0; i < this.numColors; ++i) {
            if (i != this.transparentIndex) {
                int n;
                int n2;
                int n3;
                if (this.rgbMapByte != null) {
                    n = (this.rgbMapByte[i * 4] & 0xFF);
                    n2 = (this.rgbMapByte[i * 4 + 1] & 0xFF);
                    n3 = (this.rgbMapByte[i * 4 + 2] & 0xFF);
                }
                else {
                    if (this.rgbMapInt == null) {
                        throw new IllegalStateException("colormap == null");
                    }
                    n = (this.rgbMapInt[i] >> 16 & 0xFF);
                    n2 = (this.rgbMapInt[i] >> 8 & 0xFF);
                    n3 = (this.rgbMapInt[i] & 0xFF);
                }
                final int n4 = n - 4;
                final int n5 = n2 - 4;
                final int n6 = n3 - 4;
                int n7 = n4 * n4 + n5 * n5 + n6 * n6;
                final int n8 = 2 * (64 - (n << 3));
                final int n9 = 2 * (64 - (n2 << 3));
                final int n10 = 2 * (64 - (n3 << 3));
                int n11 = 0;
                for (int j = 0, n12 = n8; j < 32; ++j, n12 += 128) {
                    int k = 0;
                    int n13 = n7;
                    for (int n14 = n9; k < 32; ++k, n14 += 128) {
                        int l = 0;
                        int n15 = n13;
                        for (int n16 = n10; l < 32; ++l, ++n11, n16 += 128) {
                            if (i == 0 || array[n11] > n15) {
                                array[n11] = n15;
                                this.inverseRGB[n11] = (byte)i;
                            }
                            n15 += n16;
                        }
                        n13 += n14;
                    }
                    n7 += n12;
                }
            }
        }
    }
    
    public final int getIndexNearest(final int n) {
        return this.inverseRGB[(n >> 9 & 0x7C00) + (n >> 6 & 0x3E0) + (n >> 3 & 0x1F)] & 0xFF;
    }
    
    public final int getIndexNearest(final int n, final int n2, final int n3) {
        return this.inverseRGB[(n << 7 & 0x7C00) + (n2 << 2 & 0x3E0) + (n3 >> 3 & 0x1F)] & 0xFF;
    }
}
