// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.special.Beta;
import ia.sh.org.apache.commons.math3.util.CombinatoricsUtils;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.OutOfRangeException;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class PascalDistribution extends AbstractIntegerDistribution
{
    private static final long serialVersionUID = 6751309484392813623L;
    private final int numberOfSuccesses;
    private final double probabilityOfSuccess;
    private final double logProbabilityOfSuccess;
    private final double log1mProbabilityOfSuccess;
    
    public PascalDistribution(final int n, final double n2) {
        this(new Well19937c(), n, n2);
    }
    
    public PascalDistribution(final RandomGenerator randomGenerator, final int n, final double n2) {
        super(randomGenerator);
        if (n <= 0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.NUMBER_OF_SUCCESSES, n);
        }
        if (n2 < 0.0 || n2 > 1.0) {
            throw new OutOfRangeException(n2, 0, 1);
        }
        this.numberOfSuccesses = n;
        this.probabilityOfSuccess = n2;
        this.logProbabilityOfSuccess = FastMath.log(n2);
        this.log1mProbabilityOfSuccess = FastMath.log1p(-n2);
    }
    
    public int getNumberOfSuccesses() {
        return this.numberOfSuccesses;
    }
    
    public double getProbabilityOfSuccess() {
        return this.probabilityOfSuccess;
    }
    
    public double probability(final int n) {
        double n2;
        if (n < 0) {
            n2 = 0.0;
        }
        else {
            n2 = CombinatoricsUtils.binomialCoefficientDouble(n + this.numberOfSuccesses - 1, this.numberOfSuccesses - 1) * FastMath.pow(this.probabilityOfSuccess, this.numberOfSuccesses) * FastMath.pow(1.0 - this.probabilityOfSuccess, n);
        }
        return n2;
    }
    
    @Override
    public double logProbability(final int n) {
        double n2;
        if (n < 0) {
            n2 = Double.NEGATIVE_INFINITY;
        }
        else {
            n2 = CombinatoricsUtils.binomialCoefficientLog(n + this.numberOfSuccesses - 1, this.numberOfSuccesses - 1) + this.logProbabilityOfSuccess * this.numberOfSuccesses + this.log1mProbabilityOfSuccess * n;
        }
        return n2;
    }
    
    public double cumulativeProbability(final int n) {
        double regularizedBeta;
        if (n < 0) {
            regularizedBeta = 0.0;
        }
        else {
            regularizedBeta = Beta.regularizedBeta(this.probabilityOfSuccess, this.numberOfSuccesses, n + 1.0);
        }
        return regularizedBeta;
    }
    
    public double getNumericalMean() {
        final double probabilityOfSuccess = this.getProbabilityOfSuccess();
        return this.getNumberOfSuccesses() * (1.0 - probabilityOfSuccess) / probabilityOfSuccess;
    }
    
    public double getNumericalVariance() {
        final double probabilityOfSuccess = this.getProbabilityOfSuccess();
        return this.getNumberOfSuccesses() * (1.0 - probabilityOfSuccess) / (probabilityOfSuccess * probabilityOfSuccess);
    }
    
    public int getSupportLowerBound() {
        return 0;
    }
    
    public int getSupportUpperBound() {
        return Integer.MAX_VALUE;
    }
    
    public boolean isSupportConnected() {
        return true;
    }
}
