// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.univariate;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.OutOfRangeException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NumberIsTooLargeException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.OptimizationData;

public class SearchInterval implements OptimizationData
{
    private final double lower;
    private final double upper;
    private final double start;
    
    public SearchInterval(final double lo, final double hi, final double init) {
        if (lo >= hi) {
            throw new NumberIsTooLargeException(lo, hi, false);
        }
        if (init < lo || init > hi) {
            throw new OutOfRangeException(init, lo, hi);
        }
        this.lower = lo;
        this.upper = hi;
        this.start = init;
    }
    
    public SearchInterval(final double lo, final double hi) {
        this(lo, hi, 0.5 * (lo + hi));
    }
    
    public double getMin() {
        return this.lower;
    }
    
    public double getMax() {
        return this.upper;
    }
    
    public double getStartValue() {
        return this.start;
    }
}
