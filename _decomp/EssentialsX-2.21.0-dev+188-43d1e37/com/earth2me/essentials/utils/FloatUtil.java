// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.utils;

public final class FloatUtil
{
    private FloatUtil() {
    }
    
    public static float parseFloat(final String s) throws NumberFormatException {
        final float f = Float.parseFloat(s);
        if (Float.isNaN(f)) {
            throw new NumberFormatException("NaN is not valid");
        }
        if (Float.isInfinite(f)) {
            throw new NumberFormatException("Infinity is not valid");
        }
        return f;
    }
    
    public static double parseDouble(final String s) throws NumberFormatException {
        final double d = Double.parseDouble(s);
        if (Double.isNaN(d)) {
            throw new NumberFormatException("NaN is not valid");
        }
        if (Double.isInfinite(d)) {
            throw new NumberFormatException("Infinity is not valid");
        }
        return d;
    }
}
