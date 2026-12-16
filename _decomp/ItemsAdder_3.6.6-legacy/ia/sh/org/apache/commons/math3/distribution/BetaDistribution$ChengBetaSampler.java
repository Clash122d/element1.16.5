// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.util.Precision;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;

final class BetaDistribution$ChengBetaSampler
{
    private BetaDistribution$ChengBetaSampler() {
    }
    
    static double sample(final RandomGenerator randomGenerator, final double n, final double n2) {
        final double min = FastMath.min(n, n2);
        final double max = FastMath.max(n, n2);
        if (min > 1.0) {
            return algorithmBB(randomGenerator, n, min, max);
        }
        return algorithmBC(randomGenerator, n, max, min);
    }
    
    private static double algorithmBB(final RandomGenerator randomGenerator, final double n, final double n2, final double n3) {
        final double n4 = n2 + n3;
        final double sqrt = FastMath.sqrt((n4 - 2.0) / (2.0 * n2 * n3 - n4));
        final double n5 = n2 + 1.0 / sqrt;
        double n6;
        double n7;
        double log;
        do {
            final double nextDouble = randomGenerator.nextDouble();
            final double nextDouble2 = randomGenerator.nextDouble();
            final double n8 = sqrt * (FastMath.log(nextDouble) - FastMath.log1p(-nextDouble));
            n7 = n2 * FastMath.exp(n8);
            final double n9 = nextDouble * nextDouble * nextDouble2;
            n6 = n5 * n8 - 1.3862944;
            final double n10 = n2 + n6 - n7;
            if (n10 + 2.609438 >= 5.0 * n9) {
                break;
            }
            log = FastMath.log(n9);
            if (n10 >= log) {
                break;
            }
        } while (n6 + n4 * (FastMath.log(n4) - FastMath.log(n3 + n7)) < log);
        final double min = FastMath.min(n7, Double.MAX_VALUE);
        return Precision.equals(n2, n) ? (min / (n3 + min)) : (n3 / (n3 + min));
    }
    
    private static double algorithmBC(final RandomGenerator randomGenerator, final double n, final double n2, final double n3) {
        final double n4 = n2 + n3;
        final double n5 = 1.0 / n3;
        final double n6 = 1.0 + n2 - n3;
        final double n7 = n6 * (0.0138889 + 0.0416667 * n3) / (n2 * n5 - 0.777778);
        final double n8 = 0.25 + (0.5 + 0.25 / n6) * n3;
        double n11;
        while (true) {
            final double nextDouble = randomGenerator.nextDouble();
            final double nextDouble2 = randomGenerator.nextDouble();
            final double n9 = nextDouble * nextDouble2;
            final double n10 = nextDouble * n9;
            if (nextDouble < 0.5) {
                if (0.25 * nextDouble2 + n10 - n9 >= n7) {
                    continue;
                }
            }
            else {
                if (n10 <= 0.25) {
                    n11 = n2 * FastMath.exp(n5 * (FastMath.log(nextDouble) - FastMath.log1p(-nextDouble)));
                    break;
                }
                if (n10 >= n8) {
                    continue;
                }
            }
            final double n12 = n5 * (FastMath.log(nextDouble) - FastMath.log1p(-nextDouble));
            n11 = n2 * FastMath.exp(n12);
            if (n4 * (FastMath.log(n4) - FastMath.log(n3 + n11) + n12) - 1.3862944 >= FastMath.log(n10)) {
                break;
            }
        }
        final double min = FastMath.min(n11, Double.MAX_VALUE);
        return Precision.equals(n2, n) ? (min / (n3 + min)) : (n3 / (n3 + min));
    }
}
