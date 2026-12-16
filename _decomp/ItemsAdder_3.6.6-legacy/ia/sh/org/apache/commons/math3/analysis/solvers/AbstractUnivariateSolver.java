// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.analysis.solvers;

import ia.sh.org.apache.commons.math3.analysis.UnivariateFunction;

public abstract class AbstractUnivariateSolver extends BaseAbstractUnivariateSolver<UnivariateFunction> implements UnivariateSolver
{
    protected AbstractUnivariateSolver(final double n) {
        super(n);
    }
    
    protected AbstractUnivariateSolver(final double n, final double n2) {
        super(n, n2);
    }
    
    protected AbstractUnivariateSolver(final double n, final double n2, final double n3) {
        super(n, n2, n3);
    }
}
