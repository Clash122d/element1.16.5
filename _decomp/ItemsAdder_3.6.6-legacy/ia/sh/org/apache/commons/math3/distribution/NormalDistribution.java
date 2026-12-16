// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.exception.NumberIsTooLargeException;
import ia.sh.org.apache.commons.math3.exception.OutOfRangeException;
import ia.sh.org.apache.commons.math3.special.Erf;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class NormalDistribution extends AbstractRealDistribution
{
    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0E-9;
    private static final long serialVersionUID = 8589540077390120676L;
    private static final double SQRT2;
    private final double mean;
    private final double standardDeviation;
    private final double logStandardDeviationPlusHalfLog2Pi;
    private final double solverAbsoluteAccuracy;
    
    public NormalDistribution() {
        this(0.0, 1.0);
    }
    
    public NormalDistribution(final double n, final double n2) {
        this(n, n2, 1.0E-9);
    }
    
    public NormalDistribution(final double n, final double n2, final double n3) {
        this(new Well19937c(), n, n2, n3);
    }
    
    public NormalDistribution(final RandomGenerator randomGenerator, final double n, final double n2) {
        this(randomGenerator, n, n2, 1.0E-9);
    }
    
    public NormalDistribution(final RandomGenerator randomGenerator, final double mean, final double n, final double solverAbsoluteAccuracy) {
        super(randomGenerator);
        if (n <= 0.0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.STANDARD_DEVIATION, n);
        }
        this.mean = mean;
        this.standardDeviation = n;
        this.logStandardDeviationPlusHalfLog2Pi = FastMath.log(n) + 0.5 * FastMath.log(6.283185307179586);
        this.solverAbsoluteAccuracy = solverAbsoluteAccuracy;
    }
    
    public double getMean() {
        return this.mean;
    }
    
    public double getStandardDeviation() {
        return this.standardDeviation;
    }
    
    public double density(final double n) {
        return FastMath.exp(this.logDensity(n));
    }
    
    @Override
    public double logDensity(final double n) {
        final double n2 = (n - this.mean) / this.standardDeviation;
        return -0.5 * n2 * n2 - this.logStandardDeviationPlusHalfLog2Pi;
    }
    
    public double cumulativeProbability(final double n) {
        final double n2 = n - this.mean;
        if (FastMath.abs(n2) > 40.0 * this.standardDeviation) {
            return (n2 < 0.0) ? 0.0 : 1.0;
        }
        return 0.5 * Erf.erfc(-n2 / (this.standardDeviation * NormalDistribution.SQRT2));
    }
    
    @Override
    public double inverseCumulativeProbability(final double d) {
        if (d < 0.0 || d > 1.0) {
            throw new OutOfRangeException(d, 0, 1);
        }
        return this.mean + this.standardDeviation * NormalDistribution.SQRT2 * Erf.erfInv(2.0 * d - 1.0);
    }
    
    @Deprecated
    @Override
    public double cumulativeProbability(final double n, final double n2) {
        return this.probability(n, n2);
    }
    
    @Override
    public double probability(final double d, final double d2) {
        if (d > d2) {
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_ENDPOINT_ABOVE_UPPER_ENDPOINT, d, d2, true);
        }
        final double n = this.standardDeviation * NormalDistribution.SQRT2;
        return 0.5 * Erf.erf((d - this.mean) / n, (d2 - this.mean) / n);
    }
    
    @Override
    protected double getSolverAbsoluteAccuracy() {
        return this.solverAbsoluteAccuracy;
    }
    
    public double getNumericalMean() {
        return this.getMean();
    }
    
    public double getNumericalVariance() {
        final double standardDeviation = this.getStandardDeviation();
        return standardDeviation * standardDeviation;
    }
    
    public double getSupportLowerBound() {
        return Double.NEGATIVE_INFINITY;
    }
    
    public double getSupportUpperBound() {
        return Double.POSITIVE_INFINITY;
    }
    
    public boolean isSupportLowerBoundInclusive() {
        return false;
    }
    
    public boolean isSupportUpperBoundInclusive() {
        return false;
    }
    
    public boolean isSupportConnected() {
        return true;
    }
    
    @Override
    public double sample() {
        return this.standardDeviation * this.random.nextGaussian() + this.mean;
    }
    
    static {
        SQRT2 = FastMath.sqrt(2.0);
    }
}
