// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

public interface IntegerDistribution
{
    double probability(final int p0);
    
    double cumulativeProbability(final int p0);
    
    double cumulativeProbability(final int p0, final int p1);
    
    int inverseCumulativeProbability(final double p0);
    
    double getNumericalMean();
    
    double getNumericalVariance();
    
    int getSupportLowerBound();
    
    int getSupportUpperBound();
    
    boolean isSupportConnected();
    
    void reseedRandomGenerator(final long p0);
    
    int sample();
    
    int[] sample(final int p0);
}
