// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.awt.image.RGBImageFilter;

public class BrightnessContrastFilter extends RGBImageFilter
{
    private final int[] LUT;
    
    public BrightnessContrastFilter() {
        this(0.3f, 0.3f);
    }
    
    public BrightnessContrastFilter(final float n, final float n2) {
        this.canFilterIndexColorModel = true;
        this.LUT = createLUT(n, n2);
    }
    
    private static int[] createLUT(final float n, final float n2) {
        final int[] array = new int[256];
        final double n3 = (n2 > 0.0f) ? (Math.pow(n2, 7.0) * 127.0) : n2;
        final double n4 = n + 1.0;
        for (int i = 0; i < 256; ++i) {
            array[i] = clamp((int)(127.5 * n4 + (i - 127) * (n3 + 1.0)));
        }
        if (n2 == 1.0f) {
            array[127] = array[126];
        }
        return array;
    }
    
    private static int clamp(final int n) {
        if (n < 0) {
            return 0;
        }
        if (n > 255) {
            return 255;
        }
        return n;
    }
    
    @Override
    public int filterRGB(final int n, final int n2, final int n3) {
        return (n3 & 0xFF000000) | this.LUT[n3 >> 16 & 0xFF] << 16 | this.LUT[n3 >> 8 & 0xFF] << 8 | this.LUT[n3 & 0xFF];
    }
}
