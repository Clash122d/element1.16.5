// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.random;

import java.util.Random;
import java.security.SecureRandom;
import java.util.Collection;
import ia.sh.org.apache.commons.math3.util.MathArrays;
import ia.sh.org.apache.commons.math3.exception.NotANumberException;
import ia.sh.org.apache.commons.math3.exception.NotFiniteNumberException;
import ia.sh.org.apache.commons.math3.distribution.FDistribution;
import ia.sh.org.apache.commons.math3.distribution.ChiSquaredDistribution;
import ia.sh.org.apache.commons.math3.distribution.CauchyDistribution;
import ia.sh.org.apache.commons.math3.distribution.BinomialDistribution;
import ia.sh.org.apache.commons.math3.distribution.BetaDistribution;
import ia.sh.org.apache.commons.math3.distribution.ZipfDistribution;
import ia.sh.org.apache.commons.math3.distribution.WeibullDistribution;
import ia.sh.org.apache.commons.math3.distribution.TDistribution;
import ia.sh.org.apache.commons.math3.distribution.PascalDistribution;
import ia.sh.org.apache.commons.math3.distribution.HypergeometricDistribution;
import ia.sh.org.apache.commons.math3.distribution.GammaDistribution;
import ia.sh.org.apache.commons.math3.distribution.ExponentialDistribution;
import ia.sh.org.apache.commons.math3.distribution.PoissonDistribution;
import java.security.NoSuchAlgorithmException;
import ia.sh.org.apache.commons.math3.exception.MathInternalError;
import java.security.MessageDigest;
import ia.sh.org.apache.commons.math3.exception.NumberIsTooLargeException;
import ia.sh.org.apache.commons.math3.distribution.UniformIntegerDistribution;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import java.io.Serializable;

public class RandomDataGenerator implements RandomData, Serializable
{
    private static final long serialVersionUID = -626730818244969716L;
    private RandomGenerator rand;
    private RandomGenerator secRand;
    
    public RandomDataGenerator() {
        this.rand = null;
        this.secRand = null;
    }
    
    public RandomDataGenerator(final RandomGenerator rand) {
        this.rand = null;
        this.secRand = null;
        this.rand = rand;
    }
    
