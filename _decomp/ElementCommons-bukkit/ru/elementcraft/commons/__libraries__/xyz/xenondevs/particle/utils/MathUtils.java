// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils;

import java.util.Random;

public final class MathUtils
{
    public static final Random RANDOM;
    
    public static int generateRandomInteger(final int minimum, final int maximum) {
        return minimum + (int)(MathUtils.RANDOM.nextDouble() * (maximum - minimum + 1));
    }
    
    public static int getMaxOrMin(final int value, final int max, final int min) {
        return (value < max) ? Math.max(value, min) : max;
    }
    
    static {
        RANDOM = new Random();
    }
}
