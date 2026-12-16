// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.special.Beta;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.special.Gamma;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class TDistribution extends AbstractRealDistribution
{
    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0E-9;
    private static final long serialVersionUID = -5852615386664158222L;
    private final double degreesOfFreedom;
    private final double solverAbsoluteAccuracy;
    private final double factor;
    
    public TDistribution(final double n) {
        this(n, 1.0E-9);
    }
    
    public TDistribution(final double n, final double n2) {
        this(new Well19937c(), n, n2);
    }
    
    public TDistribution(final RandomGenerator randomGenerator, final double n) {
        this(randomGenerator, n, 1.0E-9);
    }
    
    public TDistribution(final RandomGenerator randomGenerator, final double n, final double solverAbsoluteAccuracy) {
        super(randomGenerator);
        if (n <= 0.0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.DEGREES_OF_FREEDOM, n);
        }
        this.degreesOfFreedom = n;
        this.solverAbsoluteAccuracy = solverAbsoluteAccuracy;
        this.factor = Gamma.logGamma((n + 1.0) / 2.0) - 0.5 * (FastMath.log(3.141592653589793) + FastMath.log(n)) - Gamma.logGamma(n / 2.0);
    }
    
    public double getDegreesOfFreedom() {
        return this.degreesOfFreedom;
    }
    
    public double density(final double n) {
        return FastMath.exp(this.logDensity(n));
    }
    
    @Override
    public double logDensity(final double n) {
        final double degreesOfFreedom = this.degreesOfFreedom;
        return this.factor - (degreesOfFreedom + 1.0) / 2.0 * FastMath.log(1.0 + n * n / degreesOfFreedom);
    }
    
    public double cumulativeProbability(final double n) {
        double n2;
        if (n == 0.0) {
            n2 = 0.5;
        }
        else {
            final double regularizedBeta = Beta.regularizedBeta(this.degreesOfFreedom / (this.degreesOfFreedom + n * n), 0.5 * this.degreesOfFreedom, 0.5);
            if (n < 0.0) {
                n2 = 0.5 * regularizedBeta;
            }
            else {
                n2 = 1.0 - 0.5 * regularizedBeta;
            }
        }
        return n2;
    }
    
    @Override
    protected double getSolverAbsoluteAccuracy() {
        return this.solverAbsoluteAccuracy;
    }
    
    public double getNumericalMean() {
        if (this.getDegreesOfFreedom() > 1.0) {
            return 0.0;
        }
        return Double.NaN;
    }
    
    public double getNumericalVariance() {
        final double degreesOfFreedom = this.getDegreesOfFreedom();
        if (degreesOfFreedom > 2.0) {
            return degreesOfFreedom / (degreesOfFreedom - 2.0);
        }
        if (degreesOfFreedom > 1.0 && degreesOfFreedom <= 2.0) {
            return Double.POSITIVE_INFINITY;
        }
        return Double.NaN;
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
}
