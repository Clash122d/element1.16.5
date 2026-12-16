// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.random;

import java.util.Collection;

@Deprecated
public interface RandomData
{
    String nextHexString(final int p0);
    
    int nextInt(final int p0, final int p1);
    
    long nextLong(final long p0, final long p1);
    
    String nextSecureHexString(final int p0);
    
    int nextSecureInt(final int p0, final int p1);
    
    long nextSecureLong(final long p0, final long p1);
    
    long nextPoisson(final double p0);
    
    double nextGaussian(final double p0, final double p1);
    
    double nextExponential(final double p0);
    
    double nextUniform(final double p0, final double p1);
    
    double nextUniform(final double p0, final double p1, final boolean p2);
    
    int[] nextPermutation(final int p0, final int p1);
    
    Object[] nextSample(final Collection<?> p0, final int p1);
}
