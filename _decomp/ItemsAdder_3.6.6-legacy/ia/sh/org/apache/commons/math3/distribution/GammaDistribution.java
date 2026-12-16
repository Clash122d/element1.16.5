// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.special.Gamma;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class GammaDistribution extends AbstractRealDistribution
{
    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0E-9;
    private static final long serialVersionUID = 20120524L;
    private final double shape;
    private final double scale;
    private final double shiftedShape;
    private final double densityPrefactor1;
    private final double logDensityPrefactor1;
    private final double densityPrefactor2;
    private final double logDensityPrefactor2;
    private final double minY;
    private final double maxLogY;
    private final double solverAbsoluteAccuracy;
    
    public GammaDistribution(final double n, final double n2) {
        this(n, n2, 1.0E-9);
    }
    
    public GammaDistribution(final double n, final double n2, final double n3) {
        this(new Well19937c(), n, n2, n3);
    }
    
    public GammaDistribution(final RandomGenerator randomGenerator, final double n, final double n2) {
        this(randomGenerator, n, n2, 1.0E-9);
    }
    
    public GammaDistribution(final RandomGenerator randomGenerator, final double n, final double n2, final double solverAbsoluteAccuracy) {
        super(randomGenerator);
        if (n <= 0.0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.SHAPE, n);
        }
        if (n2 <= 0.0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.SCALE, n2);
        }
        this.shape = n;
        this.scale = n2;
        this.solverAbsoluteAccuracy = solverAbsoluteAccuracy;
        this.shiftedShape = n + 4.7421875 + 0.5;
        final double n3 = 2.718281828459045 / (6.283185307179586 * this.shiftedShape);
        this.densityPrefactor2 = n * FastMath.sqrt(n3) / Gamma.lanczos(n);
        this.logDensityPrefactor2 = FastMath.log(n) + 0.5 * FastMath.log(n3) - FastMath.log(Gamma.lanczos(n));
        this.densityPrefactor1 = this.densityPrefactor2 / n2 * FastMath.pow(this.shiftedShape, -n) * FastMath.exp(n + 4.7421875);
        this.logDensityPrefactor1 = this.logDensityPrefactor2 - FastMath.log(n2) - FastMath.log(this.shiftedShape) * n + n + 4.7421875;
        this.minY = n + 4.7421875 - FastMath.log(Double.MAX_VALUE);
        this.maxLogY = FastMath.log(Double.MAX_VALUE) / (n - 1.0);
    }
    
    @Deprecated
    public double getAlpha() {
        return this.shape;
    }
    
    public double getShape() {
        return this.shape;
    }
    
    @Deprecated
    public double getBeta() {
        return this.scale;
    }
    
    public double getScale() {
        return this.scale;
    }
    
    public double density(final double n) {
        if (n < 0.0) {
            return 0.0;
        }
        final double n2 = n / this.scale;
        if (n2 <= this.minY || FastMath.log(n2) >= this.maxLogY) {
            final double n3 = (n2 - this.shiftedShape) / this.shiftedShape;
            return this.densityPrefactor2 / n * FastMath.exp(-n2 * 5.2421875 / this.shiftedShape + 4.7421875 + this.shape * (FastMath.log1p(n3) - n3));
        }
        return this.densityPrefactor1 * FastMath.exp(-n2) * FastMath.pow(n2, this.shape - 1.0);
    }
    
    @Override
    public double logDensity(final double n) {
        if (n < 0.0) {
            return Double.NEGATIVE_INFINITY;
        }
        final double n2 = n / this.scale;
        if (n2 <= this.minY || FastMath.log(n2) >= this.maxLogY) {
            final double n3 = (n2 - this.shiftedShape) / this.shiftedShape;
            return this.logDensityPrefactor2 - FastMath.log(n) + (-n2 * 5.2421875 / this.shiftedShape + 4.7421875 + this.shape * (FastMath.log1p(n3) - n3));
        }
        return this.logDensityPrefactor1 - n2 + FastMath.log(n2) * (this.shape - 1.0);
    }
    
    public double cumulativeProbability(final double n) {
        double regularizedGammaP;
        if (n <= 0.0) {
            regularizedGammaP = 0.0;
        }
        else {
            regularizedGammaP = Gamma.regularizedGammaP(this.shape, n / this.scale);
        }
        return regularizedGammaP;
    }
    
    @Override
    protected double getSolverAbsoluteAccuracy() {
        return this.solverAbsoluteAccuracy;
    }
    
    public double getNumericalMean() {
        return this.shape * this.scale;
    }
    
    public double getNumericalVariance() {
        return this.shape * this.scale * this.scale;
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
    
    @Override
    public double sample() {
        if (this.shape < 1.0) {
            while (true) {
                final double nextDouble = this.random.nextDouble();
                final double n = 1.0 + this.shape / 2.718281828459045;
                final double n2 = n * nextDouble;
                if (n2 <= 1.0) {
                    final double pow = FastMath.pow(n2, 1.0 / this.shape);
                    if (this.random.nextDouble() > FastMath.exp(-pow)) {
                        continue;
                    }
                    return this.scale * pow;
                }
                else {
                    final double n3 = -1.0 * FastMath.log((n - n2) / this.shape);
                    if (this.random.nextDouble() > FastMath.pow(n3, this.shape - 1.0)) {
                        continue;
                    }
                    return this.scale * n3;
                }
            }
        }
        else {
            final double n4 = this.shape - 0.3333333333333333;
            final double n5 = 1.0 / (3.0 * FastMath.sqrt(n4));
            while (true) {
                final double nextGaussian = this.random.nextGaussian();
                final double n6 = (1.0 + n5 * nextGaussian) * (1.0 + n5 * nextGaussian) * (1.0 + n5 * nextGaussian);
                if (n6 <= 0.0) {
                    continue;
                }
                final double n7 = nextGaussian * nextGaussian;
                final double nextDouble2 = this.random.nextDouble();
                if (nextDouble2 < 1.0 - 0.0331 * n7 * n7) {
                    return this.scale * n4 * n6;
                }
                if (FastMath.log(nextDouble2) < 0.5 * n7 + n4 * (1.0 - n6 + FastMath.log(n6))) {
                    return this.scale * n4 * n6;
                }
            }
        }
    }
}
