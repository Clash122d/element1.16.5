// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.analysis.UnivariateFunction;
import ia.sh.org.apache.commons.math3.analysis.solvers.UnivariateSolverUtils;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.OutOfRangeException;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NumberIsTooLargeException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.RandomDataImpl;
import java.io.Serializable;

public abstract class AbstractRealDistribution implements RealDistribution, Serializable
{
    public static final double SOLVER_DEFAULT_ABSOLUTE_ACCURACY = 1.0E-6;
    private static final long serialVersionUID = -38038050983108802L;
    @Deprecated
    protected RandomDataImpl randomData;
    protected final RandomGenerator random;
    private double solverAbsoluteAccuracy;
    
    @Deprecated
    protected AbstractRealDistribution() {
        this.randomData = new RandomDataImpl();
        this.solverAbsoluteAccuracy = 1.0E-6;
        this.random = null;
    }
    
    protected AbstractRealDistribution(final RandomGenerator random) {
        this.randomData = new RandomDataImpl();
        this.solverAbsoluteAccuracy = 1.0E-6;
        this.random = random;
    }
    
    @Deprecated
    public double cumulativeProbability(final double n, final double n2) {
        return this.probability(n, n2);
    }
    
    public double probability(final double d, final double d2) {
        if (d > d2) {
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_ENDPOINT_ABOVE_UPPER_ENDPOINT, d, d2, true);
        }
        return this.cumulativeProbability(d2) - this.cumulativeProbability(d);
    }
    
    public double inverseCumulativeProbability(final double d) {
        if (d < 0.0 || d > 1.0) {
            throw new OutOfRangeException(d, 0, 1);
        }
        double supportLowerBound = this.getSupportLowerBound();
        if (d == 0.0) {
            return supportLowerBound;
        }
        double supportUpperBound = this.getSupportUpperBound();
        if (d == 1.0) {
            return supportUpperBound;
        }
        final double numericalMean = this.getNumericalMean();
        final double sqrt = FastMath.sqrt(this.getNumericalVariance());
        final boolean b = !Double.isInfinite(numericalMean) && !Double.isNaN(numericalMean) && !Double.isInfinite(sqrt) && !Double.isNaN(sqrt);
        if (supportLowerBound == Double.NEGATIVE_INFINITY) {
            if (b) {
                supportLowerBound = numericalMean - sqrt * FastMath.sqrt((1.0 - d) / d);
            }
            else {
                for (supportLowerBound = -1.0; this.cumulativeProbability(supportLowerBound) >= d; supportLowerBound *= 2.0) {}
            }
        }
        if (supportUpperBound == Double.POSITIVE_INFINITY) {
            if (b) {
                supportUpperBound = numericalMean + sqrt * FastMath.sqrt(d / (1.0 - d));
            }
            else {
                for (supportUpperBound = 1.0; this.cumulativeProbability(supportUpperBound) < d; supportUpperBound *= 2.0) {}
            }
        }
        final double solve = UnivariateSolverUtils.solve(new AbstractRealDistribution$1(this, d), supportLowerBound, supportUpperBound, this.getSolverAbsoluteAccuracy());
        if (!this.isSupportConnected()) {
            final double solverAbsoluteAccuracy = this.getSolverAbsoluteAccuracy();
            if (solve - solverAbsoluteAccuracy >= this.getSupportLowerBound()) {
                final double cumulativeProbability = this.cumulativeProbability(solve);
                if (this.cumulativeProbability(solve - solverAbsoluteAccuracy) == cumulativeProbability) {
                    double n = solve;
                    while (n - supportLowerBound > solverAbsoluteAccuracy) {
                        final double n2 = 0.5 * (supportLowerBound + n);
                        if (this.cumulativeProbability(n2) < cumulativeProbability) {
                            supportLowerBound = n2;
                        }
                        else {
                            n = n2;
                        }
                    }
                    return n;
                }
            }
        }
        return solve;
    }
    
    protected double getSolverAbsoluteAccuracy() {
        return this.solverAbsoluteAccuracy;
    }
    
    public void reseedRandomGenerator(final long seed) {
        this.random.setSeed(seed);
        this.randomData.reSeed(seed);
    }
    
    public double sample() {
        return this.inverseCumulativeProbability(this.random.nextDouble());
    }
    
    public double[] sample(final int i) {
        if (i <= 0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.NUMBER_OF_SAMPLES, i);
        }
        final double[] array = new double[i];
        for (int j = 0; j < i; ++j) {
            array[j] = this.sample();
        }
        return array;
    }
    
    public double probability(final double n) {
        return 0.0;
    }
    
    public double logDensity(final double n) {
        return FastMath.log(this.density(n));
    }
}
