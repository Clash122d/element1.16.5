// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;

final class ZipfDistribution$ZipfRejectionInversionSampler
{
    private final double exponent;
    private final int numberOfElements;
    private final double hIntegralX1;
    private final double hIntegralNumberOfElements;
    private final double s;
    
    ZipfDistribution$ZipfRejectionInversionSampler(final int numberOfElements, final double exponent) {
        this.exponent = exponent;
        this.numberOfElements = numberOfElements;
        this.hIntegralX1 = this.hIntegral(1.5) - 1.0;
        this.hIntegralNumberOfElements = this.hIntegral(numberOfElements + 0.5);
        this.s = 2.0 - this.hIntegralInverse(this.hIntegral(2.5) - this.h(2.0));
    }
    
    int sample(final RandomGenerator randomGenerator) {
        double n;
        double hIntegralInverse;
        int numberOfElements;
        do {
            n = this.hIntegralNumberOfElements + randomGenerator.nextDouble() * (this.hIntegralX1 - this.hIntegralNumberOfElements);
            hIntegralInverse = this.hIntegralInverse(n);
            numberOfElements = (int)(hIntegralInverse + 0.5);
            if (numberOfElements < 1) {
                numberOfElements = 1;
            }
            else if (numberOfElements > this.numberOfElements) {
                numberOfElements = this.numberOfElements;
            }
        } while (numberOfElements - hIntegralInverse > this.s && n < this.hIntegral(numberOfElements + 0.5) - this.h(numberOfElements));
        return numberOfElements;
    }
    
    private double hIntegral(final double n) {
        final double log = FastMath.log(n);
        return helper2((1.0 - this.exponent) * log) * log;
    }
    
    private double h(final double n) {
        return FastMath.exp(-this.exponent * FastMath.log(n));
    }
    
    private double hIntegralInverse(final double n) {
        double n2 = n * (1.0 - this.exponent);
        if (n2 < -1.0) {
            n2 = -1.0;
        }
        return FastMath.exp(helper1(n2) * n);
    }
    
    static double helper1(final double n) {
        if (FastMath.abs(n) > 1.0E-8) {
            return FastMath.log1p(n) / n;
        }
        return 1.0 - n * (0.5 - n * (0.3333333333333333 - n * 0.25));
    }
    
    static double helper2(final double n) {
        if (FastMath.abs(n) > 1.0E-8) {
            return FastMath.expm1(n) / n;
        }
        return 1.0 + n * 0.5 * (1.0 + n * 0.3333333333333333 * (1.0 + n * 0.25));
    }
}
