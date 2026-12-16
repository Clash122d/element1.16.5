// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;

public class MaxCountExceededException extends MathIllegalStateException
{
    private static final long serialVersionUID = 4330003017885151975L;
    private final Number max;
    
    public MaxCountExceededException(final Number n) {
        this(LocalizedFormats.MAX_COUNT_EXCEEDED, n, new Object[0]);
    }
    
    public MaxCountExceededException(final Localizable localizable, final Number max, final Object... array) {
        this.getContext().addMessage(localizable, max, array);
        this.max = max;
    }
    
    public Number getMax() {
        return this.max;
    }
}
