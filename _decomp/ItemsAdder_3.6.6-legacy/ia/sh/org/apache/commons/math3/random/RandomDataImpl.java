// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.random;

import ia.sh.org.apache.commons.math3.distribution.IntegerDistribution;
import ia.sh.org.apache.commons.math3.distribution.RealDistribution;
import java.util.Collection;
import java.io.Serializable;

@Deprecated
public class RandomDataImpl implements RandomData, Serializable
{
    private static final long serialVersionUID = -626730818244969716L;
    private final RandomDataGenerator delegate;
    
    public RandomDataImpl() {
        this.delegate = new RandomDataGenerator();
    }
    
    public RandomDataImpl(final RandomGenerator randomGenerator) {
        this.delegate = new RandomDataGenerator(randomGenerator);
    }
    
    @Deprecated
    RandomDataGenerator getDelegate() {
        return this.delegate;
    }
    
    public String nextHexString(final int n) {
        return this.delegate.nextHexString(n);
    }
    
    public int nextInt(final int n, final int n2) {
        return this.delegate.nextInt(n, n2);
    }
    
    public long nextLong(final long n, final long n2) {
        return this.delegate.nextLong(n, n2);
    }
    
    public String nextSecureHexString(final int n) {
        return this.delegate.nextSecureHexString(n);
    }
    
    public int nextSecureInt(final int n, final int n2) {
        return this.delegate.nextSecureInt(n, n2);
    }
    
    public long nextSecureLong(final long n, final long n2) {
        return this.delegate.nextSecureLong(n, n2);
    }
    
    public long nextPoisson(final double n) {
        return this.delegate.nextPoisson(n);
    }
    
    public double nextGaussian(final double n, final double n2) {
        return this.delegate.nextGaussian(n, n2);
    }
    
    public double nextExponential(final double n) {
        return this.delegate.nextExponential(n);
    }
    
    public double nextUniform(final double n, final double n2) {
        return this.delegate.nextUniform(n, n2);
    }
    
    public double nextUniform(final double n, final double n2, final boolean b) {
        return this.delegate.nextUniform(n, n2, b);
    }
    
    public double nextBeta(final double n, final double n2) {
        return this.delegate.nextBeta(n, n2);
    }
    
    public int nextBinomial(final int n, final double n2) {
        return this.delegate.nextBinomial(n, n2);
    }
    
    public double nextCauchy(final double n, final double n2) {
        return this.delegate.nextCauchy(n, n2);
    }
    
    public double nextChiSquare(final double n) {
        return this.delegate.nextChiSquare(n);
    }
    
    public double nextF(final double n, final double n2) {
        return this.delegate.nextF(n, n2);
    }
    
    public double nextGamma(final double n, final double n2) {
        return this.delegate.nextGamma(n, n2);
    }
    
    public int nextHypergeometric(final int n, final int n2, final int n3) {
        return this.delegate.nextHypergeometric(n, n2, n3);
    }
    
    public int nextPascal(final int n, final double n2) {
        return this.delegate.nextPascal(n, n2);
    }
    
    public double nextT(final double n) {
        return this.delegate.nextT(n);
    }
    
    public double nextWeibull(final double n, final double n2) {
        return this.delegate.nextWeibull(n, n2);
    }
    
    public int nextZipf(final int n, final double n2) {
        return this.delegate.nextZipf(n, n2);
    }
    
    public void reSeed(final long n) {
        this.delegate.reSeed(n);
    }
    
    public void reSeedSecure() {
        this.delegate.reSeedSecure();
    }
    
    public void reSeedSecure(final long n) {
        this.delegate.reSeedSecure(n);
    }
    
    public void reSeed() {
        this.delegate.reSeed();
    }
    
    public void setSecureAlgorithm(final String s, final String s2) {
        this.delegate.setSecureAlgorithm(s, s2);
    }
    
    public int[] nextPermutation(final int n, final int n2) {
        return this.delegate.nextPermutation(n, n2);
    }
    
    public Object[] nextSample(final Collection<?> collection, final int n) {
        return this.delegate.nextSample(collection, n);
    }
    
    @Deprecated
    public double nextInversionDeviate(final RealDistribution realDistribution) {
        return realDistribution.inverseCumulativeProbability(this.nextUniform(0.0, 1.0));
    }
    
    @Deprecated
    public int nextInversionDeviate(final IntegerDistribution integerDistribution) {
        return integerDistribution.inverseCumulativeProbability(this.nextUniform(0.0, 1.0));
    }
}
