// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

public final class MathHelper
{
    private MathHelper() {
    }
    
    public static int ceilingPowerOfTwo(final int value) {
        return 1 << -Integer.numberOfLeadingZeros(value - 1);
    }
    
    public static int divideRoundingUp(final int numerator, final int denominator) {
        return (numerator + denominator - 1) / denominator;
    }
}
