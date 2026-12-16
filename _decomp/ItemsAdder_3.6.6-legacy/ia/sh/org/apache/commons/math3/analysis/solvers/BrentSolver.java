// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.analysis.solvers;

import ia.sh.org.apache.commons.math3.util.Precision;
import ia.sh.org.apache.commons.math3.exception.NoBracketingException;
import ia.sh.org.apache.commons.math3.util.FastMath;

public class BrentSolver extends AbstractUnivariateSolver
{
    private static final double DEFAULT_ABSOLUTE_ACCURACY = 1.0E-6;
    
    public BrentSolver() {
        this(1.0E-6);
    }
    
    public BrentSolver(final double n) {
        super(n);
    }
    
    public BrentSolver(final double n, final double n2) {
        super(n, n2);
    }
    
    public BrentSolver(final double n, final double n2, final double n3) {
        super(n, n2, n3);
    }
    
    @Override
    protected double doSolve() {
        final double min = this.getMin();
        final double max = this.getMax();
        final double startValue = this.getStartValue();
        final double functionValueAccuracy = this.getFunctionValueAccuracy();
        this.verifySequence(min, startValue, max);
        final double computeObjectiveValue = this.computeObjectiveValue(startValue);
        if (FastMath.abs(computeObjectiveValue) <= functionValueAccuracy) {
            return startValue;
        }
        final double computeObjectiveValue2 = this.computeObjectiveValue(min);
        if (FastMath.abs(computeObjectiveValue2) <= functionValueAccuracy) {
            return min;
        }
        if (computeObjectiveValue * computeObjectiveValue2 < 0.0) {
            return this.brent(min, startValue, computeObjectiveValue2, computeObjectiveValue);
        }
        final double computeObjectiveValue3 = this.computeObjectiveValue(max);
        if (FastMath.abs(computeObjectiveValue3) <= functionValueAccuracy) {
            return max;
        }
        if (computeObjectiveValue * computeObjectiveValue3 < 0.0) {
            return this.brent(startValue, max, computeObjectiveValue, computeObjectiveValue3);
        }
        throw new NoBracketingException(min, max, computeObjectiveValue2, computeObjectiveValue3);
    }
    
    private double brent(final double n, final double n2, final double n3, final double n4) {
        double n5 = n;
        double n6 = n3;
        double n7 = n2;
        double computeObjectiveValue = n4;
        double n8 = n5;
        double n9 = n6;
        double n11;
        double n10 = n11 = n7 - n5;
        final double absoluteAccuracy = this.getAbsoluteAccuracy();
        final double relativeAccuracy = this.getRelativeAccuracy();
        while (true) {
            if (FastMath.abs(n9) < FastMath.abs(computeObjectiveValue)) {
                n5 = n7;
                n7 = n8;
                n8 = n5;
                n6 = computeObjectiveValue;
                computeObjectiveValue = n9;
                n9 = n6;
            }
            final double n12 = 2.0 * relativeAccuracy * FastMath.abs(n7) + absoluteAccuracy;
            final double n13 = 0.5 * (n8 - n7);
            if (FastMath.abs(n13) <= n12 || Precision.equals(computeObjectiveValue, 0.0)) {
                break;
            }
            if (FastMath.abs(n11) < n12 || FastMath.abs(n6) <= FastMath.abs(computeObjectiveValue)) {
                n10 = (n11 = n13);
            }
            else {
                final double n14 = computeObjectiveValue / n6;
                double n15;
                double n16;
                if (n5 == n8) {
                    n15 = 2.0 * n13 * n14;
                    n16 = 1.0 - n14;
                }
                else {
                    final double n17 = n6 / n9;
                    final double n18 = computeObjectiveValue / n9;
                    n15 = n14 * (2.0 * n13 * n17 * (n17 - n18) - (n7 - n5) * (n18 - 1.0));
                    n16 = (n17 - 1.0) * (n18 - 1.0) * (n14 - 1.0);
                }
                if (n15 > 0.0) {
                    n16 = -n16;
                }
                else {
                    n15 = -n15;
                }
                final double n19 = n11;
                n11 = n10;
                if (n15 >= 1.5 * n13 * n16 - FastMath.abs(n12 * n16) || n15 >= FastMath.abs(0.5 * n19 * n16)) {
                    n10 = (n11 = n13);
                }
                else {
                    n10 = n15 / n16;
                }
            }
            n5 = n7;
            n6 = computeObjectiveValue;
            if (FastMath.abs(n10) > n12) {
                n7 += n10;
            }
            else if (n13 > 0.0) {
                n7 += n12;
            }
            else {
                n7 -= n12;
            }
            computeObjectiveValue = this.computeObjectiveValue(n7);
            if ((computeObjectiveValue <= 0.0 || n9 <= 0.0) && (computeObjectiveValue > 0.0 || n9 > 0.0)) {
                continue;
            }
            n8 = n5;
            n9 = n6;
            n10 = (n11 = n7 - n5);
        }
        return n7;
    }
}
