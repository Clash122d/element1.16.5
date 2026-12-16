// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.exception.OutOfRangeException;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class CauchyDistribution extends AbstractRealDistribution
{
    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0E-9;
    private static final long serialVersionUID = 8589540077390120676L;
    private final double median;
    private final double scale;
    private final double solverAbsoluteAccuracy;
    
    public CauchyDistribution() {
        this(0.0, 1.0);
    }
    
    public CauchyDistribution(final double n, final double n2) {
        this(n, n2, 1.0E-9);
    }
    
    public CauchyDistribution(final double n, final double n2, final double n3) {
        this(new Well19937c(), n, n2, n3);
    }
    
    public CauchyDistribution(final RandomGenerator randomGenerator, final double n, final double n2) {
        this(randomGenerator, n, n2, 1.0E-9);
    }
    
    public CauchyDistribution(final RandomGenerator randomGenerator, final double median, final double n, final double solverAbsoluteAccuracy) {
        super(randomGenerator);
        if (n <= 0.0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.SCALE, n);
        }
        this.scale = n;
        this.median = median;
        this.solverAbsoluteAccuracy = solverAbsoluteAccuracy;
    }
    
    public double cumulativeProbability(final double n) {
        return 0.5 + FastMath.atan((n - this.median) / this.scale) / 3.141592653589793;
    }
    
    public double getMedian() {
        return this.median;
    }
    
    public double getScale() {
        return this.scale;
    }
    
    public double density(final double n) {
        final double n2 = n - this.median;
        return 0.3183098861837907 * (this.scale / (n2 * n2 + this.scale * this.scale));
    }
    
    @Override
    public double inverseCumulativeProbability(final double d) {
        if (d < 0.0 || d > 1.0) {
            throw new OutOfRangeException(d, 0, 1);
        }
        double n;
        if (d == 0.0) {
            n = Double.NEGATIVE_INFINITY;
        }
        else if (d == 1.0) {
            n = Double.POSITIVE_INFINITY;
        }
        else {
            n = this.median + this.scale * FastMath.tan(3.141592653589793 * (d - 0.5));
        }
        return n;
    }
    
    @Override
    protected double getSolverAbsoluteAccuracy() {
        return this.solverAbsoluteAccuracy;
    }
    
    public double getNumericalMean() {
        return Double.NaN;
    }
    
    public double getNumericalVariance() {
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
