// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.random;

import ia.sh.org.apache.commons.math3.exception.OutOfRangeException;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.util.FastMath;
import java.io.Serializable;

public abstract class BitsStreamGenerator implements RandomGenerator, Serializable
{
    private static final long serialVersionUID = 20130104L;
    private double nextGaussian;
    
    public BitsStreamGenerator() {
        this.nextGaussian = Double.NaN;
    }
    
    public abstract void setSeed(final int p0);
    
    public abstract void setSeed(final int[] p0);
    
    public abstract void setSeed(final long p0);
    
    protected abstract int next(final int p0);
    
    public boolean nextBoolean() {
        return this.next(1) != 0;
    }
    
    public double nextDouble() {
        return ((long)this.next(26) << 26 | (long)this.next(26)) * 2.220446049250313E-16;
    }
    
    public float nextFloat() {
        return this.next(23) * 1.1920929E-7f;
    }
    
    public double nextGaussian() {
        double nextGaussian;
        if (Double.isNaN(this.nextGaussian)) {
            final double nextDouble = this.nextDouble();
            final double nextDouble2 = this.nextDouble();
            final double n = 6.283185307179586 * nextDouble;
            final double sqrt = FastMath.sqrt(-2.0 * FastMath.log(nextDouble2));
            nextGaussian = sqrt * FastMath.cos(n);
            this.nextGaussian = sqrt * FastMath.sin(n);
        }
        else {
            nextGaussian = this.nextGaussian;
            this.nextGaussian = Double.NaN;
        }
        return nextGaussian;
    }
    
    public int nextInt() {
        return this.next(32);
    }
    
    public int nextInt(final int i) {
        if (i <= 0) {
            throw new NotStrictlyPositiveException(i);
        }
        if ((i & -i) == i) {
            return (int)(i * (long)this.next(31) >> 31);
        }
        int next;
        int n;
        do {
            next = this.next(31);
            n = next % i;
        } while (next - n + (i - 1) < 0);
        return n;
    }
    
    public long nextLong() {
        return (long)this.next(32) << 32 | ((long)this.next(32) & 0xFFFFFFFFL);
    }
    
    public long nextLong(final long l) {
        if (l > 0L) {
            long n;
            long n2;
            do {
                n = ((long)this.next(31) << 32 | ((long)this.next(32) & 0xFFFFFFFFL));
                n2 = n % l;
            } while (n - n2 + (l - 1L) < 0L);
            return n2;
        }
        throw new NotStrictlyPositiveException(l);
    }
    
    public void clear() {
        this.nextGaussian = Double.NaN;
    }
    
    public void nextBytes(final byte[] array) {
        this.nextBytesFill(array, 0, array.length);
    }
    
    public void nextBytes(final byte[] array, final int i, final int j) {
        if (i < 0 || i >= array.length) {
            throw new OutOfRangeException(i, 0, array.length);
        }
        if (j < 0 || j > array.length - i) {
            throw new OutOfRangeException(j, 0, array.length - i);
        }
        this.nextBytesFill(array, i, j);
    }
    
    private void nextBytesFill(final byte[] array, final int n, final int n2) {
        int i;
        int next;
        for (i = n; i < i + (n2 & 0x7FFFFFFC); array[i++] = (byte)next, array[i++] = (byte)(next >>> 8), array[i++] = (byte)(next >>> 16), array[i++] = (byte)(next >>> 24)) {
            next = this.next(32);
        }
        final int n3 = n + n2;
        if (i < n3) {
            int next2 = this.next(32);
            while (true) {
                array[i++] = (byte)next2;
                if (i >= n3) {
                    break;
                }
                next2 >>>= 8;
            }
        }
    }
}
