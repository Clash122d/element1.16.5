// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;

public class ZipfDistribution extends AbstractIntegerDistribution
{
    private static final long serialVersionUID = -140627372283420404L;
    private final int numberOfElements;
    private final double exponent;
    private double numericalMean;
    private boolean numericalMeanIsCalculated;
    private double numericalVariance;
    private boolean numericalVarianceIsCalculated;
    private transient ZipfDistribution$ZipfRejectionInversionSampler sampler;
    
    public ZipfDistribution(final int n, final double n2) {
        this(new Well19937c(), n, n2);
    }
    
    public ZipfDistribution(final RandomGenerator randomGenerator, final int n, final double n2) {
        super(randomGenerator);
        this.numericalMean = Double.NaN;
        this.numericalMeanIsCalculated = false;
        this.numericalVariance = Double.NaN;
        this.numericalVarianceIsCalculated = false;
        if (n <= 0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.DIMENSION, n);
        }
        if (n2 <= 0.0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.EXPONENT, n2);
        }
        this.numberOfElements = n;
        this.exponent = n2;
    }
    
    public int getNumberOfElements() {
        return this.numberOfElements;
    }
    
    public double getExponent() {
        return this.exponent;
    }
    
    public double probability(final int n) {
        if (n <= 0 || n > this.numberOfElements) {
            return 0.0;
        }
        return 1.0 / FastMath.pow(n, this.exponent) / this.generalizedHarmonic(this.numberOfElements, this.exponent);
    }
    
    @Override
    public double logProbability(final int n) {
        if (n <= 0 || n > this.numberOfElements) {
            return Double.NEGATIVE_INFINITY;
        }
        return -FastMath.log(n) * this.exponent - FastMath.log(this.generalizedHarmonic(this.numberOfElements, this.exponent));
    }
    
    public double cumulativeProbability(final int n) {
        if (n <= 0) {
            return 0.0;
        }
        if (n >= this.numberOfElements) {
            return 1.0;
        }
        return this.generalizedHarmonic(n, this.exponent) / this.generalizedHarmonic(this.numberOfElements, this.exponent);
    }
    
    public double getNumericalMean() {
        if (!this.numericalMeanIsCalculated) {
            this.numericalMean = this.calculateNumericalMean();
            this.numericalMeanIsCalculated = true;
        }
        return this.numericalMean;
    }
    
    protected double calculateNumericalMean() {
        final int numberOfElements = this.getNumberOfElements();
        final double exponent = this.getExponent();
        return this.generalizedHarmonic(numberOfElements, exponent - 1.0) / this.generalizedHarmonic(numberOfElements, exponent);
    }
    
    public double getNumericalVariance() {
        if (!this.numericalVarianceIsCalculated) {
            this.numericalVariance = this.calculateNumericalVariance();
            this.numericalVarianceIsCalculated = true;
        }
        return this.numericalVariance;
    }
    
    protected double calculateNumericalVariance() {
        final int numberOfElements = this.getNumberOfElements();
        final double exponent = this.getExponent();
        final double generalizedHarmonic = this.generalizedHarmonic(numberOfElements, exponent - 2.0);
        final double generalizedHarmonic2 = this.generalizedHarmonic(numberOfElements, exponent - 1.0);
        final double generalizedHarmonic3 = this.generalizedHarmonic(numberOfElements, exponent);
        return generalizedHarmonic / generalizedHarmonic3 - generalizedHarmonic2 * generalizedHarmonic2 / (generalizedHarmonic3 * generalizedHarmonic3);
    }
    
    private double generalizedHarmonic(final int n, final double n2) {
        double n3 = 0.0;
        for (int i = n; i > 0; --i) {
            n3 += 1.0 / FastMath.pow(i, n2);
        }
        return n3;
    }
    
    public int getSupportLowerBound() {
        return 1;
    }
    
    public int getSupportUpperBound() {
        return this.getNumberOfElements();
    }
    
    public boolean isSupportConnected() {
        return true;
    }
    
    @Override
    public int sample() {
        if (this.sampler == null) {
            this.sampler = new ZipfDistribution$ZipfRejectionInversionSampler(this.numberOfElements, this.exponent);
        }
        return this.sampler.sample(this.random);
    }
}
