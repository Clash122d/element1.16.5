// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.color;

import java.awt.Color;

public final class ColorUtil
{
    private ColorUtil() {
    }
    
    public static Color lightenColor(final Color col, final float factor) {
        float[] cols = new float[4];
        cols = col.getRGBComponents(cols);
        if (factor > 0.0f) {
            final float[] array = cols;
            final int n = 0;
            array[n] += (float)((1.0 - cols[0]) * factor);
            final float[] array2 = cols;
            final int n2 = 1;
            array2[n2] += (float)((1.0 - cols[1]) * factor);
            final float[] array3 = cols;
            final int n3 = 2;
            array3[n3] += (float)((1.0 - cols[2]) * factor);
        }
        else {
            final float[] array4 = cols;
            final int n4 = 0;
            array4[n4] -= cols[0] * -factor;
            final float[] array5 = cols;
            final int n5 = 1;
            array5[n5] -= cols[1] * -factor;
            final float[] array6 = cols;
            final int n6 = 2;
            array6[n6] -= cols[2] * -factor;
        }
        return new Color(cols[0], cols[1], cols[2], cols[3]);
    }
    
    public static boolean isGray(final Color col) {
        return col.getRed() == col.getBlue() && col.getRed() == col.getGreen();
    }
    
    public static Color toCMYKGrayColor(final float black) {
        final float[] cmyk = { 0.0f, 0.0f, 0.0f, 1.0f - black };
        return DeviceCMYKColorSpace.createCMYKColor(cmyk);
    }
    
    public static Color toSRGBColor(final Color col) {
        if (col.getColorSpace().isCS_sRGB()) {
            return col;
        }
        float[] comps = col.getColorComponents(null);
        final float[] srgb = col.getColorSpace().toRGB(comps);
        comps = col.getComponents(null);
        final float alpha = comps[comps.length - 1];
        return new Color(srgb[0], srgb[1], srgb[2], alpha);
    }
    
    public static boolean isSameColor(final Color col1, final Color col2) {
        if (!col1.equals(col2)) {
            return false;
        }
        Class<?> cl1 = col1.getClass();
        if (col1 instanceof ColorWithAlternatives && !((ColorWithAlternatives)col1).hasAlternativeColors()) {
            cl1 = Color.class;
        }
        Class<?> cl2 = col2.getClass();
        if (col2 instanceof ColorWithAlternatives && !((ColorWithAlternatives)col2).hasAlternativeColors()) {
            cl2 = Color.class;
        }
        if (cl1 != cl2) {
            return false;
        }
        if (!col1.getColorSpace().equals(col2.getColorSpace())) {
            return false;
        }
        final float[] comps1 = col1.getComponents(null);
        final float[] comps2 = col2.getComponents(null);
        if (comps1.length != comps2.length) {
            return false;
        }
        for (int i = 0, c = comps1.length; i < c; ++i) {
            if (comps1[i] != comps2[i]) {
                return false;
            }
        }
        if (col1 instanceof ColorWithAlternatives && col2 instanceof ColorWithAlternatives) {
            final ColorWithAlternatives ca1 = (ColorWithAlternatives)col1;
            final ColorWithAlternatives ca2 = (ColorWithAlternatives)col2;
            return ca1.hasSameAlternativeColors(ca2);
        }
        return true;
    }
}
