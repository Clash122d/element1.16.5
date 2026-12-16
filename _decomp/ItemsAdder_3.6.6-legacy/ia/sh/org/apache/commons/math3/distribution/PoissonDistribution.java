// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.util.CombinatoricsUtils;
import ia.sh.org.apache.commons.math3.special.Gamma;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class PoissonDistribution extends AbstractIntegerDistribution
{
    public static final int DEFAULT_MAX_ITERATIONS = 10000000;
    public static final double DEFAULT_EPSILON = 1.0E-12;
    private static final long serialVersionUID = -3349935121172596109L;
    private final NormalDistribution normal;
    private final ExponentialDistribution exponential;
    private final double mean;
    private final int maxIterations;
    private final double epsilon;
    
    public PoissonDistribution(final double n) {
        this(n, 1.0E-12, 10000000);
    }
    
    public PoissonDistribution(final double n, final double n2, final int n3) {
        this(new Well19937c(), n, n2, n3);
    }
    
    public PoissonDistribution(final RandomGenerator randomGenerator, final double n, final double epsilon, final int maxIterations) {
        super(randomGenerator);
        if (n <= 0.0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.MEAN, n);
        }
        this.mean = n;
        this.epsilon = epsilon;
        this.maxIterations = maxIterations;
        this.normal = new NormalDistribution(randomGenerator, n, FastMath.sqrt(n), 1.0E-9);
        this.exponential = new ExponentialDistribution(randomGenerator, 1.0, 1.0E-9);
    }
    
    public PoissonDistribution(final double n, final double n2) {
        this(n, n2, 10000000);
    }
    
    public PoissonDistribution(final double n, final int n2) {
        this(n, 1.0E-12, n2);
    }
    
    public double getMean() {
        return this.mean;
    }
    
    public double probability(final int n) {
        final double logProbability = this.logProbability(n);
        return (logProbability == Double.NEGATIVE_INFINITY) ? 0.0 : FastMath.exp(logProbability);
    }
    
    @Override
    public double logProbability(final int n) {
        double n2;
        if (n < 0 || n == Integer.MAX_VALUE) {
            n2 = Double.NEGATIVE_INFINITY;
        }
        else if (n == 0) {
            n2 = -this.mean;
        }
        else {
            n2 = -SaddlePointExpansion.getStirlingError(n) - SaddlePointExpansion.getDeviancePart(n, this.mean) - 0.5 * FastMath.log(6.283185307179586) - 0.5 * FastMath.log(n);
        }
        return n2;
    }
    
    public double cumulativeProbability(final int n) {
        if (n < 0) {
            return 0.0;
        }
        if (n == Integer.MAX_VALUE) {
            return 1.0;
        }
        return Gamma.regularizedGammaQ(n + 1.0, this.mean, this.epsilon, this.maxIterations);
    }
    
    public double normalApproximateProbability(final int n) {
        return this.normal.cumulativeProbability(n + 0.5);
    }
    
    public double getNumericalMean() {
        return this.getMean();
    }
    
    public double getNumericalVariance() {
        return this.getMean();
    }
    
    public int getSupportLowerBound() {
        return 0;
    }
    
    public int getSupportUpperBound() {
        return Integer.MAX_VALUE;
    }
    
    public boolean isSupportConnected() {
        return true;
    }
    
    @Override
    public int sample() {
        return (int)FastMath.min(this.nextPoisson(this.mean), 2147483647L);
    }
    
    private long nextPoisson(final double n) {
        if (n < 40.0) {
            final double exp = FastMath.exp(-n);
            long n2 = 0L;
            double n3 = 1.0;
            while (n2 < 1000.0 * n) {
                n3 *= this.random.nextDouble();
                if (n3 < exp) {
                    return n2;
                }
                ++n2;
            }
            return n2;
        }
        final double floor = FastMath.floor(n);
        final double n4 = n - floor;
        final double log = FastMath.log(floor);
        final double factorialLog = CombinatoricsUtils.factorialLog((int)floor);
        final long n5 = (n4 < Double.MIN_VALUE) ? 0L : this.nextPoisson(n4);
        final double sqrt = FastMath.sqrt(floor * FastMath.log(32.0 * floor / 3.141592653589793 + 1.0));
        final double n6 = sqrt / 2.0;
        final double n7 = 2.0 * floor + sqrt;
        final double n8 = FastMath.sqrt(3.141592653589793 * n7) * FastMath.exp(1.0 / (8.0 * floor));
        final double n9 = n7 / sqrt * FastMath.exp(-sqrt * (1.0 + sqrt) / n7);
        final double n10 = n8 + n9 + 1.0;
        final double n11 = n8 / n10;
        final double n12 = n9 / n10;
        final double n13 = 1.0 / (8.0 * floor);
        double n16;
        while (true) {
            final double nextDouble = this.random.nextDouble();
            double n14;
            double ceil;
            double n15;
            if (nextDouble <= n11) {
                final double nextGaussian = this.random.nextGaussian();
                n14 = nextGaussian * FastMath.sqrt(floor + n6) - 0.5;
                if (n14 > sqrt) {
                    continue;
                }
                if (n14 < -floor) {
                    continue;
                }
                ceil = ((n14 < 0.0) ? FastMath.floor(n14) : FastMath.ceil(n14));
                n15 = -this.exponential.sample() - nextGaussian * nextGaussian / 2.0 + n13;
            }
            else {
                if (nextDouble > n11 + n12) {
                    n16 = floor;
                    break;
                }
                n14 = sqrt + n7 / sqrt * this.exponential.sample();
                ceil = FastMath.ceil(n14);
                n15 = -this.exponential.sample() - sqrt * (n14 + 1.0) / n7;
            }
            final boolean b = n14 < 0.0;
            final double n17 = ceil * (ceil + 1.0) / (2.0 * floor);
            if (n15 < -n17 && (b ? 1 : 0) == 0) {
                n16 = floor + ceil;
                break;
            }
            final double n18 = n17 * ((2.0 * ceil + 1.0) / (6.0 * floor) - 1.0);
            if (n15 < n18 - n17 * n17 / (3.0 * (floor + (b ? 1 : 0) * (ceil + 1.0)))) {
                n16 = floor + ceil;
                break;
            }
            if (n15 > n18) {
                continue;
            }
            if (n15 < ceil * log - CombinatoricsUtils.factorialLog((int)(ceil + floor)) + factorialLog) {
                n16 = floor + ceil;
                break;
            }
        }
        return n5 + (long)n16;
    }
}
