// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.color;

import java.awt.color.ColorSpace;

final class CMYKColorSpace extends ColorSpace
{
    static final ColorSpace INSTANCE;
    final ColorSpace sRGB;
    
    private CMYKColorSpace() {
        super(9, 4);
        this.sRGB = ColorSpace.getInstance(1000);
    }
    
    public static ColorSpace getInstance() {
        return CMYKColorSpace.INSTANCE;
    }
    
    @Override
    public float[] toRGB(final float[] array) {
        return new float[] { (1.0f - array[0]) * (1.0f - array[3]), (1.0f - array[1]) * (1.0f - array[3]), (1.0f - array[2]) * (1.0f - array[3]) };
    }
    
    @Override
    public float[] fromRGB(final float[] array) {
        final float a = 1.0f - array[0];
        final float a2 = 1.0f - array[1];
        final float b = 1.0f - array[2];
        final float min = Math.min(a, Math.min(a2, b));
        return new float[] { a - min, a2 - min, b - min, min };
    }
    
    @Override
    public float[] toCIEXYZ(final float[] array) {
        return this.sRGB.toCIEXYZ(this.toRGB(array));
    }
    
    @Override
    public float[] fromCIEXYZ(final float[] array) {
        return this.sRGB.fromCIEXYZ(this.fromRGB(array));
    }
    
    static {
        INSTANCE = new CMYKColorSpace();
    }
}
