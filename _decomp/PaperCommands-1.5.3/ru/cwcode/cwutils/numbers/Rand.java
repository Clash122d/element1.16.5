// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.numbers;

import java.util.concurrent.ThreadLocalRandom;

public class Rand
{
    public static int ofInt(final int max) {
        return ofInt(0, max);
    }
    
    public static int ofInt(final int min, final int max) {
        if (min >= max) {
            return max;
        }
        return ThreadLocalRandom.current().nextInt(min, max);
    }
    
    public static long ofLong(final long max) {
        return ofLong(0L, max);
    }
    
    public static long ofLong(final long min, final long max) {
        if (min >= max) {
            return max;
        }
        return ThreadLocalRandom.current().nextLong(min, max);
    }
    
    public static float ofFloat(final float max) {
        return ofFloat(0.0f, max);
    }
    
    public static float ofFloat(final float min, final float max) {
        if (min >= max) {
            return max;
        }
        return ThreadLocalRandom.current().nextFloat(min, max);
    }
    
    public static double ofDouble(final double max) {
        return ofDouble(0.0, max);
    }
    
    public static double ofDouble(final double min, final double max) {
        if (min >= max) {
            return max;
        }
        return ThreadLocalRandom.current().nextDouble(min, max);
    }
    
    public static boolean bool() {
        return ThreadLocalRandom.current().nextBoolean();
    }
    
    public static boolean testChance(final double chance) {
        return chance >= 1.0 || (chance > 0.0 && ThreadLocalRandom.current().nextDouble() < chance);
    }
}
