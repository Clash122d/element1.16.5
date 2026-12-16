// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.util.CombinatoricsUtils;
import ia.sh.org.apache.commons.math3.util.ResizableDoubleArray;
import ia.sh.org.apache.commons.math3.exception.OutOfRangeException;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class ExponentialDistribution extends AbstractRealDistribution
{
    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0E-9;
    private static final long serialVersionUID = 2401296428283614780L;
    private static final double[] EXPONENTIAL_SA_QI;
    private final double mean;
    private final double logMean;
    private final double solverAbsoluteAccuracy;
    
    public ExponentialDistribution(final double n) {
        this(n, 1.0E-9);
    }
    
    public ExponentialDistribution(final double n, final double n2) {
        this(new Well19937c(), n, n2);
    }
    
    public ExponentialDistribution(final RandomGenerator randomGenerator, final double n) {
        this(randomGenerator, n, 1.0E-9);
    }
    
    public ExponentialDistribution(final RandomGenerator randomGenerator, final double n, final double solverAbsoluteAccuracy) {
        super(randomGenerator);
        if (n <= 0.0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.MEAN, n);
        }
        this.mean = n;
        this.logMean = FastMath.log(n);
        this.solverAbsoluteAccuracy = solverAbsoluteAccuracy;
    }
    
    public double getMean() {
        return this.mean;
    }
    
    public double density(final double n) {
        final double logDensity = this.logDensity(n);
        return (logDensity == Double.NEGATIVE_INFINITY) ? 0.0 : FastMath.exp(logDensity);
    }
    
    @Override
    public double logDensity(final double n) {
        if (n < 0.0) {
            return Double.NEGATIVE_INFINITY;
        }
        return -n / this.mean - this.logMean;
    }
    
    public double cumulativeProbability(final double n) {
        double n2;
        if (n <= 0.0) {
            n2 = 0.0;
        }
        else {
            n2 = 1.0 - FastMath.exp(-n / this.mean);
        }
        return n2;
    }
    
    @Override
    public double inverseCumulativeProbability(final double d) {
        if (d < 0.0 || d > 1.0) {
            throw new OutOfRangeException(d, 0.0, 1.0);
        }
        double n;
        if (d == 1.0) {
            n = Double.POSITIVE_INFINITY;
        }
        else {
            n = -this.mean * FastMath.log(1.0 - d);
        }
        return n;
    }
    
    @Override
    public double sample() {
        double n = 0.0;
        double nextDouble;
        for (nextDouble = this.random.nextDouble(); nextDouble < 0.5; nextDouble *= 2.0) {
            n += ExponentialDistribution.EXPONENTIAL_SA_QI[0];
        }
        final double n2 = nextDouble + (nextDouble - 1.0);
        if (n2 <= ExponentialDistribution.EXPONENTIAL_SA_QI[0]) {
            return this.mean * (n + n2);
        }
        int n3 = 0;
        double nextDouble2 = this.random.nextDouble();
        do {
            ++n3;
            final double nextDouble3 = this.random.nextDouble();
            if (nextDouble3 < nextDouble2) {
                nextDouble2 = nextDouble3;
            }
        } while (n2 > ExponentialDistribution.EXPONENTIAL_SA_QI[n3]);
        return this.mean * (n + nextDouble2 * ExponentialDistribution.EXPONENTIAL_SA_QI[0]);
    }
    
    @Override
    protected double getSolverAbsoluteAccuracy() {
        return this.solverAbsoluteAccuracy;
    }
    
    public double getNumericalMean() {
        return this.getMean();
    }
    
    public double getNumericalVariance() {
        final double mean = this.getMean();
        return mean * mean;
    }
    
    public double getSupportLowerBound() {
        return 0.0;
    }
    
    public double getSupportUpperBound() {
        return Double.POSITIVE_INFINITY;
    }
    
    public boolean isSupportLowerBoundInclusive() {
        return true;
    }
    
    public boolean isSupportUpperBoundInclusive() {
        return false;
    }
    
    public boolean isSupportConnected() {
        return true;
    }
    
    static {
        final double log = FastMath.log(2.0);
        double n = 0.0;
        int n2 = 1;
        final ResizableDoubleArray resizableDoubleArray = new ResizableDoubleArray(20);
        while (n < 1.0) {
            n += FastMath.pow(log, n2) / CombinatoricsUtils.factorial(n2);
            resizableDoubleArray.addElement(n);
            ++n2;
        }
        EXPONENTIAL_SA_QI = resizableDoubleArray.getElements();
    }
}
