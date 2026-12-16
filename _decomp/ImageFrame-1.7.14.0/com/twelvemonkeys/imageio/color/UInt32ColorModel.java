// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.color;

import java.awt.color.ColorSpace;
import java.awt.image.ComponentColorModel;

public final class UInt32ColorModel extends ComponentColorModel
{
    public UInt32ColorModel(final ColorSpace colorSpace, final boolean hasAlpha, final boolean isAlphaPremultiplied) {
        super(colorSpace, hasAlpha, isAlphaPremultiplied, hasAlpha ? 3 : 1, 3);
    }
    
    @Override
    public float[] getNormalizedComponents(final Object o, float[] array, final int n) {
        final int numComponents = this.getNumComponents();
        if (array == null) {
            array = new float[numComponents + n];
        }
        final int[] array2 = (int[])o;
        for (int i = 0, n2 = n; i < numComponents; ++i, ++n2) {
            array[n2] = ((long)array2[i] & 0xFFFFFFFFL) / (float)((1L << this.getComponentSize(i)) - 1L);
        }
        final int numColorComponents = this.getNumColorComponents();
        if (this.hasAlpha() && this.isAlphaPremultiplied()) {
            final float n3 = array[numColorComponents + n];
            if (n3 != 0.0f) {
                final float n4 = 1.0f / n3;
                for (int j = n; j < numColorComponents + n; ++j) {
                    final float[] array3 = array;
                    final int n5 = j;
                    array3[n5] *= n4;
                }
            }
        }
        return array;
    }
}
