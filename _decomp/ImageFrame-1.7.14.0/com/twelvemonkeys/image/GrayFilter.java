// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.awt.image.RGBImageFilter;

public class GrayFilter extends RGBImageFilter
{
    private int low;
    private float range;
    
    public GrayFilter() {
        this.canFilterIndexColorModel = true;
        this.low = 0;
        this.range = 1.0f;
    }
    
    public GrayFilter(float n, float n2) {
        this.canFilterIndexColorModel = true;
        this.low = 0;
        this.range = 1.0f;
        if (n > n2) {
            n = 0.0f;
        }
        if (n < 0.0f) {
            n = 0.0f;
        }
        else if (n > 1.0f) {
            n = 1.0f;
        }
        if (n2 < 0.0f) {
            n2 = 0.0f;
        }
        else if (n2 > 1.0f) {
            n2 = 1.0f;
        }
        this.low = (int)(n * 255.0f);
        this.range = n2 - n;
    }
    
    public GrayFilter(final int n, final int n2) {
        this(n / 255.0f, n2 / 255.0f);
    }
    
    @Override
    public int filterRGB(final int n, final int n2, final int n3) {
        int n4 = (222 * (n3 >> 16 & 0xFF) + 707 * (n3 >> 8 & 0xFF) + 71 * (n3 & 0xFF)) / 1000;
        if (this.range != 1.0f) {
            n4 = this.low + (int)(n4 * this.range);
        }
        return (n3 & 0xFF000000) | n4 << 16 | n4 << 8 | n4;
    }
}
