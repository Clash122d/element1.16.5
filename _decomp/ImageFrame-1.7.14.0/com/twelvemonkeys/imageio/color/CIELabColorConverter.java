// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.color;

import com.twelvemonkeys.lang.Validate;

public final class CIELabColorConverter
{
    private final float[] whitePoint;
    
    public CIELabColorConverter(final Illuminant illuminant) {
        this.whitePoint = Validate.notNull(illuminant, "illuminant").getWhitePoint();
    }
    
    private float clamp(final float n) {
        if (n < 0.0f) {
            return 0.0f;
        }
        if (n > 255.0f) {
            return 255.0f;
        }
        return n;
    }
    
    public void toRGB(final float n, final float n2, final float n3, final float[] array) {
        this.XYZtoRGB(this.LABtoXYZ(n, n2, n3, array), array);
    }
    
    private float[] LABtoXYZ(final float n, final float n2, final float n3, final float[] array) {
        final float n4 = (n + 16.0f) / 116.0f;
        final float n5 = n4 * n4 * n4;
        final float n6 = n2 / 500.0f + n4;
        final float n7 = n6 * n6 * n6;
        final float n8 = n4 - n3 / 200.0f;
        final float n9 = n8 * n8 * n8;
        float n10;
        if (n5 > 0.008856f) {
            n10 = n5;
        }
        else {
            n10 = (n4 - 0.13793103f) / 7.787f;
        }
        float n11;
        if (n7 > 0.008856f) {
            n11 = n7;
        }
        else {
            n11 = (n6 - 0.13793103f) / 7.787f;
        }
        float n12;
        if (n9 > 0.008856f) {
            n12 = n9;
        }
        else {
            n12 = (n8 - 0.13793103f) / 7.787f;
        }
        array[0] = n11 * this.whitePoint[0];
        array[1] = n10 * this.whitePoint[1];
        array[2] = n12 * this.whitePoint[2];
        return array;
    }
    
    private float[] XYZtoRGB(final float[] array, final float[] array2) {
        return this.XYZtoRGB(array[0], array[1], array[2], array2);
    }
    
    private float[] XYZtoRGB(final float n, final float n2, final float n3, final float[] array) {
        final float n4 = n / 100.0f;
        final float n5 = n2 / 100.0f;
        final float n6 = n3 / 100.0f;
        final float n7 = n4 * 3.2406f + n5 * -1.5372f + n6 * -0.4986f;
        final float n8 = n4 * -0.9689f + n5 * 1.8758f + n6 * 0.0415f;
        final float n9 = n4 * 0.0557f + n5 * -0.204f + n6 * 1.057f;
        float n10;
        if (n7 > 0.0031308f) {
            n10 = 1.055f * (float)pow(n7, 0.4166666666666667) - 0.055f;
        }
        else {
            n10 = n7 * 12.92f;
        }
        float n11;
        if (n8 > 0.0031308f) {
            n11 = 1.055f * (float)pow(n8, 0.4166666666666667) - 0.055f;
        }
        else {
            n11 = n8 * 12.92f;
        }
        float n12;
        if (n9 > 0.0031308f) {
            n12 = 1.055f * (float)pow(n9, 0.4166666666666667) - 0.055f;
        }
        else {
            n12 = n9 * 12.92f;
        }
        array[0] = this.clamp(n10 * 255.0f);
        array[1] = this.clamp(n11 * 255.0f);
        array[2] = this.clamp(n12 * 255.0f);
        return array;
    }
    
    static double pow(final double value, final double n) {
        return Double.longBitsToDouble((long)(n * (Double.doubleToLongBits(value) - 4606921280493453312L)) + 4606921280493453312L);
    }
    
    public enum Illuminant
    {
        D50(new float[] { 96.4212f, 100.0f, 82.5188f }), 
        D65(new float[] { 95.0429f, 100.0f, 108.89f });
        
        private final float[] whitePoint;
        
        private Illuminant(final float[] array) {
            this.whitePoint = Validate.isTrue(array != null && array.length == 3, array, "Bad white point definition: %s");
        }
        
        public float[] getWhitePoint() {
            return this.whitePoint;
        }
    }
}
