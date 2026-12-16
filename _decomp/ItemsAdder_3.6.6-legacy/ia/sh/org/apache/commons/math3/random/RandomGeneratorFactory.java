// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.random;

import java.util.Random;

public class RandomGeneratorFactory
{
    private RandomGeneratorFactory() {
    }
    
    public static RandomGenerator createRandomGenerator(final Random random) {
        return new RandomGeneratorFactory$1(random);
    }
    
    public static long convertToLong(final int[] array) {
        long n = 0L;
        for (int length = array.length, i = 0; i < length; ++i) {
            n = n * 4294967291L + array[i];
        }
        return n;
    }
}
