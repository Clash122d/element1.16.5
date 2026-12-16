// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.lossless;

import com.twelvemonkeys.lang.Validate;

final class ColorCache
{
    private final int[] colors;
    private final int hashShift;
    private static final long K_HASH_MUL = 506832829L;
    
    private static int hashPix(final int n, final int n2) {
        return (int)((n * 506832829L & 0xFFFFFFFFL) >> n2);
    }
    
    ColorCache(final int n) {
        Validate.isTrue(n > 0, "hasBits must > 0");
        this.colors = new int[1 << n];
        this.hashShift = 32 - n;
    }
    
    int lookup(final int n) {
        return this.colors[n];
    }
    
    void set(final int n, final int n2) {
        this.colors[n] = n2;
    }
    
    void insert(final int n) {
        this.colors[this.index(n)] = n;
    }
    
    int index(final int n) {
        return hashPix(n, this.hashShift);
    }
    
    int contains(final int n) {
        final int index = this.index(n);
        return (this.colors[index] == n) ? index : -1;
    }
}
