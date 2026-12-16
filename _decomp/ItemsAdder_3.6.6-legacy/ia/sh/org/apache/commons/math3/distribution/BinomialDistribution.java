// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.special.Beta;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.OutOfRangeException;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class BinomialDistribution extends AbstractIntegerDistribution
{
    private static final long serialVersionUID = 6751309484392813623L;
    private final int numberOfTrials;
    private final double probabilityOfSuccess;
    
    public BinomialDistribution(final int n, final double n2) {
        this(new Well19937c(), n, n2);
    }
    
    public BinomialDistribution(final RandomGenerator randomGenerator, final int n, final double n2) {
        super(randomGenerator);
        if (n < 0) {
            throw new NotPositiveException(LocalizedFormats.NUMBER_OF_TRIALS, n);
        }
        if (n2 < 0.0 || n2 > 1.0) {
            throw new OutOfRangeException(n2, 0, 1);
        }
        this.probabilityOfSuccess = n2;
        this.numberOfTrials = n;
    }
    
    public int getNumberOfTrials() {
        return this.numberOfTrials;
    }
    
    public double getProbabilityOfSuccess() {
        return this.probabilityOfSuccess;
    }
    
    public double probability(final int n) {
        final double logProbability = this.logProbability(n);
        return (logProbability == Double.NEGATIVE_INFINITY) ? 0.0 : FastMath.exp(logProbability);
    }
    
    @Override
    public double logProbability(final int n) {
        if (this.numberOfTrials == 0) {
            return (n == 0) ? 0.0 : Double.NEGATIVE_INFINITY;
        }
        double logBinomialProbability;
        if (n < 0 || n > this.numberOfTrials) {
            logBinomialProbability = Double.NEGATIVE_INFINITY;
        }
        else {
            logBinomialProbability = SaddlePointExpansion.logBinomialProbability(n, this.numberOfTrials, this.probabilityOfSuccess, 1.0 - this.probabilityOfSuccess);
        }
        return logBinomialProbability;
    }
    
    public double cumulativeProbability(final int n) {
        double n2;
        if (n < 0) {
            n2 = 0.0;
        }
        else if (n >= this.numberOfTrials) {
            n2 = 1.0;
        }
        else {
            n2 = 1.0 - Beta.regularizedBeta(this.probabilityOfSuccess, n + 1.0, this.numberOfTrials - n);
        }
        return n2;
    }
    
    public double getNumericalMean() {
        return this.numberOfTrials * this.probabilityOfSuccess;
    }
    
    public double getNumericalVariance() {
        final double probabilityOfSuccess = this.probabilityOfSuccess;
        return this.numberOfTrials * probabilityOfSuccess * (1.0 - probabilityOfSuccess);
    }
    
    public int getSupportLowerBound() {
        return (this.probabilityOfSuccess < 1.0) ? 0 : this.numberOfTrials;
    }
    
    public int getSupportUpperBound() {
        return (this.probabilityOfSuccess > 0.0) ? this.numberOfTrials : 0;
    }
    
    public boolean isSupportConnected() {
        return true;
    }
}
