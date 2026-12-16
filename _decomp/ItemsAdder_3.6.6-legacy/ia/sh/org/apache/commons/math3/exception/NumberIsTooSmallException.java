// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;

public class NumberIsTooSmallException extends MathIllegalNumberException
{
    private static final long serialVersionUID = -6100997100383932834L;
    private final Number min;
    private final boolean boundIsAllowed;
    
    public NumberIsTooSmallException(final Number n, final Number n2, final boolean b) {
        this(b ? LocalizedFormats.NUMBER_TOO_SMALL : LocalizedFormats.NUMBER_TOO_SMALL_BOUND_EXCLUDED, n, n2, b);
    }
    
    public NumberIsTooSmallException(final Localizable localizable, final Number n, final Number min, final boolean boundIsAllowed) {
        super(localizable, n, new Object[] { min });
        this.min = min;
        this.boundIsAllowed = boundIsAllowed;
    }
    
    public boolean getBoundIsAllowed() {
        return this.boundIsAllowed;
    }
    
    public Number getMin() {
        return this.min;
    }
}
