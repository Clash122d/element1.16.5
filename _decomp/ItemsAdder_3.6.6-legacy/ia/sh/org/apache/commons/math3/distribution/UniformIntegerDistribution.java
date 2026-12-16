// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NumberIsTooLargeException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class UniformIntegerDistribution extends AbstractIntegerDistribution
{
    private static final long serialVersionUID = 20120109L;
    private final int lower;
    private final int upper;
    
    public UniformIntegerDistribution(final int n, final int n2) {
        this(new Well19937c(), n, n2);
    }
    
    public UniformIntegerDistribution(final RandomGenerator randomGenerator, final int n, final int n2) {
        super(randomGenerator);
        if (n > n2) {
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_BOUND_NOT_BELOW_UPPER_BOUND, n, n2, true);
        }
        this.lower = n;
        this.upper = n2;
    }
    
    public double probability(final int n) {
        if (n < this.lower || n > this.upper) {
            return 0.0;
        }
        return 1.0 / (this.upper - this.lower + 1);
    }
    
    public double cumulativeProbability(final int n) {
        if (n < this.lower) {
            return 0.0;
        }
        if (n > this.upper) {
            return 1.0;
        }
        return (n - this.lower + 1.0) / (this.upper - this.lower + 1.0);
    }
    
    public double getNumericalMean() {
        return 0.5 * (this.lower + this.upper);
    }
    
    public double getNumericalVariance() {
        final double n = this.upper - this.lower + 1;
        return (n * n - 1.0) / 12.0;
    }
    
    public int getSupportLowerBound() {
        return this.lower;
    }
    
    public int getSupportUpperBound() {
        return this.upper;
    }
    
    public boolean isSupportConnected() {
        return true;
    }
    
    @Override
    public int sample() {
        final int n = this.upper - this.lower + 1;
        if (n <= 0) {
            int nextInt;
            do {
                nextInt = this.random.nextInt();
            } while (nextInt < this.lower || nextInt > this.upper);
            return nextInt;
        }
        return this.lower + this.random.nextInt(n);
    }
}
