// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.special;

import ia.sh.org.apache.commons.math3.util.ContinuedFraction;

final class Gamma$1 extends ContinuedFraction
{
    final /* synthetic */ double val$a;
    
    Gamma$1(final double val$a) {
        this.val$a = val$a;
    }
    
    @Override
    protected double getA(final int n, final double n2) {
        return 2.0 * n + 1.0 - this.val$a + n2;
    }
    
    @Override
    protected double getB(final int n, final double n2) {
        return n * (this.val$a - n);
    }
}
