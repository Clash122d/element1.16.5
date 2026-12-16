// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import ia.sh.org.apache.commons.math3.exception.MathUnsupportedOperationException;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.ZeroException;
import ia.sh.org.apache.commons.math3.exception.NullArgumentException;
import java.util.Iterator;

public class IntegerSequence$Incrementor implements Iterator<Integer>
{
    private static final IntegerSequence$Incrementor$MaxCountExceededCallback CALLBACK;
    private final int init;
    private final int maximalCount;
    private final int increment;
    private final IntegerSequence$Incrementor$MaxCountExceededCallback maxCountCallback;
    private int count;
    
    private IntegerSequence$Incrementor(final int n, final int maximalCount, final int increment, final IntegerSequence$Incrementor$MaxCountExceededCallback maxCountCallback) {
        this.count = 0;
        if (maxCountCallback == null) {
            throw new NullArgumentException();
        }
        this.init = n;
        this.maximalCount = maximalCount;
        this.increment = increment;
        this.maxCountCallback = maxCountCallback;
        this.count = n;
    }
    
    public static IntegerSequence$Incrementor create() {
        return new IntegerSequence$Incrementor(0, 0, 1, IntegerSequence$Incrementor.CALLBACK);
    }
    
    public IntegerSequence$Incrementor withStart(final int n) {
        return new IntegerSequence$Incrementor(n, this.maximalCount, this.increment, this.maxCountCallback);
    }
    
    public IntegerSequence$Incrementor withMaximalCount(final int n) {
        return new IntegerSequence$Incrementor(this.init, n, this.increment, this.maxCountCallback);
    }
    
    public IntegerSequence$Incrementor withIncrement(final int n) {
        if (n == 0) {
            throw new ZeroException();
        }
        return new IntegerSequence$Incrementor(this.init, this.maximalCount, n, this.maxCountCallback);
    }
    
    public IntegerSequence$Incrementor withCallback(final IntegerSequence$Incrementor$MaxCountExceededCallback integerSequence$Incrementor$MaxCountExceededCallback) {
        return new IntegerSequence$Incrementor(this.init, this.maximalCount, this.increment, integerSequence$Incrementor$MaxCountExceededCallback);
    }
    
    public int getMaximalCount() {
        return this.maximalCount;
    }
    
    public int getCount() {
        return this.count;
    }
    
    public boolean canIncrement() {
        return this.canIncrement(1);
    }
    
    public boolean canIncrement(final int n) {
        final int n2 = this.count + n * this.increment;
        return (this.increment < 0) ? (n2 > this.maximalCount) : (n2 < this.maximalCount);
    }
    
    public void increment(final int i) {
        if (i <= 0) {
            throw new NotStrictlyPositiveException(i);
        }
        if (!this.canIncrement(0)) {
            this.maxCountCallback.trigger(this.maximalCount);
        }
        this.count += i * this.increment;
    }
    
    public void increment() {
        this.increment(1);
    }
    
    public boolean hasNext() {
        return this.canIncrement(0);
    }
    
    public Integer next() {
        final int count = this.count;
        this.increment();
        return count;
    }
    
    public void remove() {
        throw new MathUnsupportedOperationException();
    }
    
    static {
        CALLBACK = new IntegerSequence$Incrementor$1();
    }
}
