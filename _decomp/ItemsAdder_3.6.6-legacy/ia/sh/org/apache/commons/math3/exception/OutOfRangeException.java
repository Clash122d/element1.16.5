// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;

public class OutOfRangeException extends MathIllegalNumberException
{
    private static final long serialVersionUID = 111601815794403609L;
    private final Number lo;
    private final Number hi;
    
    public OutOfRangeException(final Number n, final Number n2, final Number n3) {
        this(LocalizedFormats.OUT_OF_RANGE_SIMPLE, n, n2, n3);
    }
    
    public OutOfRangeException(final Localizable localizable, final Number n, final Number lo, final Number hi) {
        super(localizable, n, new Object[] { lo, hi });
        this.lo = lo;
        this.hi = hi;
    }
    
    public Number getLo() {
        return this.lo;
    }
    
    public Number getHi() {
        return this.hi;
    }
}
