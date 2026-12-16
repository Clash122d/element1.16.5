// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.random;

import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import java.util.Random;

final class RandomGeneratorFactory$1 implements RandomGenerator
{
    final /* synthetic */ Random val$rng;
    
    RandomGeneratorFactory$1(final Random val$rng) {
        this.val$rng = val$rng;
    }
    
    public void setSeed(final int n) {
        this.val$rng.setSeed(n);
    }
    
    public void setSeed(final int[] array) {
        this.val$rng.setSeed(RandomGeneratorFactory.convertToLong(array));
    }
    
    public void setSeed(final long seed) {
        this.val$rng.setSeed(seed);
    }
    
    public void nextBytes(final byte[] bytes) {
        this.val$rng.nextBytes(bytes);
    }
    
    public int nextInt() {
        return this.val$rng.nextInt();
    }
    
    public int nextInt(final int n) {
        if (n <= 0) {
            throw new NotStrictlyPositiveException(n);
        }
        return this.val$rng.nextInt(n);
    }
    
    public long nextLong() {
        return this.val$rng.nextLong();
    }
    
    public boolean nextBoolean() {
        return this.val$rng.nextBoolean();
    }
    
    public float nextFloat() {
        return this.val$rng.nextFloat();
    }
    
    public double nextDouble() {
        return this.val$rng.nextDouble();
    }
    
    public double nextGaussian() {
        return this.val$rng.nextGaussian();
    }
}
