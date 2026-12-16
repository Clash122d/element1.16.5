// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.NumberIsTooLargeException;
import ia.sh.org.apache.commons.math3.exception.NotPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class HypergeometricDistribution extends AbstractIntegerDistribution
{
    private static final long serialVersionUID = -436928820673516179L;
    private final int numberOfSuccesses;
    private final int populationSize;
    private final int sampleSize;
    private double numericalVariance;
    private boolean numericalVarianceIsCalculated;
    
    public HypergeometricDistribution(final int n, final int n2, final int n3) {
        this(new Well19937c(), n, n2, n3);
    }
    
    public HypergeometricDistribution(final RandomGenerator randomGenerator, final int n, final int numberOfSuccesses, final int sampleSize) {
        super(randomGenerator);
        this.numericalVariance = Double.NaN;
        this.numericalVarianceIsCalculated = false;
        if (n <= 0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.POPULATION_SIZE, n);
        }
        if (numberOfSuccesses < 0) {
            throw new NotPositiveException(LocalizedFormats.NUMBER_OF_SUCCESSES, numberOfSuccesses);
        }
        if (sampleSize < 0) {
            throw new NotPositiveException(LocalizedFormats.NUMBER_OF_SAMPLES, sampleSize);
        }
        if (numberOfSuccesses > n) {
            throw new NumberIsTooLargeException(LocalizedFormats.NUMBER_OF_SUCCESS_LARGER_THAN_POPULATION_SIZE, numberOfSuccesses, n, true);
        }
        if (sampleSize > n) {
            throw new NumberIsTooLargeException(LocalizedFormats.SAMPLE_SIZE_LARGER_THAN_POPULATION_SIZE, sampleSize, n, true);
        }
        this.numberOfSuccesses = numberOfSuccesses;
        this.populationSize = n;
        this.sampleSize = sampleSize;
    }
    
    public double cumulativeProbability(final int n) {
        final int[] domain = this.getDomain(this.populationSize, this.numberOfSuccesses, this.sampleSize);
        double innerCumulativeProbability;
        if (n < domain[0]) {
            innerCumulativeProbability = 0.0;
        }
        else if (n >= domain[1]) {
            innerCumulativeProbability = 1.0;
        }
        else {
            innerCumulativeProbability = this.innerCumulativeProbability(domain[0], n, 1);
        }
        return innerCumulativeProbability;
    }
    
    private int[] getDomain(final int n, final int n2, final int n3) {
        return new int[] { this.getLowerDomain(n, n2, n3), this.getUpperDomain(n2, n3) };
    }
    
    private int getLowerDomain(final int n, final int n2, final int n3) {
        return FastMath.max(0, n2 - (n - n3));
    }
    
    public int getNumberOfSuccesses() {
        return this.numberOfSuccesses;
    }
    
    public int getPopulationSize() {
        return this.populationSize;
    }
    
    public int getSampleSize() {
        return this.sampleSize;
    }
    
    private int getUpperDomain(final int n, final int n2) {
        return FastMath.min(n2, n);
    }
    
    public double probability(final int n) {
        final double logProbability = this.logProbability(n);
        return (logProbability == Double.NEGATIVE_INFINITY) ? 0.0 : FastMath.exp(logProbability);
    }
    
    @Override
    public double logProbability(final int n) {
        final int[] domain = this.getDomain(this.populationSize, this.numberOfSuccesses, this.sampleSize);
        double n2;
        if (n < domain[0] || n > domain[1]) {
            n2 = Double.NEGATIVE_INFINITY;
        }
        else {
            final double n3 = this.sampleSize / (double)this.populationSize;
            final double n4 = (this.populationSize - this.sampleSize) / (double)this.populationSize;
            n2 = SaddlePointExpansion.logBinomialProbability(n, this.numberOfSuccesses, n3, n4) + SaddlePointExpansion.logBinomialProbability(this.sampleSize - n, this.populationSize - this.numberOfSuccesses, n3, n4) - SaddlePointExpansion.logBinomialProbability(this.sampleSize, this.populationSize, n3, n4);
        }
        return n2;
    }
    
    public double upperCumulativeProbability(final int n) {
        final int[] domain = this.getDomain(this.populationSize, this.numberOfSuccesses, this.sampleSize);
        double innerCumulativeProbability;
        if (n <= domain[0]) {
            innerCumulativeProbability = 1.0;
        }
        else if (n > domain[1]) {
            innerCumulativeProbability = 0.0;
        }
        else {
            innerCumulativeProbability = this.innerCumulativeProbability(domain[1], n, -1);
        }
        return innerCumulativeProbability;
    }
    
    private double innerCumulativeProbability(int i, final int n, final int n2) {
        double probability;
        for (probability = this.probability(i); i != n; i += n2, probability += this.probability(i)) {}
        return probability;
    }
    
    public double getNumericalMean() {
        return this.getSampleSize() * (this.getNumberOfSuccesses() / (double)this.getPopulationSize());
    }
    
    public double getNumericalVariance() {
        if (!this.numericalVarianceIsCalculated) {
            this.numericalVariance = this.calculateNumericalVariance();
            this.numericalVarianceIsCalculated = true;
        }
        return this.numericalVariance;
    }
    
    protected double calculateNumericalVariance() {
        final double n = this.getPopulationSize();
        final double n2 = this.getNumberOfSuccesses();
        final double n3 = this.getSampleSize();
        return n3 * n2 * (n - n3) * (n - n2) / (n * n * (n - 1.0));
    }
    
    public int getSupportLowerBound() {
        return FastMath.max(0, this.getSampleSize() + this.getNumberOfSuccesses() - this.getPopulationSize());
    }
    
    public int getSupportUpperBound() {
        return FastMath.min(this.getNumberOfSuccesses(), this.getSampleSize());
    }
    
    public boolean isSupportConnected() {
        return true;
    }
}
