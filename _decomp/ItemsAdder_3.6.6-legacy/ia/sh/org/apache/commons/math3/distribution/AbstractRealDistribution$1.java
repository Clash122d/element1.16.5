// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.analysis.UnivariateFunction;

class AbstractRealDistribution$1 implements UnivariateFunction
{
    final /* synthetic */ double val$p;
    final /* synthetic */ AbstractRealDistribution this$0;
    
    AbstractRealDistribution$1(final AbstractRealDistribution this$0, final double val$p) {
        this.this$0 = this$0;
        this.val$p = val$p;
    }
    
    public double value(final double n) {
        return this.this$0.cumulativeProbability(n) - this.val$p;
    }
}
