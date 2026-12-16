// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

public class CachedMathMan
{
    private static final int ATAN2_BITS = 7;
    private static final int ATAN2_BITS2 = 14;
    private static final int ATAN2_MASK = 16383;
    private static final int ATAN2_COUNT = 16384;
    private static final int ATAN2_DIM;
    private static final float INV_ATAN2_DIM_MINUS_1;
    private static final float[] atan2;
    private static final float[] ANGLES;
    private static final char[] SQRT;
    
    protected static int usqrt(final int i) {
        return CachedMathMan.SQRT[i];
    }
    
    protected static float sinInexact(final double paramFloat) {
        return CachedMathMan.ANGLES[(int)(paramFloat * 10430.3779296875) & 0xFFFF];
    }
    
    protected static float cosInexact(final double paramFloat) {
        return CachedMathMan.ANGLES[(int)(paramFloat * 10430.3779296875 + 16384.0) & 0xFFFF];
    }
    
    protected static float atan2(float i, float j) {
        float mul;
        float add;
        if (j < 0.0f) {
            if (i < 0.0f) {
                j = -j;
                i = -i;
                mul = 1.0f;
            }
            else {
                j = -j;
                mul = -1.0f;
            }
            add = -3.1415927f;
        }
        else {
            if (i < 0.0f) {
                i = -i;
                mul = -1.0f;
            }
            else {
                mul = 1.0f;
            }
            add = 0.0f;
        }
        final float invDiv = 1.0f / (Math.max(j, i) * CachedMathMan.INV_ATAN2_DIM_MINUS_1);
        final int xi = (int)(j * invDiv);
        final int yi = (int)(i * invDiv);
        return (CachedMathMan.atan2[yi * CachedMathMan.ATAN2_DIM + xi] + add) * mul;
    }
    
    static {
        ATAN2_DIM = (int)Math.sqrt(16384.0);
        INV_ATAN2_DIM_MINUS_1 = 1.0f / (CachedMathMan.ATAN2_DIM - 1);
        atan2 = new float[16384];
        for (int i = 0; i < CachedMathMan.ATAN2_DIM; ++i) {
            for (int j = 0; j < CachedMathMan.ATAN2_DIM; ++j) {
                final float x0 = i / (float)CachedMathMan.ATAN2_DIM;
                final float y0 = j / (float)CachedMathMan.ATAN2_DIM;
                CachedMathMan.atan2[j * CachedMathMan.ATAN2_DIM + i] = (float)Math.atan2(y0, x0);
            }
        }
        ANGLES = new float[65536];
        for (int i = 0; i < 65536; ++i) {
            CachedMathMan.ANGLES[i] = (float)Math.sin(i * 3.141592653589793 * 2.0 / 65536.0);
        }
        SQRT = new char[65536];
        for (int i = 0; i < CachedMathMan.SQRT.length; ++i) {
            CachedMathMan.SQRT[i] = (char)Math.round(Math.sqrt(i));
        }
    }
}