    public String nextHexString(final int n) {
        if (n <= 0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.LENGTH, n);
        }
        final RandomGenerator randomGenerator = this.getRandomGenerator();
        final StringBuilder sb = new StringBuilder();
        final byte[] array = new byte[n / 2 + 1];
        randomGenerator.nextBytes(array);
        for (int i = 0; i < array.length; ++i) {
            String s = Integer.toHexString(array[i] + 128);
            if (s.length() == 1) {
                s = "0" + s;
            }
            sb.append(s);
        }
        return sb.toString().substring(0, n);
    }
    
    public int nextInt(final int n, final int n2) {
        return new UniformIntegerDistribution(this.getRandomGenerator(), n, n2).sample();
    }
    
    public long nextLong(final long l, final long i) {
        if (l >= i) {
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_BOUND_NOT_BELOW_UPPER_BOUND, l, i, false);
        }
        final long n = i - l + 1L;
        if (n <= 0L) {
            final RandomGenerator randomGenerator = this.getRandomGenerator();
            long nextLong;
            do {
                nextLong = randomGenerator.nextLong();
            } while (nextLong < l || nextLong > i);
            return nextLong;
        }
        if (n < 2147483647L) {
            return l + this.getRandomGenerator().nextInt((int)n);
        }
        return l + nextLong(this.getRandomGenerator(), n);
    }
    
    private static long nextLong(final RandomGenerator randomGenerator, final long l) {
        if (l > 0L) {
            final byte[] array = new byte[8];
            long n;
            long n2;
            do {
                randomGenerator.nextBytes(array);
                long n3 = 0L;
                final byte[] array2 = array;
                for (int length = array2.length, i = 0; i < length; ++i) {
                    n3 = (n3 << 8 | ((long)array2[i] & 0xFFL));
                }
                n = (n3 & Long.MAX_VALUE);
                n2 = n % l;
            } while (n - n2 + (l - 1L) < 0L);
            return n2;
        }
        throw new NotStrictlyPositiveException(l);
    }
    
    public String nextSecureHexString(final int n) {
        if (n <= 0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.LENGTH, n);
        }
        final RandomGenerator secRan = this.getSecRan();
        MessageDigest instance;
        try {
            instance = MessageDigest.getInstance("SHA-1");
        }
        catch (final NoSuchAlgorithmException ex) {
            throw new MathInternalError(ex);
        }
        instance.reset();
        final int n2 = n / 40 + 1;
        final StringBuilder sb = new StringBuilder();
        for (int i = 1; i < n2 + 1; ++i) {
            final byte[] input = new byte[40];
            secRan.nextBytes(input);
            instance.update(input);
            final byte[] digest = instance.digest();
            for (int j = 0; j < digest.length; ++j) {
                String s = Integer.toHexString(digest[j] + 128);
                if (s.length() == 1) {
                    s = "0" + s;
                }
                sb.append(s);
            }
        }
        return sb.toString().substring(0, n);
    }
    
    public int nextSecureInt(final int n, final int n2) {
        return new UniformIntegerDistribution(this.getSecRan(), n, n2).sample();
    }
    
    public long nextSecureLong(final long l, final long i) {
        if (l >= i) {
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_BOUND_NOT_BELOW_UPPER_BOUND, l, i, false);
        }
        final RandomGenerator secRan = this.getSecRan();
        final long n = i - l + 1L;
        if (n <= 0L) {
            long nextLong;
            do {
                nextLong = secRan.nextLong();
            } while (nextLong < l || nextLong > i);
            return nextLong;
        }
        if (n < 2147483647L) {
            return l + secRan.nextInt((int)n);
        }
        return l + nextLong(secRan, n);
    }
    
    public long nextPoisson(final double n) {
        return new PoissonDistribution(this.getRandomGenerator(), n, 1.0E-12, 10000000).sample();
    }
    
    public double nextGaussian(final double n, final double d) {
        if (d <= 0.0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.STANDARD_DEVIATION, d);
        }
        return d * this.getRandomGenerator().nextGaussian() + n;
    }
    
    public double nextExponential(final double n) {
        return new ExponentialDistribution(this.getRandomGenerator(), n, 1.0E-9).sample();
    }
    
    public double nextGamma(final double n, final double n2) {
        return new GammaDistribution(this.getRandomGenerator(), n, n2, 1.0E-9).sample();
    }
    
    public int nextHypergeometric(final int n, final int n2, final int n3) {
        return new HypergeometricDistribution(this.getRandomGenerator(), n, n2, n3).sample();
    }
    
    public int nextPascal(final int n, final double n2) {
        return new PascalDistribution(this.getRandomGenerator(), n, n2).sample();
    }
    
    public double nextT(final double n) {
        return new TDistribution(this.getRandomGenerator(), n, 1.0E-9).sample();
    }
    
    public double nextWeibull(final double n, final double n2) {
        return new WeibullDistribution(this.getRandomGenerator(), n, n2, 1.0E-9).sample();
    }
    
    public int nextZipf(final int n, final double n2) {
        return new ZipfDistribution(this.getRandomGenerator(), n, n2).sample();
    }
    
    public double nextBeta(final double n, final double n2) {
        return new BetaDistribution(this.getRandomGenerator(), n, n2, 1.0E-9).sample();
    }
    
    public int nextBinomial(final int n, final double n2) {
        return new BinomialDistribution(this.getRandomGenerator(), n, n2).sample();
    }
    
    public double nextCauchy(final double n, final double n2) {
        return new CauchyDistribution(this.getRandomGenerator(), n, n2, 1.0E-9).sample();
    }
    
    public double nextChiSquare(final double n) {
        return new ChiSquaredDistribution(this.getRandomGenerator(), n, 1.0E-9).sample();
    }
    
    public double nextF(final double n, final double n2) {
        return new FDistribution(this.getRandomGenerator(), n, n2, 1.0E-9).sample();
    }
    
    public double nextUniform(final double n, final double n2) {
        return this.nextUniform(n, n2, false);
    }
    
    public double nextUniform(final double n, final double n2, final boolean b) {
        if (n >= n2) {
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_BOUND_NOT_BELOW_UPPER_BOUND, n, n2, false);
        }
        if (Double.isInfinite(n)) {
            throw new NotFiniteNumberException(LocalizedFormats.INFINITE_BOUND, n, new Object[0]);
        }
        if (Double.isInfinite(n2)) {
            throw new NotFiniteNumberException(LocalizedFormats.INFINITE_BOUND, n2, new Object[0]);
        }
        if (Double.isNaN(n) || Double.isNaN(n2)) {
            throw new NotANumberException();
        }
        RandomGenerator randomGenerator;
        double n3;
        for (randomGenerator = this.getRandomGenerator(), n3 = randomGenerator.nextDouble(); !b && n3 <= 0.0; n3 = randomGenerator.nextDouble()) {}
        return n3 * n2 + (1.0 - n3) * n;
    }
    
    public int[] nextPermutation(final int i, final int n) {
        if (n > i) {
            throw new NumberIsTooLargeException(LocalizedFormats.PERMUTATION_EXCEEDS_N, n, i, true);
        }
        if (n <= 0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.PERMUTATION_SIZE, n);
        }
        final int[] natural = MathArrays.natural(i);
        MathArrays.shuffle(natural, this.getRandomGenerator());
        return MathArrays.copyOf(natural, n);
    }
    
    public Object[] nextSample(final Collection<?> collection, final int n) {
        final int size = collection.size();
        if (n > size) {
            throw new NumberIsTooLargeException(LocalizedFormats.SAMPLE_SIZE_EXCEEDS_COLLECTION_SIZE, n, size, true);
        }
        if (n <= 0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.NUMBER_OF_SAMPLES, n);
        }
        final Object[] array = collection.toArray();
        final int[] nextPermutation = this.nextPermutation(size, n);
        final Object[] array2 = new Object[n];
        for (int i = 0; i < n; ++i) {
            array2[i] = array[nextPermutation[i]];
        }
        return array2;
    }
    
    public void reSeed(final long seed) {
        this.getRandomGenerator().setSeed(seed);
    }
    
    public void reSeedSecure() {
        this.getSecRan().setSeed(System.currentTimeMillis());
    }
    
    public void reSeedSecure(final long seed) {
        this.getSecRan().setSeed(seed);
    }
    
    public void reSeed() {
        this.getRandomGenerator().setSeed(System.currentTimeMillis() + System.identityHashCode(this));
    }
    
    public void setSecureAlgorithm(final String algorithm, final String provider) {
        this.secRand = RandomGeneratorFactory.createRandomGenerator(SecureRandom.getInstance(algorithm, provider));
    }
    
    public RandomGenerator getRandomGenerator() {
        if (this.rand == null) {
            this.initRan();
        }
        return this.rand;
    }
    
    private void initRan() {
        this.rand = new Well19937c(System.currentTimeMillis() + System.identityHashCode(this));
    }
    
    private RandomGenerator getSecRan() {
        if (this.secRand == null) {
            (this.secRand = RandomGeneratorFactory.createRandomGenerator(new SecureRandom())).setSeed(System.currentTimeMillis() + System.identityHashCode(this));
        }
        return this.secRand;
    }
}
