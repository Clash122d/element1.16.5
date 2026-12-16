// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.special.Gamma;
import ia.sh.org.apache.commons.math3.exception.OutOfRangeException;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class WeibullDistribution extends AbstractRealDistribution
{
    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0E-9;
    private static final long serialVersionUID = 8589540077390120676L;
    private final double shape;
    private final double scale;
    private final double solverAbsoluteAccuracy;
    private double numericalMean;
    private boolean numericalMeanIsCalculated;
    private double numericalVariance;
    private boolean numericalVarianceIsCalculated;
    
    public WeibullDistribution(final double n, final double n2) {
        this(n, n2, 1.0E-9);
    }
    
    public WeibullDistribution(final double n, final double n2, final double n3) {
        this(new Well19937c(), n, n2, n3);
    }
    
    public WeibullDistribution(final RandomGenerator randomGenerator, final double n, final double n2) {
        this(randomGenerator, n, n2, 1.0E-9);
    }
    
    public WeibullDistribution(final RandomGenerator randomGenerator, final double n, final double n2, final double solverAbsoluteAccuracy) {
        super(randomGenerator);
        this.numericalMean = Double.NaN;
        this.numericalMeanIsCalculated = false;
        this.numericalVariance = Double.NaN;
        this.numericalVarianceIsCalculated = false;
        if (n <= 0.0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.SHAPE, n);
        }
        if (n2 <= 0.0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.SCALE, n2);
        }
        this.scale = n2;
        this.shape = n;
        this.solverAbsoluteAccuracy = solverAbsoluteAccuracy;
    }
    
    public double getShape() {
        return this.shape;
    }
    
    public double getScale() {
        return this.scale;
    }
    
    public double density(final double n) {
        if (n < 0.0) {
            return 0.0;
        }
        final double n2 = n / this.scale;
        final double pow = FastMath.pow(n2, this.shape - 1.0);
        return this.shape / this.scale * pow * FastMath.exp(-(pow * n2));
    }
    
    @Override
    public double logDensity(final double n) {
        if (n < 0.0) {
            return Double.NEGATIVE_INFINITY;
        }
        final double n2 = n / this.scale;
        final double n3 = FastMath.log(n2) * (this.shape - 1.0);
        return FastMath.log(this.shape / this.scale) + n3 - FastMath.exp(n3) * n2;
    }
    
    public double cumulativeProbability(final double n) {
        double n2;
        if (n <= 0.0) {
            n2 = 0.0;
        }
        else {
            n2 = 1.0 - FastMath.exp(-FastMath.pow(n / this.scale, this.shape));
        }
        return n2;
    }
    
    @Override
    public double inverseCumulativeProbability(final double d) {
        if (d < 0.0 || d > 1.0) {
            throw new OutOfRangeException(d, 0.0, 1.0);
        }
        double n;
        if (d == 0.0) {
            n = 0.0;
        }
        else if (d == 1.0) {
            n = Double.POSITIVE_INFINITY;
        }
        else {
            n = this.scale * FastMath.pow(-FastMath.log1p(-d), 1.0 / this.shape);
        }
        return n;
    }
    
    @Override
    protected double getSolverAbsoluteAccuracy() {
        return this.solverAbsoluteAccuracy;
    }
    
    public double getNumericalMean() {
        if (!this.numericalMeanIsCalculated) {
            this.numericalMean = this.calculateNumericalMean();
            this.numericalMeanIsCalculated = true;
        }
        return this.numericalMean;
    }
    
    protected double calculateNumericalMean() {
        return this.getScale() * FastMath.exp(Gamma.logGamma(1.0 + 1.0 / this.getShape()));
    }
    
    public double getNumericalVariance() {
        if (!this.numericalVarianceIsCalculated) {
            this.numericalVariance = this.calculateNumericalVariance();
            this.numericalVarianceIsCalculated = true;
        }
        return this.numericalVariance;
    }
    
    protected double calculateNumericalVariance() {
        final double shape = this.getShape();
        final double scale = this.getScale();
        final double numericalMean = this.getNumericalMean();
        return scale * scale * FastMath.exp(Gamma.logGamma(1.0 + 2.0 / shape)) - numericalMean * numericalMean;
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
