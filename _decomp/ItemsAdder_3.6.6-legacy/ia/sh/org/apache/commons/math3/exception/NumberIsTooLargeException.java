// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;

public class NumberIsTooLargeException extends MathIllegalNumberException
{
    private static final long serialVersionUID = 4330003017885151975L;
    private final Number max;
    private final boolean boundIsAllowed;
    
    public NumberIsTooLargeException(final Number n, final Number n2, final boolean b) {
        this(b ? LocalizedFormats.NUMBER_TOO_LARGE : LocalizedFormats.NUMBER_TOO_LARGE_BOUND_EXCLUDED, n, n2, b);
    }
    
    public NumberIsTooLargeException(final Localizable localizable, final Number n, final Number max, final boolean boundIsAllowed) {
        super(localizable, n, new Object[] { max });
        this.max = max;
        this.boundIsAllowed = boundIsAllowed;
    }
    
    public boolean getBoundIsAllowed() {
        return this.boundIsAllowed;
    }
    
    public Number getMax() {
        return this.max;
    }
}
