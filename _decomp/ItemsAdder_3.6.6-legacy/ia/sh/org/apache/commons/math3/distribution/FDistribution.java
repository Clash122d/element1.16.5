// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.special.Beta;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class FDistribution extends AbstractRealDistribution
{
    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0E-9;
    private static final long serialVersionUID = -8516354193418641566L;
    private final double numeratorDegreesOfFreedom;
    private final double denominatorDegreesOfFreedom;
    private final double solverAbsoluteAccuracy;
    private double numericalVariance;
    private boolean numericalVarianceIsCalculated;
    
    public FDistribution(final double n, final double n2) {
        this(n, n2, 1.0E-9);
    }
    
    public FDistribution(final double n, final double n2, final double n3) {
        this(new Well19937c(), n, n2, n3);
    }
    
    public FDistribution(final RandomGenerator randomGenerator, final double n, final double n2) {
        this(randomGenerator, n, n2, 1.0E-9);
    }
    
    public FDistribution(final RandomGenerator randomGenerator, final double n, final double n2, final double solverAbsoluteAccuracy) {
        super(randomGenerator);
        this.numericalVariance = Double.NaN;
        this.numericalVarianceIsCalculated = false;
        if (n <= 0.0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.DEGREES_OF_FREEDOM, n);
        }
        if (n2 <= 0.0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.DEGREES_OF_FREEDOM, n2);
        }
        this.numeratorDegreesOfFreedom = n;
        this.denominatorDegreesOfFreedom = n2;
        this.solverAbsoluteAccuracy = solverAbsoluteAccuracy;
    }
    
    public double density(final double n) {
        return FastMath.exp(this.logDensity(n));
    }
    
    @Override
    public double logDensity(final double n) {
        final double n2 = this.numeratorDegreesOfFreedom / 2.0;
        final double n3 = this.denominatorDegreesOfFreedom / 2.0;
        final double log = FastMath.log(n);
        final double log2 = FastMath.log(this.numeratorDegreesOfFreedom);
        final double log3 = FastMath.log(this.denominatorDegreesOfFreedom);
        final double log4 = FastMath.log(this.numeratorDegreesOfFreedom * n + this.denominatorDegreesOfFreedom);
        return n2 * log2 + n2 * log - log + n3 * log3 - n2 * log4 - n3 * log4 - Beta.logBeta(n2, n3);
    }
    
    public double cumulativeProbability(final double n) {
        double regularizedBeta;
        if (n <= 0.0) {
            regularizedBeta = 0.0;
        }
        else {
            final double numeratorDegreesOfFreedom = this.numeratorDegreesOfFreedom;
            final double denominatorDegreesOfFreedom = this.denominatorDegreesOfFreedom;
            regularizedBeta = Beta.regularizedBeta(numeratorDegreesOfFreedom * n / (denominatorDegreesOfFreedom + numeratorDegreesOfFreedom * n), 0.5 * numeratorDegreesOfFreedom, 0.5 * denominatorDegreesOfFreedom);
        }
        return regularizedBeta;
    }
    
    public double getNumeratorDegreesOfFreedom() {
        return this.numeratorDegreesOfFreedom;
    }
    
    public double getDenominatorDegreesOfFreedom() {
        return this.denominatorDegreesOfFreedom;
    }
    
    @Override
    protected double getSolverAbsoluteAccuracy() {
        return this.solverAbsoluteAccuracy;
    }
    
    public double getNumericalMean() {
        final double denominatorDegreesOfFreedom = this.getDenominatorDegreesOfFreedom();
        if (denominatorDegreesOfFreedom > 2.0) {
            return denominatorDegreesOfFreedom / (denominatorDegreesOfFreedom - 2.0);
        }
        return Double.NaN;
    }
    
    public double getNumericalVariance() {
        if (!this.numericalVarianceIsCalculated) {
            this.numericalVariance = this.calculateNumericalVariance();
            this.numericalVarianceIsCalculated = true;
        }
        return this.numericalVariance;
    }
    
    protected double calculateNumericalVariance() {
        final double denominatorDegreesOfFreedom = this.getDenominatorDegreesOfFreedom();
        if (denominatorDegreesOfFreedom > 4.0) {
            final double numeratorDegreesOfFreedom = this.getNumeratorDegreesOfFreedom();
            final double n = denominatorDegreesOfFreedom - 2.0;
            return 2.0 * (denominatorDegreesOfFreedom * denominatorDegreesOfFreedom) * (numeratorDegreesOfFreedom + denominatorDegreesOfFreedom - 2.0) / (numeratorDegreesOfFreedom * (n * n) * (denominatorDegreesOfFreedom - 4.0));
        }
        return Double.NaN;
    }
    
    public double getSupportLowerBound() {
        return 0.0;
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
}
