// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.exception.MathInternalError;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.OutOfRangeException;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NumberIsTooLargeException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.RandomDataImpl;
import java.io.Serializable;

public abstract class AbstractIntegerDistribution implements IntegerDistribution, Serializable
{
    private static final long serialVersionUID = -1146319659338487221L;
    @Deprecated
    protected final RandomDataImpl randomData;
    protected final RandomGenerator random;
    
    @Deprecated
    protected AbstractIntegerDistribution() {
        this.randomData = new RandomDataImpl();
        this.random = null;
    }
    
    protected AbstractIntegerDistribution(final RandomGenerator random) {
        this.randomData = new RandomDataImpl();
        this.random = random;
    }
    
    public double cumulativeProbability(final int i, final int j) {
        if (j < i) {
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_ENDPOINT_ABOVE_UPPER_ENDPOINT, i, j, true);
        }
        return this.cumulativeProbability(j) - this.cumulativeProbability(i);
    }
    
    public int inverseCumulativeProbability(final double d) {
        if (d < 0.0 || d > 1.0) {
            throw new OutOfRangeException(d, 0, 1);
        }
        int supportLowerBound = this.getSupportLowerBound();
        if (d == 0.0) {
            return supportLowerBound;
        }
        if (supportLowerBound == Integer.MIN_VALUE) {
            if (this.checkedCumulativeProbability(supportLowerBound) >= d) {
                return supportLowerBound;
            }
        }
        else {
            --supportLowerBound;
        }
        int supportUpperBound = this.getSupportUpperBound();
        if (d == 1.0) {
            return supportUpperBound;
        }
        final double numericalMean = this.getNumericalMean();
        final double sqrt = FastMath.sqrt(this.getNumericalVariance());
        if (!Double.isInfinite(numericalMean) && !Double.isNaN(numericalMean) && !Double.isInfinite(sqrt) && !Double.isNaN(sqrt) && sqrt != 0.0) {
            final double sqrt2 = FastMath.sqrt((1.0 - d) / d);
            final double n = numericalMean - sqrt2 * sqrt;
            if (n > supportLowerBound) {
                supportLowerBound = (int)FastMath.ceil(n) - 1;
            }
            final double n2 = numericalMean + 1.0 / sqrt2 * sqrt;
            if (n2 < supportUpperBound) {
                supportUpperBound = (int)FastMath.ceil(n2) - 1;
            }
        }
        return this.solveInverseCumulativeProbability(d, supportLowerBound, supportUpperBound);
    }
    
    protected int solveInverseCumulativeProbability(final double n, int n2, int n3) {
        while (n2 + 1 < n3) {
            int n4 = (n2 + n3) / 2;
            if (n4 < n2 || n4 > n3) {
                n4 = n2 + (n3 - n2) / 2;
            }
            if (this.checkedCumulativeProbability(n4) >= n) {
                n3 = n4;
            }
            else {
                n2 = n4;
            }
        }
        return n3;
    }
    
    public void reseedRandomGenerator(final long seed) {
        this.random.setSeed(seed);
        this.randomData.reSeed(seed);
    }
    
    public int sample() {
        return this.inverseCumulativeProbability(this.random.nextDouble());
    }
    
    public int[] sample(final int i) {
        if (i <= 0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.NUMBER_OF_SAMPLES, i);
        }
        final int[] array = new int[i];
        for (int j = 0; j < i; ++j) {
            array[j] = this.sample();
        }
        return array;
    }
    
    private double checkedCumulativeProbability(final int i) {
        final double cumulativeProbability = this.cumulativeProbability(i);
        if (Double.isNaN(cumulativeProbability)) {
            throw new MathInternalError(LocalizedFormats.DISCRETE_CUMULATIVE_PROBABILITY_RETURNED_NAN, new Object[] { i });
        }
        return cumulativeProbability;
    }
    
    public double logProbability(final int n) {
        return FastMath.log(this.probability(n));
    }
}
