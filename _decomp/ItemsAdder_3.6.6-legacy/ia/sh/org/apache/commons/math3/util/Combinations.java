// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import java.util.Comparator;
import ia.sh.org.apache.commons.math3.exception.MathInternalError;
import java.util.Iterator;

public class Combinations implements Iterable<int[]>
{
    private final int n;
    private final int k;
    private final Combinations$IterationOrder iterationOrder;
    
    public Combinations(final int n, final int n2) {
        this(n, n2, Combinations$IterationOrder.LEXICOGRAPHIC);
    }
    
    private Combinations(final int n, final int k, final Combinations$IterationOrder iterationOrder) {
        CombinatoricsUtils.checkBinomial(n, k);
        this.n = n;
        this.k = k;
        this.iterationOrder = iterationOrder;
    }
    
    public int getN() {
        return this.n;
    }
    
    public int getK() {
        return this.k;
    }
    
    public Iterator<int[]> iterator() {
        if (this.k == 0 || this.k == this.n) {
            return new Combinations$SingletonIterator(MathArrays.natural(this.k));
        }
        switch (Combinations$1.$SwitchMap$org$apache$commons$math3$util$Combinations$IterationOrder[this.iterationOrder.ordinal()]) {
            case 1: {
                return new Combinations$LexicographicIterator(this.n, this.k);
            }
            default: {
                throw new MathInternalError();
            }
        }
    }
    
    public Comparator<int[]> comparator() {
        return new Combinations$LexicographicComparator(this.n, this.k);
    }
}
