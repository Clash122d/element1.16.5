// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils;

public final class Maths
{
    private static final int SIN_BITS;
    private static final int SIN_MASK;
    private static final int SIN_COUNT;
    private static final float radFull;
    private static final float radToIndex;
    private static final float degFull;
    private static final float degToIndex;
    private static final float DISTANCE = 0.5f;
    private static final float[] sin;
    private static final float[] cos;
    
    public static float sin(final float rad) {
        return Maths.sin[(int)(rad * Maths.radToIndex) & Maths.SIN_MASK];
    }
    
    public static float cos(final float rad) {
        return Maths.cos[(int)(rad * Maths.radToIndex) & Maths.SIN_MASK];
    }
    
    public static float toRadians(final double degree) {
        return (float)Math.toRadians(degree);
    }
    
    private Maths() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    static {
        SIN_BITS = 12;
        SIN_MASK = ~(-1 << Maths.SIN_BITS);
        SIN_COUNT = Maths.SIN_MASK + 1;
        radFull = 6.2831855f;
        degFull = 360.0f;
        radToIndex = Maths.SIN_COUNT / Maths.radFull;
        degToIndex = Maths.SIN_COUNT / Maths.degFull;
        sin = new float[Maths.SIN_COUNT];
        cos = new float[Maths.SIN_COUNT];
        for (int i = 0; i < Maths.SIN_COUNT; ++i) {
            Maths.sin[i] = (float)Math.sin((i + 0.5f) / Maths.SIN_COUNT * Maths.radFull);
            Maths.cos[i] = (float)Math.cos((i + 0.5f) / Maths.SIN_COUNT * Maths.radFull);
        }
        for (int i = 0; i < 360; i += 90) {
            Maths.sin[(int)(i * Maths.degToIndex) & Maths.SIN_MASK] = (float)Math.sin(i * 3.141592653589793 / 180.0);
            Maths.cos[(int)(i * Maths.degToIndex) & Maths.SIN_MASK] = (float)Math.cos(i * 3.141592653589793 / 180.0);
        }
    }
}
