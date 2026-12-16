// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.util.MathArrays$OrderDirection;

public class NonMonotonicSequenceException extends MathIllegalNumberException
{
    private static final long serialVersionUID = 3596849179428944575L;
    private final MathArrays$OrderDirection direction;
    private final boolean strict;
    private final int index;
    private final Number previous;
    
    public NonMonotonicSequenceException(final Number n, final Number n2, final int n3) {
        this(n, n2, n3, MathArrays$OrderDirection.INCREASING, true);
    }
    
    public NonMonotonicSequenceException(final Number n, final Number previous, final int n2, final MathArrays$OrderDirection direction, final boolean strict) {
        super((direction == MathArrays$OrderDirection.INCREASING) ? (strict ? LocalizedFormats.NOT_STRICTLY_INCREASING_SEQUENCE : LocalizedFormats.NOT_INCREASING_SEQUENCE) : (strict ? LocalizedFormats.NOT_STRICTLY_DECREASING_SEQUENCE : LocalizedFormats.NOT_DECREASING_SEQUENCE), n, new Object[] { previous, n2, n2 - 1 });
        this.direction = direction;
        this.strict = strict;
        this.index = n2;
        this.previous = previous;
    }
    
    public MathArrays$OrderDirection getDirection() {
        return this.direction;
    }
    
    public boolean getStrict() {
        return this.strict;
    }
    
    public int getIndex() {
        return this.index;
    }
    
    public Number getPrevious() {
        return this.previous;
    }
}
