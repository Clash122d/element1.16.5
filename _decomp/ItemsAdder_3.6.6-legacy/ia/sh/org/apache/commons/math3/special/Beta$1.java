// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.special;

import ia.sh.org.apache.commons.math3.util.ContinuedFraction;

final class Beta$1 extends ContinuedFraction
{
    final /* synthetic */ double val$b;
    final /* synthetic */ double val$a;
    
    Beta$1(final double val$b, final double val$a) {
        this.val$b = val$b;
        this.val$a = val$a;
    }
    
    @Override
    protected double getB(final int n, final double n2) {
        double n4;
        if (n % 2 == 0) {
            final double n3 = n / 2.0;
            n4 = n3 * (this.val$b - n3) * n2 / ((this.val$a + 2.0 * n3 - 1.0) * (this.val$a + 2.0 * n3));
        }
        else {
            final double n5 = (n - 1.0) / 2.0;
            n4 = -((this.val$a + n5) * (this.val$a + this.val$b + n5) * n2) / ((this.val$a + 2.0 * n5) * (this.val$a + 2.0 * n5 + 1.0));
        }
        return n4;
    }
    
    @Override
    protected double getA(final int n, final double n2) {
        return 1.0;
    }
}
