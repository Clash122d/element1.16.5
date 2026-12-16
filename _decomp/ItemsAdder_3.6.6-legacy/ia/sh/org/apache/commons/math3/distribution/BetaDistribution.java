// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.special.Beta;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NumberIsTooSmallException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.special.Gamma;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class BetaDistribution extends AbstractRealDistribution
{
    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0E-9;
    private static final long serialVersionUID = -1221965979403477668L;
    private final double alpha;
    private final double beta;
    private double z;
    private final double solverAbsoluteAccuracy;
    
    public BetaDistribution(final double n, final double n2) {
        this(n, n2, 1.0E-9);
    }
    
    public BetaDistribution(final double n, final double n2, final double n3) {
        this(new Well19937c(), n, n2, n3);
    }
    
    public BetaDistribution(final RandomGenerator randomGenerator, final double n, final double n2) {
        this(randomGenerator, n, n2, 1.0E-9);
    }
    
    public BetaDistribution(final RandomGenerator randomGenerator, final double alpha, final double beta, final double solverAbsoluteAccuracy) {
        super(randomGenerator);
        this.alpha = alpha;
        this.beta = beta;
        this.z = Double.NaN;
        this.solverAbsoluteAccuracy = solverAbsoluteAccuracy;
    }
    
    public double getAlpha() {
        return this.alpha;
    }
    
    public double getBeta() {
        return this.beta;
    }
    
    private void recomputeZ() {
        if (Double.isNaN(this.z)) {
            this.z = Gamma.logGamma(this.alpha) + Gamma.logGamma(this.beta) - Gamma.logGamma(this.alpha + this.beta);
        }
    }
    
    public double density(final double n) {
        final double logDensity = this.logDensity(n);
        return (logDensity == Double.NEGATIVE_INFINITY) ? 0.0 : FastMath.exp(logDensity);
    }
    
    @Override
    public double logDensity(final double n) {
        this.recomputeZ();
        if (n < 0.0 || n > 1.0) {
            return Double.NEGATIVE_INFINITY;
        }
        if (n == 0.0) {
            if (this.alpha < 1.0) {
                throw new NumberIsTooSmallException(LocalizedFormats.CANNOT_COMPUTE_BETA_DENSITY_AT_0_FOR_SOME_ALPHA, this.alpha, 1, false);
            }
            return Double.NEGATIVE_INFINITY;
        }
        else {
            if (n != 1.0) {
                return (this.alpha - 1.0) * FastMath.log(n) + (this.beta - 1.0) * FastMath.log1p(-n) - this.z;
            }
            if (this.beta < 1.0) {
                throw new NumberIsTooSmallException(LocalizedFormats.CANNOT_COMPUTE_BETA_DENSITY_AT_1_FOR_SOME_BETA, this.beta, 1, false);
            }
            return Double.NEGATIVE_INFINITY;
        }
    }
    
    public double cumulativeProbability(final double n) {
        if (n <= 0.0) {
            return 0.0;
        }
        if (n >= 1.0) {
            return 1.0;
        }
        return Beta.regularizedBeta(n, this.alpha, this.beta);
    }
    
    @Override
    protected double getSolverAbsoluteAccuracy() {
        return this.solverAbsoluteAccuracy;
    }
    
    public double getNumericalMean() {
        final double alpha = this.getAlpha();
        return alpha / (alpha + this.getBeta());
    }
    
    public double getNumericalVariance() {
        final double alpha = this.getAlpha();
        final double beta = this.getBeta();
        final double n = alpha + beta;
        return alpha * beta / (n * n * (n + 1.0));
    }
    
    public double getSupportLowerBound() {
        return 0.0;
    }
    
    public double getSupportUpperBound() {
        return 1.0;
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
        return BetaDistribution$ChengBetaSampler.sample(this.random, this.alpha, this.beta);
    }
}
