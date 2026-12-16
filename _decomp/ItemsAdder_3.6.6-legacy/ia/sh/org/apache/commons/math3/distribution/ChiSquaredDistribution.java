// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class ChiSquaredDistribution extends AbstractRealDistribution
{
    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0E-9;
    private static final long serialVersionUID = -8352658048349159782L;
    private final GammaDistribution gamma;
    private final double solverAbsoluteAccuracy;
    
    public ChiSquaredDistribution(final double n) {
        this(n, 1.0E-9);
    }
    
    public ChiSquaredDistribution(final double n, final double n2) {
        this(new Well19937c(), n, n2);
    }
    
    public ChiSquaredDistribution(final RandomGenerator randomGenerator, final double n) {
        this(randomGenerator, n, 1.0E-9);
    }
    
    public ChiSquaredDistribution(final RandomGenerator randomGenerator, final double n, final double solverAbsoluteAccuracy) {
        super(randomGenerator);
        this.gamma = new GammaDistribution(n / 2.0, 2.0);
        this.solverAbsoluteAccuracy = solverAbsoluteAccuracy;
    }
    
    public double getDegreesOfFreedom() {
        return this.gamma.getShape() * 2.0;
    }
    
    public double density(final double n) {
        return this.gamma.density(n);
    }
    
    @Override
    public double logDensity(final double n) {
        return this.gamma.logDensity(n);
    }
    
    public double cumulativeProbability(final double n) {
        return this.gamma.cumulativeProbability(n);
    }
    
    @Override
    protected double getSolverAbsoluteAccuracy() {
        return this.solverAbsoluteAccuracy;
    }
    
    public double getNumericalMean() {
        return this.getDegreesOfFreedom();
    }
    
    public double getNumericalVariance() {
        return 2.0 * this.getDegreesOfFreedom();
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
}
