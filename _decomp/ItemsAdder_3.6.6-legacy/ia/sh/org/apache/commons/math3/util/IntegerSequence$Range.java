// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import java.util.Iterator;

public class IntegerSequence$Range implements Iterable<Integer>
{
    private final int size;
    private final int start;
    private final int max;
    private final int step;
    
    public IntegerSequence$Range(final int start, final int max, final int step) {
        this.start = start;
        this.max = max;
        this.step = step;
        final int n = (max - start) / step + 1;
        this.size = ((n < 0) ? 0 : n);
    }
    
    public int size() {
        return this.size;
    }
    
    public Iterator<Integer> iterator() {
        return IntegerSequence$Incrementor.create().withStart(this.start).withMaximalCount(this.max + ((this.step > 0) ? 1 : -1)).withIncrement(this.step);
    }
}
